package com.example.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.RecordProblemDto.*;
import com.example.pojo.RecordProblem;

import java.util.List;

/**
 * <p>
 * 随访记录问题表 服务类
 * </p>
 *
 * @author cyl
 * @since 2023年02月12日
 */
public interface RecordProblemService extends IService<RecordProblem> {

    /**
     * 新增问题/修改问题
     */
    public void addOrUpdateProblem(AddOrUpdateProblemDto AddOrUpdateProblemDto);

    /**
     * 删除问题
     */
    public void removeProblemById(Long problemId);
    /**
     * 根据关联的随访问卷id查询问题
     */
    public RecordProblemDto queryDetailProblemById(Long id);
    /**
     * 批量修改问题位置接口
     */
    void batchUpdatePosition(List<BatchUpdatePositionDto> positionDtoList);

    /**
     * 分页+条件查看问题的基本信息
     * @param dto
     * @return
     */
    Page<ProblemBaseDto> queryBaseProblemByPage(QueryBaseProblemByPageDto dto);

    List<ProblemBaseDto> queryAll(QueryBaseProblemDto dto);
}
