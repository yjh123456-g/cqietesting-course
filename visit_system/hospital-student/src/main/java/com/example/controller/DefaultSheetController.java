package com.example.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.base.PageResult;
import com.example.dto.base.ResultBase;
import com.example.dto.defaultSheetDto.DefaultSheetCreateDto;
import com.example.dto.defaultSheetDto.DefaultSheetFindByPageDto;
import com.example.dto.defaultSheetDto.DefaultSheetPageResultDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.service.DefaultSheetService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author 作者
 * @since 2023年04月20日
 */
@RestController
@RequestMapping("/defaultSheet")
@Api(tags = "患者注册后需要填写的表")
public class DefaultSheetController {

//    @Autowired
//    DefaultSheetService defaultSheetService;
//
//    @ApiOperation("新增注册填写表的关联关系")
//    @PostMapping("/createAssociations")
//    public ResultBase<Void> createAssociations(@Validated @RequestBody DefaultSheetCreateDto dto) {
//        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
//        BizAssertUtils.isTrue("005888".equals(userDto.getRole()), "该接口只有管理员有权限");
//        dto.setUserId(userDto.getUserId());
//        defaultSheetService.createAssociations(dto);
//        return ResultBase.success();
//    }
//
//    @ApiOperation("删除关联关联")
//    @PostMapping(value = {"/createAssociations/{id}", "/createAssociations"})
//    public ResultBase<Void> deleteAssociations(@PathVariable("id") Integer id) {
//        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
//        BizAssertUtils.isTrue("005888".equals(userDto.getRole()), "该接口只有管理员有权限");
//        defaultSheetService.deleteAssociations(id);
//        return ResultBase.success();
//    }
//
//    @ApiOperation("查询关联关系")
//    @PostMapping(value = {"/findAssociationsByPage"})
//    public PageResult<DefaultSheetPageResultDto> findAssociationsByPage(@Validated @RequestBody DefaultSheetFindByPageDto dto) {
//        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
//        BizAssertUtils.isTrue("005888".equals(userDto.getRole()), "该接口只有管理员有权限");
//        Page<DefaultSheetPageResultDto> associationsByPage = defaultSheetService.findAssociationsByPage(dto);
//        return PageResult.from(associationsByPage);
//    }
//
//    @ApiOperation("起/停用关联关系")
//    @PostMapping(value = {"/updateAssociationsStatus/{id}", "/updateAssociationsStatus"})
//    public ResultBase<Void> updateAssociationsStatus(@PathVariable("id") Integer id) {
//        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
//        BizAssertUtils.isTrue("005888".equals(userDto.getRole()), "该接口只有管理员有权限");
//        defaultSheetService.updateAssociationsStatus(id);
//        return ResultBase.success();
//    }
}

