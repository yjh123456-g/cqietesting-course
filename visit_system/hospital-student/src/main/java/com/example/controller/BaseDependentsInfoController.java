package com.example.controller;


import com.example.dto.base.ListResult;
import com.example.dto.base.ResultBase;
import com.example.dto.baseDependentDto.AddOrUpdateDependentDto;
import com.example.dto.baseDependentDto.QueryDependentByPageDto;
import com.example.dto.basePatientDto.PatientListDto;
import com.example.dto.basePatientDto.PatientPageDto;
import com.example.pojo.BaseDependentsInfo;
import com.example.pojo.BasePatientInfo;
import com.example.service.BaseDependentsInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * <p>
 * 家属表 前端控制器
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Api("家属")
@RestController
@RequestMapping("/baseDependentsInfo")
public class BaseDependentsInfoController {

    @Autowired
    BaseDependentsInfoService baseDependentsInfoServiceL;

    @ApiOperation("添加家属")
    @PostMapping("/add")
    public ResultBase<Void> add(@RequestBody @Validated AddOrUpdateDependentDto dto){
        baseDependentsInfoServiceL.add(dto);
        return ResultBase.success();
    }

    @ApiOperation("删除家属")
    @GetMapping("/delete/{id}")
    public ResultBase<Void> delete(@PathVariable("id") Integer dependentId){
        baseDependentsInfoServiceL.delete1(dependentId);
        return ResultBase.success();
    }

    @ApiOperation("根据ID获取详情")
    @GetMapping("/detail/{id}")
    public ResultBase<BaseDependentsInfo> detail(@PathVariable("id") Integer id){
        return ResultBase.successData(baseDependentsInfoServiceL.getById(id));
    }

    @ApiOperation("通过患者id获取家属")
    @PostMapping("/getDependentsList/{id}")
    public ListResult<AddOrUpdateDependentDto> getDependentsList(@PathVariable("id") Integer id) {
       List<AddOrUpdateDependentDto>  list = baseDependentsInfoServiceL.getDependentsList(id);
       return ListResult.from(list);
    }
    @ApiOperation("分页列表")
    @PostMapping("/page")
    public ResultBase<List<QueryDependentByPageDto>> page(@RequestBody QueryDependentByPageDto dto) {
        return baseDependentsInfoServiceL.queryByPage(dto);
    }
}

