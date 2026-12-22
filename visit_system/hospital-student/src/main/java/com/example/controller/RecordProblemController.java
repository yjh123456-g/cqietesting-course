package com.example.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.RecordProblemDto.*;
import com.example.dto.base.PageResult;
import com.example.dto.base.ResultBase;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.service.RecordProblemService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * <p>
 * 随访记录问题表 前端控制器
 * </p>
 *
 * @author cyl
 * @since 2023年02月12日
 */
@RestController
@RequestMapping("/recordProblem")
@Api(tags = "随访问卷问题表")
public class RecordProblemController {

    @Autowired
    RecordProblemService recordProblemService;

    /**
     * 创建问题接口
     */
    @PostMapping("/addProblem")
    @ApiOperation("创建问题接口")
    public ResultBase<Void> addProblem(@RequestBody @Valid AddOrUpdateProblemDto addOrUpdateProblemDto) {
        BizAssertUtils.isNull(addOrUpdateProblemDto.getId(), "新增问题不允许传递id");
        //当前登录护士
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BizAssertUtils.notNull(userDto, "当前登录用户不存在");
        addOrUpdateProblemDto.setNurseId(userDto.getUserId());
        recordProblemService.addOrUpdateProblem(addOrUpdateProblemDto);
        return ResultBase.success("创建成功");
    }

    /**
     * 修改问题接口
     */
    @PostMapping("/updateProblem")
    @ApiOperation("修改问题接口")
    public ResultBase<Void> updateProblem(@RequestBody @Validated AddOrUpdateProblemDto addOrUpdateProblemDto) {
        BizAssertUtils.notNull(addOrUpdateProblemDto.getId(), "修改问题必须传递id");
        //当前登录护士
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BizAssertUtils.notNull(userDto, "当前登录用户不存在");
        addOrUpdateProblemDto.setNurseId(userDto.getUserId());
        recordProblemService.addOrUpdateProblem(addOrUpdateProblemDto);
        return ResultBase.success("修改成功");
    }

    /**
     * 删除问题接口
     */
    @PostMapping(value = {"/deleteProblem", "/deleteProblem/{id}"})
    @ApiOperation("删除问题接口")
    public ResultBase<Void> deleteProblem(@ApiParam("问题的id") @PathVariable(value = "id") Long id) {
        BizAssertUtils.notNull(id, "id不能为空");
        recordProblemService.removeProblemById(id);
        return ResultBase.success("删除成功");
    }

    /**
     * 分页+条件查看问题的基本信息
     */
    @PostMapping("/queryBaseProblemByPage")
    @ApiOperation("分页+条件查看问题的基本信息")
    public PageResult<ProblemBaseDto> queryBaseProblemByPage(@RequestBody @Validated QueryBaseProblemByPageDto dto) {
        Page<ProblemBaseDto> page = recordProblemService.queryBaseProblemByPage(dto);
        return PageResult.from(page);
    }

    @PostMapping("/all")
    @ApiOperation("查询所有问题的基本信息")
    public ResultBase<List<ProblemBaseDto>> queryAll(@RequestBody @Validated QueryBaseProblemDto dto) {
        return ResultBase.successData(recordProblemService.queryAll(dto));
    }

    /**
     * 根据问题id查询该问题详细信息
     */
    @PostMapping("/queryDetailProblem/{id}")
    @ApiOperation("分页+根据问题id查询该问题详细信息")
    public ResultBase<RecordProblemDto> queryDetailProblem(@PathVariable Long id) {
        RecordProblemDto recordProblemDtoList = recordProblemService.queryDetailProblemById(id);
        return ResultBase.successData(recordProblemDtoList);
    }

    /**
     * 批量修改问题位置接口
     */
//    @PutMapping("/batchUpdatePosition")
//    @ApiOperation("批量修改问题位置接口")
//    public ResultBase<Void> batchUpdatePosition(@Validated List<BatchUpdatePositionDto> positionDtoList) {
//        recordProblemService.batchUpdatePosition(positionDtoList);
//        return ResultBase.success("修改成功");
//    }
}

