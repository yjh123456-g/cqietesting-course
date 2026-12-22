package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.SnowflakeUtils;
import com.example.dto.recordContentDto.AddUpdateContentDto;
import com.example.dto.recordContentDto.BatchAddOrUpdateContentDto;
import com.example.dto.relevanceDto.RelevanceDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadUserDto;
import com.example.mapper.*;
import com.example.pojo.RecordFollowUp;
import com.example.pojo.RecordTemplate;
import com.example.pojo.RecordWriteContent;
import com.example.service.RecordWriteContentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 患者填写内容表 服务实现类
 * </p>
 *
 * @author cyl
 * @since 2023年02月12日
 */
@Service
public class RecordWriteContentServiceImpl extends ServiceImpl<RecordWriteContentDao, RecordWriteContent> implements RecordWriteContentService {

    @Autowired
    RecordWriteContentDao recordWriteContentDao;

    @Autowired
    RecordFollowUpDao recordFollowUpDao;//随访记录

    @Autowired
    RecordTemplateDao recordTemplateDao;

    @Autowired
    FiveSheetsDao fiveSheetsDao;

    @Autowired
    RecordTemplateRelevanceProblemDao recordTemplateRelevanceProblemDao;

    @Autowired
    SnowflakeUtils snowflakeUtils;

    /**
     * 一份记录的多个问题填写情况
     *
     * @param
     */
    @Transactional
    @Override
    public void addUpdateContent(AddUpdateContentDto dto, ThreadUserDto userDto) {

        RecordFollowUp recordFollowUp = recordFollowUpDao.selectById(dto.getBindRecord());//拿到随访记录
        BizAssertUtils.notNull(recordFollowUp, "该随访记录不存在");
        RecordTemplate recordTemplate = recordTemplateDao.selectById(recordFollowUp.getTemplateId());//拿到问卷
        BizAssertUtils.notNull(recordTemplate, "该随访问卷不存在");
        //校验填写的问题是否是该问卷
        List<RelevanceDto> relevanceDtoList = recordTemplateRelevanceProblemDao.findRelevanceDtoByTemplateId(recordFollowUp.getTemplateId());
        List<Long> bindProblemList = relevanceDtoList.stream().map(RelevanceDto::getProblemId).collect(Collectors.toList());
        dto.getBatchList().forEach(item -> {
            BizAssertUtils.isTrue(bindProblemList.contains(item.getBindProblem()), "该问题不属于该问卷");
        });
        //校验用户权限
        boolean isPatient = "005000".equals(userDto.getRole());
        if (isPatient) {
            //如果是患者只能填写默认问卷
            BizAssertUtils.isTrue("003001".equals(recordTemplate.getType()), "患者无填写权限");
        }
        //新增或者修改的数据集合
        List<RecordWriteContent> targetList = new ArrayList<>();
        //根据随访记录id，查询到填写情况
        List<RecordWriteContent> writeRecords = new ArrayList<>();
        writeRecords = recordWriteContentDao.findByRecordId(dto.getBindRecord());
        //将参数中的数据根据问题id进行分开
        Map<Long, BatchAddOrUpdateContentDto> collect = dto.getBatchList().stream().collect(Collectors.toMap(BatchAddOrUpdateContentDto::getBindProblem, Function.identity()));
        //数据库中有的进行修改逻辑
        writeRecords.forEach(item -> {
            //患者没有修改权限
            if (!isPatient) {
                BatchAddOrUpdateContentDto updateDto = collect.remove(item.getBindProblem());
                if (Objects.nonNull(updateDto)) {
                    RecordWriteContent writeContent = new RecordWriteContent();
                    writeContent.setId(item.getId());
                    writeContent.setBindTemplate(item.getBindTemplate());
                    writeContent.setBindProblem(item.getBindProblem());
                    writeContent.setBindRecord(item.getBindRecord());
                    writeContent.setUpdateUserId(userDto.getUserId());
                    //修改的
                    if ("008002".equals(updateDto.getProblemType())) {//简答题
                        writeContent.setContent(updateDto.getContent());
                    } else if ("008001".equals(updateDto.getProblemType()) || "008003".equals(updateDto.getProblemType())) {
                        writeContent.setBindOption(updateDto.getBindOption().stream().map(i -> i + "").collect(Collectors.joining("-")));
                    } else {
                        BizAssertUtils.isTrue(false, "请选择正确的问题类型");
                    }
                    //加入需要修改的列表
                    targetList.add(writeContent);
                }
            } else {
                BizAssertUtils.isTrue(false, "患者不能修改填写内容");
            }
        });
        //如果还有，就走新增
        if (!CollectionUtils.isEmpty(collect)) {
            collect.values().forEach(item -> {
                RecordWriteContent writeContent = new RecordWriteContent();
                writeContent.setBindTemplate(recordTemplate.getId());
                writeContent.setBindProblem(item.getBindProblem());
                writeContent.setBindRecord(recordFollowUp.getId());
                writeContent.setCreateUserId(userDto.getUserId());
                if ("008002".equals(item.getProblemType())) {//简答题
                    writeContent.setContent(item.getContent());
                } else {
                    writeContent.setBindOption(
                            item.getBindOption().stream().map(i -> i + "").collect(Collectors.joining("-")));
                }
                //新增
                targetList.add(writeContent);
            });
            //如果每个问题都填写完，则修改状态为已完成
            if (bindProblemList.size() == (collect.size() + writeRecords.size()))
                //修改随访记录状态为已完成
                recordFollowUpDao.update(Wrappers.lambdaUpdate(RecordFollowUp.class).set(RecordFollowUp::getStatus, "002002")
                        .eq(RecordFollowUp::getId, recordFollowUp.getId()));
//                LambdaUpdateWrapper<RecordFollowUp> updateWrapper = new LambdaUpdateWrapper<>();
//                LambdaUpdateWrapper<RecordFollowUp> updateWrapper = new LambdaUpdateWrapper<>();
//                updateWrapper.set(RecordFollowUp::getStatus, "002002")
//                    .eq(RecordFollowUp::getId, recordFollowUp.getId());
//            this.update(null, updateWrapper);
//                recordFollowUpDao.updateStatusByRecordId("002002", recordFollowUp.getId());
        }

        this.saveOrUpdateBatch(targetList);
    }
}
