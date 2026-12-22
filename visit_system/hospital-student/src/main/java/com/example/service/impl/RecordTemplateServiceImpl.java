package com.example.service.impl;

import cn.hutool.core.lang.tree.Tree;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.SnowflakeUtils;
import com.example.dto.RecordProblemDto.ProblemDto;
import com.example.dto.RecordProblemDto.SelectedProblemDto;
import com.example.dto.recordOptionDto.RecordOptionDto;
import com.example.dto.recordTemplateDto.AddOrUpdateTemplateDto;
import com.example.dto.recordTemplateDto.QueryTemplateByPageDto;
import com.example.dto.recordTemplateDto.RecordTemplateDto;
import com.example.dto.recordTemplateDto.TemplateDto;
import com.example.dto.relevanceDto.RelevanceDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadUserDto;
import com.example.mapper.*;
import com.example.pojo.*;
import com.example.service.RecordTemplateService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.math.BigInteger;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 随访记录和问题关联表 服务实现类
 * </p>
 *
 * @author cyl
 * @since 2023年02月13日
 */
@Service
public class RecordTemplateServiceImpl extends ServiceImpl<RecordTemplateDao, RecordTemplate> implements RecordTemplateService {

    @Autowired
    RecordTemplateDao recordTemplateDao;

    @Autowired
    RecordOptionDao recordOptionDao;//选项

    @Autowired
    RecordProblemDao recordProblemDao;//问题

    @Autowired
    RecordWriteContentDao recordWriteContentDao;//患者填写内容

    @Autowired
    BaseUserInfoDao baseUserInfoDao;//用户信息

    @Autowired
    RecordTemplateRelevanceProblemDao recordTemplateRelevanceProblemDao;//问题和问卷关联

    @Autowired
    FiveSheetsDao fiveSheetsDao;//自动发布的问卷
    @Autowired
    SnowflakeUtils snowflakeUtils;

    @Transactional
    @Override
    public Long addTemplate(AddOrUpdateTemplateDto addOrUpdateTemplateDto) {

        RecordTemplate recordTemplate = new RecordTemplate();
        recordTemplate.setId(snowflakeUtils.snowflakeId());//生成id
        recordTemplate.setCreateUserId(addOrUpdateTemplateDto.getNurseId());
        recordTemplate.setTitle(addOrUpdateTemplateDto.getTitle());
        recordTemplate.setDesc(addOrUpdateTemplateDto.getDesc());
        recordTemplate.setType(addOrUpdateTemplateDto.getType());
        //如果创建的问卷类型为默认型则需要校验数据库中是否有启用的该类型
        if ("003001".equals(addOrUpdateTemplateDto.getType())) {
            List<RecordTemplate> templates = recordTemplateDao.findByTypeAndStatus(addOrUpdateTemplateDto.getType(), true);
            if (!CollectionUtils.isEmpty(templates)) {
                recordTemplate.setStatus(false);
            }
        }
        //生成问卷和问题的绑定关系
        List<RecordTemplateRelevanceProblem> relevance = addOrUpdateTemplateDto.getProblemList().stream().map(item -> {
            RecordTemplateRelevanceProblem relevanceProblem = new RecordTemplateRelevanceProblem();
            relevanceProblem.setProblemId(item.getId());
            relevanceProblem.setTemplateId(recordTemplate.getId());
            relevanceProblem.setScore(item.getScore());
            relevanceProblem.setSeat(item.getSeat());
            relevanceProblem.setNurseId(addOrUpdateTemplateDto.getNurseId());
            return relevanceProblem;
        }).collect(Collectors.toList());

        this.save(recordTemplate);
        recordTemplateRelevanceProblemDao.batchInsert(relevance);

        return recordTemplate.getId();
    }


    @Transactional
    @Override
    public void deleteTemplate(BigInteger id, ThreadUserDto userDto) {
        RecordTemplate template = this.getById(id);
        BizAssertUtils.notNull(template, "该随访问卷不存在");
        //校验是否是本人操作
        BizAssertUtils.isTrue(userDto.getUserId() == template.getCreateUserId()
                || !"005888".equals(userDto.getRole()), "当前登录用户无删除该记录的权限");

        //得到关联关系
        List<RelevanceDto> relevanceDtoList = recordTemplateRelevanceProblemDao.findRelevanceDtoByTemplateId(template.getId());//得到全部管理的问题
        //删除关联关系
        recordTemplateRelevanceProblemDao.deleteByTemplateId(template.getId());
        //删除自动发放的表记录
        fiveSheetsDao.deleteByTemplateId(template.getId());
        if (!CollectionUtils.isEmpty(relevanceDtoList)) {
            //得到全部问题id
            List<Long> problemIds = relevanceDtoList.stream().map(RelevanceDto::getProblemId).collect(Collectors.toList());
            //删除这些问题
            recordProblemDao.deleteBatchIds(problemIds);
            //根据这些问题id查询相关选项
            List<RecordOption> options = recordOptionDao.queryOptionsByProblemIds(problemIds);
            if (!CollectionUtils.isEmpty(options)) {
                //得到全部选项id
                List<Integer> optionIds = options.stream().map(RecordOption::getId).collect(Collectors.toList());
                //删除这些选项
                recordOptionDao.deleteBatchIds(optionIds);
            }
            //删除问卷的填写情况
            recordWriteContentDao.deleteByTemplateId(template.getId());
        }
        //删除问卷
        this.removeById(id);
    }

    @Transactional
    @Override
    public void updateTemplate(AddOrUpdateTemplateDto addOrUpdateTemplateDto) {
        RecordTemplate template = this.getById(addOrUpdateTemplateDto.getId());
        BizAssertUtils.notNull(template, "该问卷记录不存在");
        BizAssertUtils.isTrue(template.getType().equals(addOrUpdateTemplateDto.getType()), "问卷类型不能修改");
        template.setUpdateUserId(addOrUpdateTemplateDto.getNurseId());
        template.setTitle(addOrUpdateTemplateDto.getTitle());
        template.setDesc(addOrUpdateTemplateDto.getDesc());

        //修改绑定的相关问题
        List<RelevanceDto> relevanceDtoList = recordTemplateRelevanceProblemDao.findRelevanceDtoByTemplateId(template.getId());
        Map<Long, RelevanceDto> collect = relevanceDtoList.stream().collect(Collectors.toMap(RelevanceDto::getProblemId, Function.identity()));
        addOrUpdateTemplateDto.getProblemList().forEach(item -> {
            collect.remove(item.getId());
        });
        Map<Long, SelectedProblemDto> dtoCollect = addOrUpdateTemplateDto.getProblemList().stream().collect(Collectors.toMap(SelectedProblemDto::getId, Function.identity()));
        relevanceDtoList.forEach(item -> {
            dtoCollect.remove(item.getProblemId());
        });
        //判断有无新增的问题
        if (!CollectionUtils.isEmpty(dtoCollect)) {
//            List<RelevanceDto> dtoList = new ArrayList<>(collect.values());
//            List<RecordTemplateRelevanceProblem> relevance = dtoList.stream().map(item -> {
//                RecordTemplateRelevanceProblem relevanceProblem = new RecordTemplateRelevanceProblem();
//                relevanceProblem.setProblemId(item.getProblemId());
//                relevanceProblem.setTemplateId(template.getId());
//                relevanceProblem.setScore(item.getScore());
//                relevanceProblem.setSeat(item.getSeat());
//                relevanceProblem.setNurseId(addOrUpdateTemplateDto.getNurseId());
//                return relevanceProblem;
//            }).collect(Collectors.toList());
            List<RecordTemplateRelevanceProblem> relevance = dtoCollect.values().stream().map(item -> {
                RecordTemplateRelevanceProblem relevanceProblem = new RecordTemplateRelevanceProblem();
                relevanceProblem.setProblemId(item.getId());
                relevanceProblem.setTemplateId(template.getId());
                relevanceProblem.setScore(item.getScore());
                relevanceProblem.setSeat(item.getSeat());
                relevanceProblem.setNurseId(addOrUpdateTemplateDto.getNurseId());
                return relevanceProblem;
            }).collect(Collectors.toList());
            recordTemplateRelevanceProblemDao.batchInsert(relevance);
        }

        //判断有无删除的问题
        if (!CollectionUtils.isEmpty(collect)) {
            List<Integer> removeIds = collect.values().stream().map(RelevanceDto::getId).collect(Collectors.toList());
            recordTemplateRelevanceProblemDao.deleteBatchIds(removeIds);
        }
        this.updateById(template);
    }

    @Override
    public Page<RecordTemplateDto> queryTemplateByPage(QueryTemplateByPageDto dto) {
        Page<RecordTemplate> page = recordTemplateDao.queryTemplateByPage(dto);
        Page<RecordTemplateDto> pageInfo = new Page<>();
        BeanUtils.copyProperties(page, pageInfo, "records");
        List<RecordTemplateDto> list = new ArrayList<>();
        if (page.getRecords() != null&&page.getRecords().size()>0) {
            List<Integer> collect = page.getRecords().stream().map(RecordTemplate::getCreateUserId).collect(Collectors.toList());
            List<BaseUserInfo> baseUserInfos = baseUserInfoDao.selectBatchIds(collect);
            Map<Integer, String> stringMap = new HashMap<>();
            if (!CollectionUtils.isEmpty(baseUserInfos)) {
                stringMap = baseUserInfos.stream().collect(Collectors.toMap(BaseUserInfo::getId, BaseUserInfo::getUserName));
            }
            Map<Integer, String> finalStringMap = stringMap;
            list = page.getRecords().stream().map((item) -> {
                String name = finalStringMap.get(item.getCreateUserId());
                RecordTemplateDto recordTemplateDto = new RecordTemplateDto();
                BeanUtils.copyProperties(item, recordTemplateDto);
                recordTemplateDto.setNurseName(name);
                return recordTemplateDto;
            }).collect(Collectors.toList());
        }
        pageInfo.setRecords(list);
        return pageInfo;
    }

    @Override
    public TemplateDto queryTemplateById(Long id) {
        TemplateDto templateDto = new TemplateDto();//最终返回格式
        //根据问卷id查询问卷基本信息
        RecordTemplate template = recordTemplateDao.selectById(id);
        BizAssertUtils.notNull(template, "该记录模板不存在");
        templateDto.setTemplateId(template.getId());
        templateDto.setDesc(template.getDesc());
        templateDto.setType(template.getType());
        templateDto.setTitle(template.getTitle());
        //根据护士表的userId查询护士名称
        BaseUserInfo baseUserInfo = baseUserInfoDao.selectById(template.getCreateUserId());
        if (Objects.nonNull(baseUserInfo)) {
            templateDto.setNurseName(baseUserInfo.getUserName());
        } else {
            templateDto.setNurseName("默认护士");
        }

        //封装问题
        List<ProblemDto> problemDtoList = new ArrayList<>();//问题格式

        //根据模板id得到关联的所有问题
        List<RelevanceDto> relevanceDtoList = recordTemplateRelevanceProblemDao.findRelevanceDtoByTemplateId(templateDto.getTemplateId());
        if (CollectionUtils.isEmpty(relevanceDtoList)) {
            templateDto.setProblemDtoList(problemDtoList);
        } else {
            //根据这些问题id得到问题描述
            List<Long> problemIds = relevanceDtoList.stream().map(RelevanceDto::getProblemId).collect(Collectors.toList());
            List<RecordProblem> recordProblems = recordProblemDao.batchFindProblemByIds(problemIds);
            Map<Long, List<RecordProblem>> problemMapTmp = recordProblems.stream().collect(Collectors.groupingBy(RecordProblem::getId));
            TreeMap<Long, List<RecordProblem>> problemMap = new TreeMap<>();
            problemMap.putAll(problemMapTmp);
            //根据问题ids查询出全部选项
            List<RecordOption> recordOptions = recordOptionDao.queryOptionsByProblemIds(problemIds);
            Map<Long, List<RecordOption>> optionMapTmp = recordOptions.stream().collect(Collectors.groupingBy(RecordOption::getBindProblem));
            Map<Long, List<RecordOption>> optionMap = new TreeMap<>();
            optionMap.putAll(optionMapTmp);
            relevanceDtoList.forEach(i -> {
                //封装问题
                ProblemDto problemDto = new ProblemDto();
                List<RecordProblem> problem = problemMap.get(i.getProblemId());
                BizAssertUtils.notEmpty(problem, "数据同步异常");
                problemDto.setId(problem.get(0).getId());
                problemDto.setDescription(problem.get(0).getDescription());
                problemDto.setQuestionType(problem.get(0).getQuestionType());
                problemDto.setScore(i.getScore());
                problemDto.setSeat(i.getSeat());

                //封装选项
                List<RecordOption> optionList = optionMap.get(i.getProblemId());
                if (CollectionUtils.isEmpty(optionList)) {
                    problemDto.setOptions(new ArrayList<>());
                } else {
                    List<RecordOptionDto> options = optionList.stream().sorted(Comparator.comparing(RecordOption::getOptionOrder)).map(item -> {
                        RecordOptionDto option = new RecordOptionDto();
                        option.setId(item.getId());
                        option.setOptionOrder(item.getOptionOrder());
                        option.setDescription(item.getDescription());
                        option.setScore(item.getScore());
                        return option;
                    }).collect(Collectors.toList());
                    problemDto.setOptions(options);
                }
                problemDto.setWriteDto(null);
                problemDtoList.add(problemDto);
            });
            templateDto.setProblemDtoList(problemDtoList);
        }
        return templateDto;
    }

    @Transactional
    @Override
    public void updateTemplateStatus(Long id) {
        RecordTemplate recordTemplate = recordTemplateDao.selectById(id);
        //如果是系统类型启用，需要校验是否当前有启用状态的数据
        if ("003001".equals(recordTemplate.getType()) && !recordTemplate.getStatus()) {
            List<RecordTemplate> recordTemplates = recordTemplateDao.findByTypeAndStatus(recordTemplate.getType(), true);
            BizAssertUtils.isEmpty(recordTemplates, "该类型只允许同时启用一份问卷");
        }
        recordTemplate.setStatus(!recordTemplate.getStatus());
        this.updateById(recordTemplate);
    }

}
