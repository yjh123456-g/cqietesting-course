package com.example.controller;


import com.example.dto.TreeNode;
import com.example.dto.base.ResultBase;
import com.example.dto.baseUserDto.UserBaseDto;
import com.example.dto.hospitalDto.*;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.service.MedicalAuthorizedHospitalService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 授权医院 前端控制器
 * </p>
 *
 * @author cyl
 * @since 2023年03月15日
 */
@RestController
@RequestMapping("/medicalAuthorizedHospital")
public class MedicalAuthorizedHospitalController {

    @Autowired
    MedicalAuthorizedHospitalService medicalAuthorizedHospitalService;

    /**
     * 新增授权医院
     */
    @ApiOperation("新增授权医院")
    @PostMapping("/addAuthorizedHospital")
    public ResultBase<Void> addAuthorizedHospital(@RequestBody HospitalAddDto dto) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        medicalAuthorizedHospitalService.addAuthorizedHospital(dto, userDto);
        return ResultBase.success("新增成功");
    }

    /**
     * 禁用/启用授权医院
     */
    @ApiOperation("禁用/启用授权医院")
    @PostMapping("/updateAuthorizedHospital/{id}")
    public ResultBase<Void> updateAuthorizedHospital(@PathVariable("id") Integer id) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        medicalAuthorizedHospitalService.updateAuthorizedHospital(id, userDto);
        return ResultBase.success("状态修改成功");
    }

    /**
     * 获取医院父级属性选项
     * @return
     */
    @ApiOperation("获取医院父级属性选项")
    @GetMapping("/options")
    public ResultBase<List<TreeNode>> options() {
        return ResultBase.successData(medicalAuthorizedHospitalService.getOptions());
    }
    /**
     * 授权医院列表
     */
    @ApiOperation("授权医院列表")
    @PostMapping("/page")
    public ResultBase<List<MedicalAuthorizedHospitalDto>> page(@RequestBody MedicalAuthorizedHospitalPo dto) {
        return medicalAuthorizedHospitalService.queryByPage(dto);
    }

    /**
     * 授权医院列表
     */
    @ApiOperation("授权医院列表")
    @PostMapping("/list")
    public ResultBase<List<MedicalAuthorizedHospitalDto>> list(@RequestBody MedicalAuthorizedHospitalPo dto) {
        return ResultBase.successData(medicalAuthorizedHospitalService.queryAll(dto));
    }

    /**
     * 根据ID获取授权医院信息
     */
    @ApiOperation("根据ID获取授权医院信息")
    @GetMapping("/detail/{id}")
    public ResultBase<MedicalAuthorizedHospitalDto> detail(@PathVariable("id") Long id) {
        return ResultBase.successData(medicalAuthorizedHospitalService.queryById(id));
    }

    /**
     * 保存授权医院
     */
    @ApiOperation("保存授权医院")
    @PostMapping("/save")
    public ResultBase<Void> save(@RequestBody HospitalBaseDto dto) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        Boolean ret = medicalAuthorizedHospitalService.addOrUpdate(dto, userDto);
        if(ret)
            return ResultBase.success("保存成功！");
        else
            return ResultBase.fail("保存失败！");
    }

    /**
     * 禁用/启用授权医院
     */
    @ApiOperation("禁用/启用授权医院")
    @PostMapping("/status/{id}")
    public ResultBase<Void> changeStatus(@PathVariable("id") Long id) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        int ret = medicalAuthorizedHospitalService.updateStatus(id, userDto);
        if(ret>0)
            return ResultBase.success("状态修改成功！");
        else
            return ResultBase.fail("状态修改失败！");
    }

    /**
     * 根据科室id查询授权医院
     */
    @ApiOperation("根据ID删除授权医院")
    @PostMapping("/remove/{id}")
    public ResultBase<Void> remove(@PathVariable("id") Long id) {
        if(medicalAuthorizedHospitalService.removeOne(id))
            return ResultBase.success("删除成功！");
        else
            return ResultBase.fail("删除失败！");
    }

    /**
     * 根据科室id查询授权医院
     */
    @ApiOperation("根据ID删除授权医院")
    @PostMapping("/removes")
    public ResultBase<Void> removeBatch(@RequestBody List<Long> ids) {
        if(medicalAuthorizedHospitalService.removeBatch(ids))
            return ResultBase.success("批量删除成功！");
        else
            return ResultBase.fail("批量删除失败！");
    }

    @ApiOperation("获取医院下拉列表")
    @GetMapping("/ddlist")
    public ResultBase<List<HospitalDropdownDto>> adminList(){
        return ResultBase.successData(medicalAuthorizedHospitalService.getDropdownList());
    }
}

