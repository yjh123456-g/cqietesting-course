package com.example.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.SnowflakeUtils;
import com.example.dto.RecordProblemDto.*;
import com.example.dto.recordOptionDto.BatchAddOrUpdateOptionsDto;
import com.example.dto.relevanceDto.RelevanceDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.mapper.RecordOptionDao;
import com.example.mapper.RecordProblemDao;
import com.example.mapper.RecordTemplateRelevanceProblemDao;
import com.example.mapper.RecordWriteContentDao;
import com.example.pojo.RecordOption;
import com.example.pojo.RecordProblem;
import com.example.pojo.RecordWriteContent;
import com.example.service.RecordOptionService;
import com.example.service.RecordProblemService;
import com.example.service.RecordTemplateRelevanceProblemService;
import com.google.common.collect.Lists;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 随访记录问题表 服务实现类
 * </p>
 *
 * @author cyl
 * @since 2023年02月12日
 */
@Service
public class RecordProblemServiceImpl extends ServiceImpl<RecordProblemDao, RecordProblem> implements RecordProblemService {


    @Autowired
    private RecordProblemDao recordProblemDao;

    @Autowired
    private RecordOptionDao recordOptionDao;

    @Autowired
    private RecordWriteContentDao recordWriteContentDao;

    @Autowired
    private RecordTemplateRelevanceProblemDao recordTemplateRelevanceProblemDao;

    @Autowired
    private RecordOptionService recordOptionService;

    @Autowired
    private SnowflakeUtils snowflakeUtils;

    @Transactional
    @Override
    public void addOrUpdateProblem(AddOrUpdateProblemDto addOrUpdateProblemDto) {
        RecordProblem recordProblem = new RecordProblem();
        if (addOrUpdateProblemDto.getId() != null) {//修改
            RecordProblem problem = this.getById(addOrUpdateProblemDto.getId());
            //校验当前登录用户是否该问题创建者
            BizAssertUtils.isTrue(problem.getCreateUserId() == addOrUpdateProblemDto.getNurseId(), "当前登录用户不是该问题创建者");
            if (!problem.getQuestionType().equals(addOrUpdateProblemDto.getQuestionType())) {
                //选择题只能单选多选之间变化，填空题不能变
                if ("008002".equals(problem.getQuestionType())) {//填空题
                    BizAssertUtils.isTrue(false, "简答题不能改变题型");
                } else {
                    BizAssertUtils.isFalse("008002".equals(addOrUpdateProblemDto.getQuestionType()), "选择题不能变为填空题");
                }
            }
            BeanUtils.copyProperties(addOrUpdateProblemDto, recordProblem);
            recordProblem.setUpdateUserId(addOrUpdateProblemDto.getNurseId());
            recordProblem.setUpdateTime(LocalDateTime.now());
        } else {//新增
            BeanUtils.copyProperties(addOrUpdateProblemDto, recordProblem);
            recordProblem.setId(snowflakeUtils.snowflakeId());
            recordProblem.setCreateUserId(addOrUpdateProblemDto.getNurseId());
            recordProblem.setCreateTime(LocalDateTime.now());
        }
        if (!"008002".equals(addOrUpdateProblemDto.getQuestionType()) && !CollectionUtils.isEmpty(addOrUpdateProblemDto.getList())) {
            recordOptionService.batchAddOrUpdateOptionsDto(addOrUpdateProblemDto.getList(), addOrUpdateProblemDto.getNurseId(), recordProblem.getId());
        }
        this.saveOrUpdate(recordProblem);
    }

    @Override
    public RecordProblemDto queryDetailProblemById(Long id) {
        RecordProblem problem = recordProblemDao.selectById(id);
        BizAssertUtils.notNull(problem, "该问题不存在");
        RecordProblemDto recordProblemDto = new RecordProblemDto();
        recordProblemDto.setId(problem.getId());
        recordProblemDto.setDescription(problem.getDescription());
        recordProblemDto.setQuestionType(problem.getQuestionType());
        //查询该问题相关选项
        List<RecordOption> recordOptions = recordOptionDao.queryOptionsByProblemIds(Arrays.asList(id));
        List<BatchAddOrUpdateOptionsDto> temp = new ArrayList<>();
        if(recordOptions!=null && recordOptions.size()>0){
            recordOptions.stream().forEach(item->{
                BatchAddOrUpdateOptionsDto entity = new BatchAddOrUpdateOptionsDto();
                BeanUtils.copyProperties(item, entity);
                temp.add(entity);
            });
        }
        recordProblemDto.setOptionsList(temp);
        return recordProblemDto;
    }

    @Transactional
    @Override
    public void removeProblemById(Long problemId) {
        //得到当前登录用户
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        //得到该记录
        RecordProblem problem = this.getById(problemId);
        BizAssertUtils.notNull(problem, "当前问题不存在");
        //校验问题是否被问卷关联
        List<RelevanceDto> byProblemId = recordTemplateRelevanceProblemDao.findRelevanceByProblemId(problemId);
        BizAssertUtils.isEmpty(byProblemId, "该问题被问卷关联，无法删除");
        //如果登录用户为该问题用户，或者是管理员
        BizAssertUtils.isTrue(userDto.getRole().equals("005888") || userDto.getUserId() == problem.getCreateUserId(), "当前登录用户暂无删除选项权限");
        //校验该问题是否有选项，有选项将选项一并删除
        List<RecordOption> options = recordOptionDao.queryOptionsByProblemIds(Lists.newArrayList(problemId));
        if (!CollectionUtils.isEmpty(options)) {
            List<Integer> optionIds = options.stream().map(RecordOption::getId).collect(Collectors.toList());
            recordOptionDao.deleteBatchIds(optionIds);
        }
        this.removeById(problemId);
    }

    @Transactional
    @Override
    public void batchUpdatePosition(List<BatchUpdatePositionDto> positionDtoList) {
//        for (BatchUpdatePositionDto positionDto : positionDtoList) {
//            LambdaUpdateWrapper<RecordProblem> updateWrapper = new LambdaUpdateWrapper<>();
//            updateWrapper.set(RecordProblem::getQuestionOrder, positionDto.getQuestionOrder())
//                    .eq(RecordProblem::getId, positionDto.getId());
//            this.update(updateWrapper);
//        }
    }

    @Override
    public Page<ProblemBaseDto> queryBaseProblemByPage(QueryBaseProblemByPageDto dto) {
        Page<RecordProblem> pageInfo = recordProblemDao.queryBaseProblemByPage(dto);
        Page<ProblemBaseDto> dtoPage = new Page<>();
        BeanUtils.copyProperties(pageInfo, dtoPage, "records");
        List<ProblemBaseDto> list = new ArrayList<>();
        if (!CollectionUtils.isEmpty(pageInfo.getRecords())) {
            list = pageInfo.getRecords().stream().map(item -> {
                ProblemBaseDto problemDto = new ProblemBaseDto();
                problemDto.setId(item.getId());
                problemDto.setDescription(item.getDescription());
                problemDto.setQuestionType(item.getQuestionType());
                return problemDto;
            }).collect(Collectors.toList());
        }
        dtoPage.setRecords(list);
        return dtoPage;
    }

    @Override
    public List<ProblemBaseDto> queryAll(QueryBaseProblemDto dto) {
        LambdaQueryWrapper<RecordProblem> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(dto.getQuestionType() != null && !"".equals(dto.getQuestionType()), RecordProblem::getQuestionType, dto.getQuestionType())
                .like(dto.getDescription() != null && !"".equals(dto.getDescription()), RecordProblem::getDescription, dto.getDescription())
                .orderByDesc(RecordProblem::getDescription);
        List<RecordProblem> list = recordProblemDao.selectList(queryWrapper);
        List<ProblemBaseDto> result = null;
        if (!CollectionUtils.isEmpty(list)) {
            result = list.stream().map(item -> {
                ProblemBaseDto problemDto = new ProblemBaseDto();
                problemDto.setId(item.getId());
                problemDto.setDescription(item.getDescription());
                problemDto.setQuestionType(item.getQuestionType());
                return problemDto;
            }).collect(Collectors.toList());
        }
        return result;
    }
}
