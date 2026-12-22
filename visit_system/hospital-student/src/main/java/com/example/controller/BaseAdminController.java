package com.example.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.base.PageResult;
import com.example.dto.base.ResultBase;
import com.example.dto.baseAdminDto.EnrollNurseDto;
import com.example.dto.baseAdminDto.NurseListDto;
import com.example.dto.baseAdminDto.QueryConditionDto;
import com.example.dto.baseAdminDto.UpdateByIdsDto;
import com.example.dto.baseUserDto.FindUserPageDto;
import com.example.dto.baseUserDto.QueryUserConditionDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.service.BaseAdminService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import org.apache.ibatis.annotations.Param;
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
@Api(tags = "管理员端接口文档")
@RestController
@RequestMapping("/baseAdmin")
public class BaseAdminController {

    @Autowired
    private BaseAdminService baseAdminService;

    /**
     * 新增护士接口
     */
    @ApiOperation("管理员注册护士接口")
    @PostMapping("/register")
    public ResultBase<Void> enroll(@RequestBody @Validated EnrollNurseDto enrollNurseDto){
        BizAssertUtils.notNull(ThreadLocalTokenContextHolder.getUserDto(),"请登录");
        BizAssertUtils.isTrue(ThreadLocalTokenContextHolder.getUserDto()
                .getRole().equals("005888"),"您没有权限创建护士账户");
        return baseAdminService.enroll(enrollNurseDto);
    }

    @ApiOperation("修改护士状态")
    @PostMapping("/updateStatusByIds/{id}")
    public ResultBase<Void> updateStatusByIds(@PathVariable("id") Integer id){
        BizAssertUtils.isTrue(ThreadLocalTokenContextHolder
                .getUserDto().getRole().equals("005888"),"您没有权限操作");
        return baseAdminService.updateByIds(id);
    }

    @ApiModelProperty("查询详情")
    @PostMapping("/getDetail/{id}")
    public ResultBase<EnrollNurseDto> getDetail(@PathVariable("id") Integer id) {
        BizAssertUtils.isTrue(ThreadLocalTokenContextHolder
                .getUserDto().getRole().equals("005888"),"您没有权限操作");
        return baseAdminService.getDetail(id);
    }

//    @ApiOperation("批量删除护士")
//    @PostMapping("/deleteByIds")
//    public ResultBase<Void> deleteByIds(@RequestBody UpdateByIdsDto updateByIdsDto){
//        BizAssertUtils.isTrue(ThreadLocalTokenContextHolder
//                .getUserDto().getRole().equals("005888"),"您没有权限操作");
//        return baseAdminService.deleteByIds(updateByIdsDto);
//    }

    @ApiOperation("条件查询护士")
    @PostMapping("/queryNurseList")
    public PageResult<NurseListDto> queryNurseList(@RequestBody @Validated QueryConditionDto queryConditionDto){
        return baseAdminService.queryNurse(queryConditionDto);
    }

    @ApiOperation("条件查询用户")
    @PostMapping("/queryUserList")
    public PageResult<FindUserPageDto> queryUserList(@RequestBody QueryUserConditionDto dto){
        Page<FindUserPageDto> req = baseAdminService.queryUserPage(dto);
        return PageResult.from(req);
    }

    @ApiOperation("护士信息修改")
    @PostMapping("/updateNurseInfo")
    public ResultBase<Void> updateNurseInfo(@RequestBody @Validated EnrollNurseDto dto){
        baseAdminService.updateNurseInfo(dto);
        return ResultBase.success();
    }

    @ApiOperation("重置密码")
    @PostMapping("/resetPassword/{id}")
    public ResultBase<Void> resetPassword(@PathVariable("id") Integer userId) {
        baseAdminService.resetPassword(userId);
        return ResultBase.success();
    }
}

