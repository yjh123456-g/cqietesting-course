package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.dataDictionaryDto.AddOrUpdateDictionaryDto;
import com.example.dto.dataDictionaryDto.DataDictionaryDto;
import com.example.dto.dataDictionaryDto.DictionaryTypeDto;
import com.example.dto.dataDictionaryDto.UpdateDictionaryValidDto;
import com.example.pojo.DataDictionary;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author cyl
 * @since 2023年02月07日
 */
public interface DataDictionaryService extends IService<DataDictionary> {

    /**
     * 返回全部的数据字典类型
     */
    List<DictionaryTypeDto> getAllDictionaryType();

    /**
     * 返回指定数据字典类型
     */
    List<DataDictionary> getDictionaryByType(String type);

    /**
     * 返回指定数据字典的desc
     */
    String getDesc(String type, String code);

    /**
     * 新增数据字典项
     */
    void addOrUpdateDataDictionary(AddOrUpdateDictionaryDto dictionaryDto);

    /**
     * 停用/启用数据字典项
     */
    Boolean updateDictionaryValid(UpdateDictionaryValidDto validDto);

    /**
     * 根据id删除数据字典项
     */
    void deleteDataDictionary(Integer id);

    /**
     * 查询全部数据字典项
     */
    List<DataDictionaryDto> getAllDictionary();
}
