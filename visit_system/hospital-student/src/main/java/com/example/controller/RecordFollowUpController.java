package com.example.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.base.PageResult;
import com.example.dto.base.ResultBase;
import com.example.dto.recordFollowUpDto.*;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.service.RecordFollowUpService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

/**
 * <p>
 * 随访记录 前端控制器
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@RestController
@RequestMapping("/recordFollowUp")
@Api(tags = "随访记录模块接口文档")
public class RecordFollowUpController {

    @Autowired
    RecordFollowUpService recordFollowUpService;

    /**
     * 发布随访记录（与患者，模板建立联系）(根据患者数组批量创建)
     */
    @PostMapping("/releaseRecord")
    @ApiOperation("发布随访记录（与患者，模板建立联系）(根据患者数组批量创建)")
    public ResultBase<Void> releaseRecord(@Validated @RequestBody ReleaseRecordDto releaseRecordDto) {

        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BizAssertUtils.isFalse(userDto.getRole().equals("005000") || userDto.getRole().equals("005111"), "当前登录用户无发布权限");
        if (releaseRecordDto.getReleaseTime() != null) {
            if (releaseRecordDto.getDeadline() != null) {
                BizAssertUtils.isTrue(releaseRecordDto.getDeadline().isAfter(releaseRecordDto.getReleaseTime()), "活动开始时间不能大于结束时间");
                BizAssertUtils.isTrue(releaseRecordDto.getDeadline().isAfter(LocalDateTime.now()), "活动结束时间不能小于当前时间");
            }
        }
        recordFollowUpService.releaseRecord(releaseRecordDto, userDto);
        return ResultBase.success("发布成功");
    }

    /**
     * 根据随访记录id查询问卷患者填写情况
     */
    @GetMapping(value = {"/queryRecordById", "/queryRecordById/{recordId}"})
    @ApiOperation("根据随访记录id查询问卷详细信息")
    public ResultBase<RecordCompleteVo> queryRecordById(@PathVariable(value = "recordId", required = false) Integer recordId) {
        BizAssertUtils.notNull(recordId, "随访记录id不能为空");
        RecordCompleteVo templateDto = recordFollowUpService.queryRecordById(recordId);
        return ResultBase.successData(templateDto);
    }

    /**
     * 根据当前登录用户+随访状态查询患者信息[护士端接口]
     */
    @PostMapping("/queryPatientByRecordStatus")
    @ApiOperation("根据当前登录用户+随访状态查询患者信息")
    public PageResult<PatientRecordDto> queryPatientByRecordStatus(@RequestBody @Validated QueryPatientDto dto) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BizAssertUtils.isTrue("005222".equals(userDto.getRole()), "当前用户无该接口权限");
        dto.setNurseId(userDto.getUserId());
        Page<PatientRecordDto> dtoPage = recordFollowUpService.queryPatientByRecordStatus(dto);
        return PageResult.from(dtoPage);
    }

    /**
     * 根据患者id分页查询随访记录基本信息[护士端接口]
     */
    @PostMapping("/queryFollowUpByPatientId")
    @ApiOperation("根据患者id分页查询随访记录基本信息")
    public PageResult<QueryFollowUpResultDto> queryFollowUpByPatientId(@RequestBody @Validated QueryFollowUpByPatientIdDto dto) {
        Page<QueryFollowUpResultDto> dtoPage = recordFollowUpService.queryFollowUpByPatientId(dto);
        return PageResult.from(dtoPage);
    }

    /**
     * 根据患者id查询患者信息
     */
    @PostMapping(value = {"/queryFollowUpPatient/{patientId}", "/queryFollowUpPatient"})
    @ApiOperation("查询患者基本信息")
    public ResultBase<FollowUpPatientDto> queryFollowUpPatient(@PathVariable("patientId") Integer patientId) {
        BizAssertUtils.notNull(patientId, "患者id不能为空");
        FollowUpPatientDto patientDto = recordFollowUpService.queryFollowUpPatient(patientId);
        return ResultBase.successData(patientDto);
    }

    /**
     * 删除随访记录
     */
    @PostMapping(value = {"/deleteRecord/{recordId}", "/deleteRecord"})
    @ApiOperation("删除随访记录")
    public ResultBase<Void> deleteRecord(@PathVariable("recordId") Integer recordId) {
        BizAssertUtils.notNull(recordId, "记录id不能为空");
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        //该接口只有管理员和记录相关的护士才有权限
        BizAssertUtils.isTrue("005222".equals(userDto.getRole()) || "005888".equals(userDto.getRole()), "当前登录用户无接口权限");
        recordFollowUpService.deleteRecord(recordId, userDto);
        return ResultBase.success();
    }

    /**
     * 按条件分页查询随访记录信息
     */
    @PostMapping(value = {"/queryBasicRecordByPage"})
    @ApiOperation("按条件分页查询随访记录信息")
    public PageResult<BasicRecordDto> queryBasicRecordByPage(@RequestBody @Validated QueryContentByPageDto dto) {
        Integer nurseId = null;
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        if ("005222".equals(userDto.getRole())) {
            nurseId = userDto.getUserId();
        } else if (!"005888".equals(userDto.getRole())) {
            BizAssertUtils.isTrue(false, "当前登录用户无接口权限");
        }

        //护士只能查询自己其下的，管理员看全部
        Page<BasicRecordDto> dtoPage = recordFollowUpService.queryBasicRecordByPage(dto,nurseId);
        return PageResult.from(dtoPage);
    }

    /**
     * 根据随访记录id查询随访记录详细信息
     */
    @PostMapping(value = {"/queryRecord/{recordId}", "/queryRecord"})
    @ApiOperation("根据随访记录id查询随访记录详细信息")
    public ResultBase<RecordFollowUpDto> queryRecord(@PathVariable(value = "recordId", required = false) Integer recordId) {
        BizAssertUtils.notNull(recordId, "随访记录id不能为空");
        RecordFollowUpDto dto = recordFollowUpService.queryRecord(recordId);
        return ResultBase.successData(dto);
    }
}

