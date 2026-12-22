package com.example.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pojo.RecordOption;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 记录选择题选项表 Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年02月12日
 */
@Mapper
public interface RecordOptionDao extends BaseMapper<RecordOption> {
    /**
     * 根据关联问题id查询选项
     */
    default List<RecordOption> queryOptionsByProblemIds(List<Long> problemIds) {
        LambdaQueryWrapper<RecordOption> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(RecordOption::getBindProblem, problemIds).orderByAsc(RecordOption::getId);
        return this.selectList(queryWrapper);
    }


}
