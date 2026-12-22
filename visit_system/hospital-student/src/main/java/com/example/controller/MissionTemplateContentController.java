package com.example.controller;

import com.example.dto.base.ListResult;
import com.example.dto.base.ResultBase;
import com.example.dto.missionDto.CreateOrUpdateMissionDto;
import com.example.dto.missionDto.MissionInfoDto;
import com.example.dto.missionDto.MissionQueryDto;
import com.example.dto.missionDto.PutMissionDto;
import com.example.exception.BizAssertUtils;
import com.example.service.MissionPatientInfoService;
import com.example.service.MissionTemplateContentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author cyl
 * @since 2023年02月07日
 */
@RestController
@RequestMapping("/missionTemplateContent")
@Api(tags = "宣教知识模板模块接口文档")
public class MissionTemplateContentController {

    @Autowired
    private MissionPatientInfoService patientInfoService;
    @Autowired
    private MissionTemplateContentService templateContentService;

    @ApiOperation("批量发布宣教内容给病人接口")
    @GetMapping("/putMission")
    public ResultBase<Void> putMission(@RequestBody @Validated PutMissionDto putMissionDto){
        Boolean aBoolean = patientInfoService.putMission(putMissionDto);
        if(aBoolean){
            return ResultBase.success("发布成功");
        } else {
            return ResultBase.success("发布失败");
        }
    }

    @ApiOperation("创建宣教内容接口")
    @PostMapping("/createMission")
    public ResultBase<Void> createMission(@RequestBody @Validated CreateOrUpdateMissionDto createMission){
        BizAssertUtils.isNull(createMission.getId(),"不应该存在id");
        Boolean flag= templateContentService.createOrUpdateMission(createMission);
        if(flag){
            return ResultBase.success("创建成功");
        } else{
            return ResultBase.success("创建失败");
        }
    }
    @ApiOperation("修改宣教内容接口")
    @PutMapping("/updateMission")
    public ResultBase<Void> updateMission(@RequestBody @Validated CreateOrUpdateMissionDto createMission){
        BizAssertUtils.notNull(createMission.getId(),"应该有id");
        Boolean flag= templateContentService.createOrUpdateMission(createMission);
        if(flag){
            return ResultBase.success("修改成功");
        } else{
            return ResultBase.success("修改失败");
        }
    }
    @ApiOperation("展示宣教信息")
    @PostMapping("/getListMission")
    public ResultBase<List<MissionInfoDto>> getListMission(@RequestBody MissionQueryDto missionQueryDto){
        List<MissionInfoDto> listMission = templateContentService.getListMission(missionQueryDto);
        return ListResult.from(listMission);
    }

}










