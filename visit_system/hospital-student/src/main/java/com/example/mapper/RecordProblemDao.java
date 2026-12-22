package com.example.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.RecordProblemDto.QueryBaseProblemByPageDto;
import com.example.pojo.RecordProblem;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 随访记录问题表 Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年02月12日
 */
@Mapper
public interface RecordProblemDao extends BaseMapper<RecordProblem> {

    /**
     * 根据问题id集合查询问题
     *
     * @param ids
     * @return
     */
    default List<RecordProblem> batchFindProblemByIds(List<Long> ids) {
        LambdaQueryWrapper<RecordProblem> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(RecordProblem::getId, ids);
        return this.selectList(queryWrapper);
    }

    /**
     * 根据条件分页查询问题基本信息
     *
     * @param dto
     * @return
     */
    default Page<RecordProblem> queryBaseProblemByPage(QueryBaseProblemByPageDto dto) {
        Page<RecordProblem> problemPage = new Page<>(dto.getCurrentPage(), dto.getPageSize());
        LambdaQueryWrapper<RecordProblem> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(dto.getQuestionType() != null && !"".equals(dto.getQuestionType()), RecordProblem::getQuestionType, dto.getQuestionType())
                .like(dto.getDescription() != null && !"".equals(dto.getDescription()), RecordProblem::getDescription, dto.getDescription())
                .orderByDesc(RecordProblem::getCreateTime);
        return this.selectPage(problemPage, queryWrapper);
    }
}
