package com.example.controller;


import com.example.dto.base.ResultBase;
import com.example.dto.medicalInfoDto.OperationInfo;
import com.example.dto.medicalInfoDto.OperationInfoResultDto;
import com.example.dto.medicalInfoDto.UpdateOperationInfo;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.service.MedicalInformationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 医疗信息表 前端控制器
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@RestController
@RequestMapping("/medicalInformation")
@Api(tags = "医疗信息接口文档")
public class MedicalInformationController {
    @Autowired
    private MedicalInformationService informationService;

    @ApiOperation("手术信息获取")
    @GetMapping({"/getOperationInfo/{patientId}", "/getOperationInfo"})
    public ResultBase<OperationInfoResultDto> getOperationInfo(@PathVariable("patientId") Integer patientId) {
        BizAssertUtils.notNull(patientId, "患者id不能为空");
        OperationInfoResultDto dto = informationService.getOperationInfo(patientId);

        return ResultBase.successData(dto);
    }

    @ApiOperation("手术信息录入")
    @PostMapping("/inputMedicalInfo")
    public ResultBase<Void> InputMedicalInfo(@RequestBody @Validated OperationInfo OperationInfo) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BizAssertUtils.isTrue(userDto.getRole().equals("005222"), "您没有权限录入手术信息");
        return informationService.inputMedicalInfoDto(OperationInfo, userDto.getUserId());
    }

    @ApiOperation("手术信息修改")
    @PostMapping("/updateMedicalInfo")
    public ResultBase<Void> updateMedicalInfo(@RequestBody @Validated UpdateOperationInfo info) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BizAssertUtils.isTrue(userDto.getRole().equals("005222"), "您没有权限修改手术信息");
        return informationService.updateMedicalInfo(info, userDto.getUserId());
    }
}

