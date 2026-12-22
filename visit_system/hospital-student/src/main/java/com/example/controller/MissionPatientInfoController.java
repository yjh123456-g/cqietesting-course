package com.example.controller;


import com.example.dto.base.ResultBase;
import com.example.dto.missionDto.MissionInfoDto;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.service.MissionPatientInfoService;
import com.example.service.MissionTemplateContentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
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
@RequestMapping("/missionPatientInfo")
@Api(tags = "宣教模块")
public class MissionPatientInfoController {

    @Autowired
    private MissionTemplateContentService templateContentService;
    @Autowired
    private MissionPatientInfoService patientInfoService;

    @ApiOperation("宣教内容查看")
    @GetMapping("/getMissionById/{missionId}")
    public ResultBase<String> getMissionById(@PathVariable("missionId") Integer missionId){
        return ResultBase.successData(templateContentService.getMissionById(missionId));
    }

    @ApiOperation("宣教内容完成，在文章最后点击完成即可学习完成宣教内容")
    @PutMapping("/updateMissionStatus")
    public ResultBase<Void> updateMissionStatus(@RequestParam Integer missionId){
        Boolean aBoolean = templateContentService.updateMissStatus(ThreadLocalTokenContextHolder.getUserDto().getId(), missionId);
        if(aBoolean){
            return ResultBase.success("已完成宣教内容");
        } else {
            return ResultBase.success("完成失败,请继续学习");
        }
    }

    @ApiOperation("宣教内容首页展示，不超过五条且只显示未完成的")
    @GetMapping("/getListMission")
    public ResultBase<List<MissionInfoDto>> getListMission(){
        List<MissionInfoDto> listMission = patientInfoService.getListMission();
        return ResultBase.successData(listMission);
    }

    @ApiOperation("查看全部宣教内容")
    @GetMapping("/getAllMission")
    public ResultBase<List<MissionInfoDto>> getAllMission(){
        List<MissionInfoDto> allMission = patientInfoService.getAllMission();
        return ResultBase.successData(allMission);
    }
}

