package com.example.controller;

import com.example.dto.base.ListResult;
import com.example.dto.base.ResultBase;
import com.example.dto.hospitalDto.HospitalDropdownDto;
import com.example.pojo.DataDictionary;
import com.example.service.DataDictionaryService;
import com.example.service.MedicalAuthorizedHospitalService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author WuJianQiang
 * @date : 2024/6/11
 */
@RestController
@RequestMapping("/noauth")
@Api(value = "NoAuthController",tags = "不需要登录接口文档")
@Slf4j

public class NoAuthController {
    @Resource
    private MedicalAuthorizedHospitalService medicalAuthorizedHospitalService;
    @Resource
    private DataDictionaryService dataDictionaryService;

    @ApiOperation("获取医院下拉列表")
    @GetMapping("/ddlist")
    public ResultBase<List<HospitalDropdownDto>> adminList(){
        return ResultBase.successData(medicalAuthorizedHospitalService.getDropdownList());
    }
    @ApiOperation("返回指定数据字典类型")
    @GetMapping("/getDictionaryByType")
    public ListResult<DataDictionary> getDictionaryByType(String t) {
        if (t.equals("016") || t.equals("017")){
            List<DataDictionary> list = dataDictionaryService.getDictionaryByType(t);
            return ListResult.from(list);
        }else {
            return ListResult.from(null);
        }
    }

}
