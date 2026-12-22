package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.recordOptionDto.BatchAddOrUpdateOptionsDto;
import com.example.dto.recordOptionDto.OptionAddOrUpdateDto;
import com.example.dto.recordOptionDto.RecordOptionDto;
import com.example.dto.recordOptionDto.RemoveOptionsDto;
import com.example.pojo.RecordOption;

import java.util.List;

/**
 * <p>
 * 记录选择题选项表 服务类
 * </p>
 *
 * @author cyl
 * @since 2023年02月12日
 */
public interface RecordOptionService extends IService<RecordOption> {
    /**
     * 批量新增或者修改选项
     */
    public void batchAddOrUpdateOptionsDto(List<BatchAddOrUpdateOptionsDto> list, Integer createUser, Long bindProblem);

    /**
     * 批量删除选项
     */
    public void batchRemoveOptionsDto(RemoveOptionsDto dto);

    /**
     * 根据关联问题id查询选项
     */
    public List<RecordOptionDto> queryOptionsByProblemId(Integer problemId);
}
