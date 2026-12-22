package com.example.controller;


import com.example.dto.dataDictionaryDto.AddOrUpdateDictionaryDto;
import com.example.dto.dataDictionaryDto.DataDictionaryDto;
import com.example.dto.dataDictionaryDto.DictionaryTypeDto;
import com.example.dto.dataDictionaryDto.UpdateDictionaryValidDto;
import com.example.dto.base.ListResult;
import com.example.dto.base.ResultBase;
import com.example.exception.BizAssertUtils;
import com.example.pojo.DataDictionary;
import com.example.service.DataDictionaryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author cyl
 * @since 2023年02月07日
 */
@RestController
@RequestMapping("/dataDictionary")
@Api(tags = "数据字典接口文档")
public class DataDictionaryController {


    @Autowired
    DataDictionaryService dataDictionaryService;

    /**
     * 返回全部的数据字典类型
     */
    @ApiOperation("返回全部的数据字典类型")
    @GetMapping("/getAllDictionaryType")
    public ListResult<DictionaryTypeDto> getAllDictionaryType() {
        List<DictionaryTypeDto> list = dataDictionaryService.getAllDictionaryType();
        return ListResult.from(list);
    }

    /**
     * 返回指定数据字典类型
     */
    @ApiOperation("返回指定数据字典类型")
    @GetMapping("/getDictionaryByType")
    public ListResult<DataDictionary> getDictionaryByType(String t) {
        List<DataDictionary> list = dataDictionaryService.getDictionaryByType(t);
        return ListResult.from(list);
    }

    /**
     * 新增数据字典项
     */
    @ApiOperation("新增数据字典项接口")
    @PostMapping("/addDataDictionary")
    public ResultBase<Void> addDataDictionary(@RequestBody @Validated AddOrUpdateDictionaryDto dictionaryDto) {
        BizAssertUtils.isNull(dictionaryDto.getId(), "新增数据字典不需要id");
        dataDictionaryService.addOrUpdateDataDictionary(dictionaryDto);
        return ResultBase.success("新增成功");
    }

    /**
     * 停用/启用数据字典项
     */
    @ApiOperation("停用/启用数据字典项")
    @PutMapping("/updateDictionaryValid")
    public ResultBase<Void> updateDictionaryValid(@RequestBody @Validated UpdateDictionaryValidDto validDto) {
        Boolean flag = dataDictionaryService.updateDictionaryValid(validDto);
        if (flag) {
            return ResultBase.success("启用成功");
        }
        return ResultBase.success("停用成功");
    }

    /**
     * 修改数据字典项
     */
    @ApiOperation("修改数据字典项接口")
    @PutMapping("/updateDataDictionary")
    public ResultBase<Void> updateDataDictionary(@RequestBody @Validated AddOrUpdateDictionaryDto dictionaryDto) {
        BizAssertUtils.notNull(dictionaryDto.getId(), "修改数据字典需要id");
        dataDictionaryService.addOrUpdateDataDictionary(dictionaryDto);
        return ResultBase.success("修改成功");
    }

    /**
     * 根据id删除数据字典项
     * 是否需要？删除了那些已经被使用过的字典项数据怎么办？
     */
    @ApiOperation("删除数据字典项")
    @DeleteMapping("/deleteDataDictionary/{id}")
    public ResultBase<Void> deleteDataDictionary(@PathVariable("id") Integer id) {
        dataDictionaryService.deleteDataDictionary(id);
        return ResultBase.success("删除成功");
    }

    /**
     * 查询全部数据字典项
     */
    @ApiOperation("查询全部数据字典项")
    @GetMapping("/getAllDictionary")
    public ResultBase<Map<String, List<DataDictionaryDto>>> getAllDictionary() {
        List<DataDictionaryDto> list = dataDictionaryService.getAllDictionary();
        Map<String, List<DataDictionaryDto>> collect = list.stream().collect(Collectors.groupingBy(DataDictionaryDto::getTypeCode));
        return ResultBase.successData(collect);
    }

}

