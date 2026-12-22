package com.example.controller;


import com.example.dto.base.ListResult;
import com.example.dto.base.ResultBase;
import com.example.dto.basePatientDto.PatientDetailDto;
import com.example.dto.fiveSheetDto.AddFiveSheetDto;
import com.example.dto.fiveSheetDto.FiveSheetGroupDto;
import com.example.enmu.WeekEnum;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.service.FiveSheetsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

/**
 * <p>
 * 护士选中的自动生成的5条记录 前端控制器
 * </p>
 *
 * @author 作者
 * @since 2023年03月26日
 */
@RestController
@RequestMapping("/fiveSheets")
@Api(tags = "护士选中的自动生成的5条记录接口")
public class FiveSheetsController {
    @Autowired
    private FiveSheetsService fiveSheetsService;

    /**
     * 设置自动发放的问卷
     */
    @PostMapping("/addFiveSheet")
    @ApiOperation("设置自动发放的问卷")
    public ResultBase<Void> addFiveSheet(@Validated @RequestBody AddFiveSheetDto dto) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        //校验发布的周次
//        Stream<WeekEnum> enumStream = Arrays.stream(WeekEnum.values()).filter(x -> Objects.equals(x.getCode(), dto.getWeek()));
//        BizAssertUtils.notNull(enumStream, "该周次不允许发布");
        BizAssertUtils.isTrue("005222".equals(userDto.getRole()) || "005888".equals(userDto.getRole()), "当前登录用户无设置权限");
        if (dto.getNurseId() == null) dto.setNurseId(userDto.getUserId());
        fiveSheetsService.addFiveSheet(dto);
        return ResultBase.success();
    }

    /**
     * 根据当前登录用户查询5张自动问卷
     */
    @PostMapping("/findFiveSheet")
    @ApiOperation("根据当前登录用户查询5张自动问卷")
    public ListResult<FiveSheetGroupDto> findFiveSheet() {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        List<FiveSheetGroupDto> dtoList = fiveSheetsService.findFiveSheet(userDto.getUserId());
        return ListResult.from(dtoList);
    }

    /**
     * 根据当前登录用户查询5张自动问卷
     */
    @PostMapping("/findFiveSheet2/")
    @ApiOperation("根据当前登录用户查询5张自动问卷")
    public ListResult<FiveSheetGroupDto> findFiveSheet2() {
        List<FiveSheetGroupDto> dtoList = fiveSheetsService.findFiveSheet(null);
        return ListResult.from(dtoList);
    }

    @ApiOperation("根据ID删除信息")
    @PostMapping("/delete/{id}")
    public ResultBase<Void> delete(@PathVariable("id") Long id) {
        if(fiveSheetsService.removeById(id))
            return ResultBase.success("删除成功！");
        else
            return ResultBase.fail("删除失败！");
    }

}

