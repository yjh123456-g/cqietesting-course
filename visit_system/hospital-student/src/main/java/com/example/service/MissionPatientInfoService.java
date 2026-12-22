package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.missionDto.MissionInfoDto;
import com.example.dto.missionDto.PutMissionDto;
import com.example.pojo.MissionPatientInfo;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author cyl
 * @since 2023年02月07日
 */
public interface MissionPatientInfoService extends IService<MissionPatientInfo> {

    /**
     * 获取首页宣教信息
     * @return
     */
    List<MissionInfoDto> getListMission();

    /**
     * 获取全部宣教信息
     */
    List<MissionInfoDto> getAllMission();

    /**
     * 发送宣教内容给病人存储进去数据库
     * @param putMissionDto
     * @return
     */
    Boolean putMission(PutMissionDto putMissionDto);
}
