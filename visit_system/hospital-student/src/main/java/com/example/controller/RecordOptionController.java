package com.example.controller;


import com.example.dto.base.ResultBase;
import com.example.dto.recordOptionDto.BatchAddOrUpdateOptionsDto;
import com.example.dto.recordOptionDto.OptionAddOrUpdateDto;
import com.example.dto.recordOptionDto.RemoveOptionsDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.service.RecordOptionService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * <p>
 * 记录选择题选项表 前端控制器
 * </p>
 *
 * @author cyl
 * @since 2023年02月12日
 */
@RestController
@RequestMapping("/recordOption")
@Api(tags = "随访问卷问题选项表")
public class RecordOptionController {

    @Autowired
    RecordOptionService recordOptionService;

//    /**
//     * 批量新增选项
//     */
//    @ApiOperation("批量新增选项")
//    @PostMapping("/batchAddOptions")
//    public ResultBase<Void> batchAddOptions(@RequestBody @Valid OptionAddOrUpdateDto dto) {
//        for (BatchAddOrUpdateOptionsDto optionsDto : dto.getList()) {
//            BizAssertUtils.isNull(optionsDto.getId(),"新增选项不需要传递id");
//        }
//        //当前登录护士
//        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
//        BizAssertUtils.notNull(userDto, "当前登录用户不存在");
//        dto.setNurseId(userDto.getUserId());
//        recordOptionService.batchAddOrUpdateOptionsDto(dto);
//        return ResultBase.success("新增成功");
//    }

//    /**
//     * 批量修改选项
//     */
//    @ApiOperation("批量修改选项")
//    @PutMapping("/batchUpdateOptions")
//    public ResultBase<Void> batchUpdateOptions(@RequestBody @Valid OptionAddOrUpdateDto dto) {
//        for (BatchAddOrUpdateOptionsDto optionsDto : dto.getList()) {
//            BizAssertUtils.notNull(optionsDto.getId(),"修改选项需要传递id");
//        }
//        //当前登录护士
//        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
//        BizAssertUtils.notNull(userDto, "当前登录用户不存在");
//        dto.setNurseId(userDto.getUserId());
//        recordOptionService.batchAddOrUpdateOptionsDto(dto);
//        return ResultBase.success("修改成功");
//    }

//    /**
//     * 批量删除选项
//     */
//    @ApiOperation("批量删除选项")
//    @DeleteMapping("/batchRemoveOptions")
//    public ResultBase<Void> batchRemoveOptions(@RequestBody @Validated RemoveOptionsDto dto) {
//        //当前登录护士
//        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
//        BizAssertUtils.notNull(userDto, "当前登录用户不存在");
//        dto.setNurseId(userDto.getUserId());
//        recordOptionService.batchRemoveOptionsDto(dto);
//        return ResultBase.success("删除成功");
//    }
}

