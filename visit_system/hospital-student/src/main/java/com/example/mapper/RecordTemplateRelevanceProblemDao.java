package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.dto.relevanceDto.RelevanceDto;
import com.example.pojo.RecordTemplateRelevanceProblem;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 问卷模板和问题关联表 Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年03月15日
 */
@Mapper
public interface RecordTemplateRelevanceProblemDao extends BaseMapper<RecordTemplateRelevanceProblem> {


    /**
     * 根据模板id 查询关联关系
     *
     * @param templateId
     * @return
     */
    @Select("select id,problem_id as problemId,seat,score from record_template_relevance_problem where template_id=#{templateId}")
    public List<RelevanceDto> findRelevanceDtoByTemplateId(@Param("templateId") Long templateId);

    /**
     * 根据模板id 删除关联关系
     */
    @Delete("delete from record_template_relevance_problem where template_id=#{templateId}")
    public void deleteByTemplateId(@Param("templateId") Long templateId);

    /**
     * 批量新增
     *
     * @param relevance
     */
    void batchInsert(@Param("relevance") List<RecordTemplateRelevanceProblem> relevance);


    @Select("select id,problem_id as problemId,seat,score from record_template_relevance_problem where problem_id=#{problemId}")
    List<RelevanceDto> findRelevanceByProblemId(@Param("problemId") Long problemId);
}
