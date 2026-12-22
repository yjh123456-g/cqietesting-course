package com.example.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pojo.RecordWriteContent;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 患者填写内容表 Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年02月12日
 */
@Mapper
public interface RecordWriteContentDao extends BaseMapper<RecordWriteContent> {
    default List<RecordWriteContent> queryContentByProblemId(Long problemId) {
        LambdaQueryWrapper<RecordWriteContent> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(RecordWriteContent::getBindProblem, problemId);
        return this.selectList(queryWrapper);
    }

    /**
     * 根据3个id查询填写情况
     *
     * @param patientId  患者id
     * @param problemId  问题id
     * @param templateId 模板id
     * @return
     */
    default RecordWriteContent queryContentByThreeId(Integer patientId, Integer problemId, Integer templateId) {
        LambdaQueryWrapper<RecordWriteContent> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(problemId != null, RecordWriteContent::getBindProblem, problemId)
                //  .eq(patientId != null, RecordWriteContent::getBindPatient, patientId)
                .eq(templateId != null, RecordWriteContent::getBindTemplate, templateId);
        return this.selectOne(queryWrapper);
    }


    /**
     * 根据模板id 删除填写情况
     *
     * @param
     */
    @Delete("delete from record_write_content where bind_template=#{templateId}")
    void deleteByTemplateId(@Param("templateId") Long templateId);

    /**
     * 根据模板id 查询相关的填写情况集合
     */
    @Select("select * from record_write_content where bind_record=#{recordId}")
    List<RecordWriteContent> findByRecordId(@Param("recordId") Integer recordId);


    default List<RecordWriteContent> queryContentByProblemIds(List<Long> collect, Integer recordId) {
        LambdaQueryWrapper<RecordWriteContent> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(RecordWriteContent::getBindProblem, collect).eq(RecordWriteContent::getBindRecord, recordId);
        return this.selectList(queryWrapper);
    }
}
