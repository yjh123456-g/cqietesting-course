package com.example.controller;


import com.example.dto.base.PageResult;
import com.example.dto.base.ResultBase;
import com.example.dto.baseAdminDto.NurseListDto;
import com.example.dto.baseNurseDto.*;
import com.example.dto.imageRescourceDto.ImageUploadResultDto;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.service.BaseNurseInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 护士表 前端控制器
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@RestController
@RequestMapping("/baseNurseInfo")
@Api(tags = "护士信息接口文档")
public class BaseNurseInfoController {

    @Autowired
    private BaseNurseInfoService baseNurseInfoService;

    @ApiOperation("患者注册扫描二维码后护士信息和医院信息返回接口")
    @PostMapping("/passQrCode/{check}")
    public ResultBase<QrCodeNurseInfoDto> passQrCode(@PathVariable("check") String check) {
        QrCodeNurseInfoDto qrCodeNurseInfoDto = baseNurseInfoService.passQrCode(check);
        return ResultBase.successData(qrCodeNurseInfoDto);
    }

    @ApiOperation("护士头像保存")
    @PostMapping("/preservationHead")
    public ResultBase<Void> preservationHead(@RequestBody @Validated ImageUploadResultDto dto) {
        baseNurseInfoService.preservationHead(dto,ThreadLocalTokenContextHolder.getUserDto().getUserId(),"009001");
        return ResultBase.success();
    }

    @ApiOperation("护士信息获取")
    @GetMapping("/getInfo")
    public ResultBase<BaseInfoDto> getInfo() {
        return baseNurseInfoService.getInfo();
    }

    @ApiOperation("病患查询")
    @PostMapping("/queryList")
    public PageResult<QueryPatientListDto> queryPatient(@RequestBody QueryConditionDto queryConditionDto) {

        return baseNurseInfoService.queryPatient(queryConditionDto);
    }

    @ApiOperation("护士二维码查询接口")
    @PostMapping("/queryQrcode")
    public ResultBase<ImageUploadResultDto> queryQrcode(@RequestParam Integer nurseUserId) {
        Integer id = null;
        if (nurseUserId == null) {
            id = ThreadLocalTokenContextHolder.getUserDto().getUserId();
        } else {
            id = nurseUserId;
        }
        ImageUploadResultDto imageUploadResultDto = baseNurseInfoService.queryQrcode(id);
        return ResultBase.successData(imageUploadResultDto);
    }

    @ApiOperation("护士二维码生成接口")
    @PostMapping("/createQrcode")
    public ResultBase<ImageUploadResultDto> createQrcode(@RequestParam Integer nurseUserId) {
        Integer id = null;
        if (nurseUserId == null) {
            id = ThreadLocalTokenContextHolder.getUserDto().getUserId();
        } else {
            id = nurseUserId;
        }
        ImageUploadResultDto imageUploadResultDto = baseNurseInfoService.createQrcode(id);
        return ResultBase.successData(imageUploadResultDto);
    }



//    @ApiOperation("护士信息修改")
//    @PostMapping("/updateNurseInfo")
//    public ResultBase<Void> updateNurseInfo(@RequestBody UpdateNurseInfoDto dto) {
//
//    }


    @ApiOperation("获取医院下拉列表")
    @GetMapping("/ddlist")
    public ResultBase<List<NurseDropdownDto>> adminList(){
        return ResultBase.successData(baseNurseInfoService.getDropdownList());
    }

    /**
     * 护士分页列表
     */
    @ApiOperation("护士分页列表")
    @PostMapping("/page")
    public ResultBase<List<NurseListDto>> page(@RequestBody NursePageDto dto) {
        return baseNurseInfoService.queryByPage(dto);
    }

    /**
     * 所有列表
     */
    @ApiOperation("所有护士列表")
    @PostMapping("/list")
    public ResultBase<List<NurseListDto>> list(@RequestBody NursePageDto dto) {
        return ResultBase.successData(baseNurseInfoService.queryAll(dto));
    }

    /**
     * 根据ID获取护士信息
     */
    @ApiOperation("根据ID获取护士信息")
    @GetMapping("/detail/{id}")
    public ResultBase<NurseResultDto> detail(@PathVariable("id") Long id) {
        return ResultBase.successData(baseNurseInfoService.queryById(id));
    }

    /**
     * 保存护士信息
     */
    @ApiOperation("保存护士信息")
    @PostMapping("/save")
    public ResultBase<Void> save(@RequestBody NurseInfoAddOrUpdateDto dto) {
        Boolean ret = baseNurseInfoService.addOrUpdate(dto);
        if(ret)
            return ResultBase.success("保存成功！");
        else
            return ResultBase.fail("保存失败！");
    }

    /**
     * 根据id删除护士信息
     */
    @ApiOperation("根据ID删除护士信息")
    @PostMapping("/remove/{id}")
    public ResultBase<Void> remove(@PathVariable("id") Long id) {
        if(baseNurseInfoService.removeOne(id))
            return ResultBase.success("删除成功！");
        else
            return ResultBase.fail("删除失败！");
    }

    /**
     * 根据id批量删除护士信息
     */
    @ApiOperation("根据ID批量删除护士信息")
    @PostMapping("/removes")
    public ResultBase<Void> removeBatch(@RequestBody List<Long> ids) {
        if(baseNurseInfoService.removeBatch(ids))
            return ResultBase.success("批量删除成功！");
        else
            return ResultBase.fail("批量删除失败！");
    }
}

