package com.example.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.base.PageResult;
import com.example.dto.base.ResultBase;
import com.example.dto.basePatientDto.*;
import com.example.dto.recordFollowUpDto.FollowUpPatientDto;
import com.example.dto.recordTemplateDto.QueryTemplateByPageDto;
import com.example.dto.recordTemplateDto.RecordTemplateDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.service.BasePatientInfoService;
import com.example.service.common.UserCheckUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 患者表 前端控制器
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@RestController
@RequestMapping("/basePatientInfo")
@Api("患者接口文档")
public class BasePatientInfoController {

    @Autowired
    private BasePatientInfoService patientInfoService;

    @ApiOperation("获取患者二维码和id")
    @GetMapping("/getQrCode")
    public ResultBase<QrCodeAndIdDto> getQrCode() {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BizAssertUtils.isTrue(userDto.getRole().equals("005888")
                || userDto.getRole().equals("005222"), "您没有权限查看护士二维码");
        String qrCodeUrl = patientInfoService.getQrCode();
        QrCodeAndIdDto qrCodeAndIdDto = new QrCodeAndIdDto();
        qrCodeAndIdDto.setQrCodeUrl(qrCodeUrl);
        qrCodeAndIdDto.setId(ThreadLocalTokenContextHolder.getUserDto().getId());
        return ResultBase.successData(qrCodeAndIdDto);
    }

    @ApiOperation("通过患者id获取患者信息进行家属绑定")
    @GetMapping("/getBingDingInfo/{patientId}")
    public ResultBase<BindingInfoDto> getBingDingInfo(@PathVariable("patientId") Integer patientId) {
        BindingInfoDto bingDingInfo = patientInfoService.getBingDingInfo(patientId);
        return ResultBase.successData(bingDingInfo);
    }

    @ApiOperation("患者基本信息页面信息获取")
    @GetMapping("/getPatientInfoById")
    public ResultBase<PatientInfoDto> getUserInfoById() {
        PatientInfoDto userInfo = patientInfoService.getUserInfoById();
        return ResultBase.successData(userInfo);
    }

    @ApiOperation("获取患者修改前信息")
    @GetMapping("/getBasePatientInfoById")
    public ResultBase<BasePatientInfoDto> getBaseUserInfo() {
        BasePatientInfoDto baseUserInfo = patientInfoService.getBaseUserInfo();
        return ResultBase.successData(baseUserInfo);
    }

    @ApiOperation("患者信息修改接口")
    @PostMapping("/updateUserInfo")
    public ResultBase<Void> UpdateUserInfo(@ApiParam(value = "修改页面基础信息表", required = true) @RequestBody BasePatientInfoDto userInfoDto) {
//        System.out.println(userInfoDto);
        Boolean flag = patientInfoService.UpdateUserInfo(userInfoDto);
        if (flag)
            return ResultBase.success("修改成功");
        return ResultBase.fail("修改失败");
    }

    @ApiOperation("预约链接获取")
    @PostMapping("/getLink")
    public ResultBase<String> getLink() {
        String link = patientInfoService.getLink();
        return ResultBase.successData(link);
    }


    @ApiOperation("根据患者id确认宣教")
    @PostMapping("/confirmEducation")
    public ResultBase<Void> confirmEducation(@RequestBody @Validated ConfirmEducationDto confirmEducationDto) {
        patientInfoService.confirmEducation(confirmEducationDto);
        return ResultBase.success();

    }

    /**
     * 按照当前登录用户分页查看关联患者基本信息
     */
    @PostMapping("/queryPatientByPage")
    @ApiOperation("按照当前登录用户分页查看关联患者基本信息")
    public PageResult<FollowUpPatientDto> queryPatientByPage(@RequestBody @Validated QueryByPageDto dto) {
        ThreadUserDto userDto = UserCheckUtil.isAdminOrNurse(ThreadLocalTokenContextHolder.getUserDto());
        dto.setNurseId(userDto.getUserId());
        Page<FollowUpPatientDto> dtoPage = patientInfoService.queryPatientByPage(dto);
        return PageResult.from(dtoPage);
    }

    /**
     * 分页列表
     */
    @ApiOperation("分页列表")
    @PostMapping("/page")
    public ResultBase<List<PatientListDto>> page(@RequestBody PatientPageDto dto) {
        return patientInfoService.queryByPage(dto);
    }

    /**
     * 所有列表
     */
    @ApiOperation("所有列表")
    @PostMapping("/list")
    public ResultBase<List<PatientListDto>> list(@RequestBody PatientPageDto dto) {
        return ResultBase.successData(patientInfoService.queryAll(dto));
    }

    /**
     * 根据ID获取护士信息
     */
    @ApiOperation("根据ID获取详情")
    @GetMapping("/detail/{id}")
    public ResultBase<PatientDetailDto> detail(@PathVariable("id") Long id) {
        return ResultBase.successData(patientInfoService.queryById(id));
    }

    /**
     * 保存护士信息
     */
    @ApiOperation("保存信息")
    @PostMapping("/save")
    public ResultBase<Void> save(@RequestBody PatientAddOrUpdateDto dto) {
        Boolean ret = patientInfoService.addOrUpdate(dto);
        if(ret)
            return ResultBase.success("保存成功！");
        else
            return ResultBase.fail("保存失败！");
    }

    /**
     * 根据id删除护士信息
     */
    @ApiOperation("根据ID删除信息")
    @PostMapping("/remove/{id}")
    public ResultBase<Void> remove(@PathVariable("id") Long id) {
        if(patientInfoService.removeOne(id))
            return ResultBase.success("删除成功！");
        else
            return ResultBase.fail("删除失败！");
    }

    /**
     * 根据id批量删除护士信息
     */
    @ApiOperation("根据ID批量删除信息")
    @PostMapping("/removes")
    public ResultBase<Void> removeBatch(@RequestBody List<Long> ids) {
        if(patientInfoService.removeBatch(ids))
            return ResultBase.success("批量删除成功！");
        else
            return ResultBase.fail("批量删除失败！");
    }

}

