package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.base.ResultBase;
import com.example.dto.baseDependentDto.AddOrUpdateDependentDto;
import com.example.dto.baseDependentDto.QueryDependentByPageDto;
import com.example.pojo.BaseDependentsInfo;

import java.util.List;

/**
 * <p>
 * 家属表 服务类
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
public interface BaseDependentsInfoService extends IService<BaseDependentsInfo> {

    /**
     * 修改或者添加家属
     * @param dto
     */
    void add(AddOrUpdateDependentDto dto);

    /**
     * 删除家属
     * @param dependentId
     */
    void delete1(Integer dependentId);

    /**
     * 通过患者id获取家属列表
     * @param id
     * @return
     */
    List<AddOrUpdateDependentDto> getDependentsList(Integer id);

    ResultBase<List<QueryDependentByPageDto>> queryByPage(QueryDependentByPageDto dto);
}
