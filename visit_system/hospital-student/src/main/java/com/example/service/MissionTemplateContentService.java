package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.missionDto.CreateOrUpdateMissionDto;
import com.example.dto.missionDto.MissionInfoDto;
import com.example.dto.missionDto.MissionQueryDto;
import com.example.pojo.MissionTemplateContent;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author cyl
 * @since 2023年02月07日
 */
public interface MissionTemplateContentService extends IService<MissionTemplateContent> {
    /**
     * 通过id获取宣教内容
     * @param missionId
     * @return
     */
    String getMissionById(Integer missionId);

    /**
     * 完成宣教内容
     * 通过宣教id和患者id更改宣教完成状态
     * @param id
     * @param missionId
     * @return
     */
    Boolean updateMissStatus(Integer id, Integer missionId);

    /**
     * 创建或者修改模板
     * @param createMissionDto
     * @return
     */
    Boolean createOrUpdateMission(CreateOrUpdateMissionDto createMissionDto);

    List<MissionInfoDto> getListMission(MissionQueryDto queryDto);
}
