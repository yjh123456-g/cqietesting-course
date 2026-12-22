package com.example.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.base.PageResult;
import com.example.dto.base.ResultBase;
import com.example.dto.dedicalDepartmentDto.DepartmentAddUpdateDto;
import com.example.dto.dedicalDepartmentDto.DepartmentPageDto;
import com.example.dto.dedicalDepartmentDto.DepartmentResultDto;
import com.example.dto.hospitalDto.HospitalDropdownDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.pojo.MedicalDepartment;
import com.example.service.MedicalDepartmentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 医院科室表 前端控制器
 * </p>
 *
 * @author cyl
 * @since 2023年03月15日
 */
@RestController
@RequestMapping("/medicalDepartment")
@Api(tags = "科室管理")
public class MedicalDepartmentController {
    @Autowired
    private MedicalDepartmentService departmentService;

    /**
     * 新增科室
     */
    @ApiOperation("新增科室")
    @PostMapping("/addDepartment")
    public ResultBase<Void> addDepartment(@RequestBody DepartmentAddUpdateDto dto) {
        BizAssertUtils.isNull(dto.getId(), "新增科室id应该空");
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        departmentService.addDepartment(dto, userDto.getHospitalId());
        return ResultBase.success("新增成功");
    }

    /**
     * 删除科室
     */
    @ApiOperation("删除科室")
    @PostMapping("/deleteDepartment/{id}")
    public ResultBase<Void> deleteDepartment(@PathVariable("id") Integer id) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        departmentService.deleteDepartment(id, userDto.getHospitalId());
        return ResultBase.success("删除成功");
    }

    /**
     * 修改科室
     */
    @ApiOperation("修改科室")
    @PostMapping("/updateDepartment")
    public ResultBase<Void> updateDepartment(@RequestBody DepartmentAddUpdateDto dto) {
        BizAssertUtils.notNull(dto.getId(), "修改科室id不能为空");
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        departmentService.updateDepartment(dto, userDto.getHospitalId());
        return ResultBase.success("修改成功");
    }

    /**
     * 根据条件分页查询科室
     */
    @ApiOperation("根据条件分页查询科室")
    @PostMapping("/findDepartmentByPage")
    public PageResult<DepartmentResultDto> findDepartmentByPage(@RequestBody DepartmentPageDto dto) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        dto.setHospitalId(userDto.getHospitalId());
        Page<DepartmentResultDto> pageInfo = departmentService.findDepartmentByPage(dto);
        return PageResult.from(pageInfo);
    }

    /**
     * 根据科室id查询科室信息
     */
    @ApiOperation("根据科室id查询科室信息")
    @PostMapping("/findDepartment/{id}")
    public ResultBase<DepartmentResultDto> findDepartment(@PathVariable("id") Integer id) {
        DepartmentResultDto department = departmentService.findDepartment(id);
        return ResultBase.successData(department);
    }

    /**
     * 所属科室列表
     */
    @ApiOperation("所属科室列表")
    @PostMapping("/page")
    public ResultBase<List<DepartmentResultDto>> page(@RequestBody DepartmentPageDto dto) {
        return departmentService.queryByPage(dto);
    }

    /**
     * 所属科室列表
     */
    @ApiOperation("所属科室列表")
    @PostMapping("/list")
    public ResultBase<List<DepartmentResultDto>> list(@RequestBody DepartmentPageDto dto) {
        return ResultBase.successData(departmentService.queryAll(dto));
    }

    @ApiOperation("所属科室列表，根据当前登录护士找到该医院所有科室")
    @PostMapping("/listByNurse")
    public ResultBase<List<MedicalDepartment>> listByNurse() {
        return ResultBase.successData(departmentService.listByNurse());
    }

    /**
     * 根据ID获取所属科室信息
     */
    @ApiOperation("根据ID获取所属科室信息")
    @GetMapping("/detail/{id}")
    public ResultBase<DepartmentResultDto> detail(@PathVariable("id") Long id) {
        return ResultBase.successData(departmentService.queryById(id));
    }

    /**
     * 保存所属科室
     */
    @ApiOperation("保存所属科室")
    @PostMapping("/save")
    public ResultBase<Void> save(@RequestBody DepartmentAddUpdateDto dto) {
        departmentService.addOrUpdate(dto);
        return ResultBase.success("保存成功！");
    }

    /**
     * 根据科室id查询所属科室
     */
    @ApiOperation("根据ID删除所属科室")
    @PostMapping("/remove/{id}")
    public ResultBase<Void> remove(@PathVariable("id") Long id) {
        if(departmentService.removeOne(id))
            return ResultBase.success("删除成功！");
        else
            return ResultBase.fail("删除失败！");
    }

    /**
     * 根据科室id查询所属科室
     */
    @ApiOperation("根据ID删除所属科室")
    @PostMapping("/removes")
    public ResultBase<Void> removeBatch(@RequestBody List<Long> ids) {
        if(departmentService.removeBatch(ids))
            return ResultBase.success("批量删除成功！");
        else
            return ResultBase.fail("批量删除失败！");
    }

    @ApiOperation("获取科室下拉列表")
    @GetMapping("/ddlist/{id}")
    public ResultBase<List<HospitalDropdownDto>> hospitalList(@PathVariable("id") Long id){
        return ResultBase.successData(departmentService.getDropdownList(id));
    }
}

