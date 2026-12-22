package com.example.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.dto.missionDto.MissionInfoDto;
import com.example.dto.missionDto.PutMissionDto;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.mapper.MissionPatientInfoDao;
import com.example.pojo.MissionPatientInfo;
import com.example.service.MissionPatientInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author cyl
 * @since 2023年02月07日
 */
@Service
public class MissionPatientInfoServiceImpl extends ServiceImpl<MissionPatientInfoDao, MissionPatientInfo> implements MissionPatientInfoService {

    @Autowired
    private MissionPatientInfoDao missionPatientInfoDao;

    @Override
    public List<MissionInfoDto> getListMission() {
        QueryWrapper<MissionPatientInfo> queryWrapper = new QueryWrapper();
        queryWrapper.eq("patient_id", ThreadLocalTokenContextHolder.getUserDto().getId());
        queryWrapper.eq("status",false);
        List<MissionPatientInfo> patientInfo = missionPatientInfoDao.selectList(queryWrapper);
        List<MissionInfoDto> patientInfos = new ArrayList<>();
        if(patientInfo!=null){

            patientInfos = patientInfo.stream().map((item)->{
                MissionInfoDto missionInfo = new MissionInfoDto();
                BeanUtil.copyProperties(item,missionInfo);
                return missionInfo;
            }).collect(Collectors.toList());
        }
        return patientInfos;
    }

    @Override
    public List<MissionInfoDto> getAllMission() {
        List<MissionInfoDto> listMission = getListMission();
        QueryWrapper<MissionPatientInfo> queryWrapper = new QueryWrapper();
        queryWrapper.eq("patient_id", ThreadLocalTokenContextHolder.getUserDto().getId());
        queryWrapper.eq("status",true);
        List<MissionPatientInfo> list = missionPatientInfoDao.selectList(queryWrapper);
        if(list!=null){
            list.stream().map((item)->{
                MissionInfoDto missionInfoDto = new MissionInfoDto();
                BeanUtil.copyProperties(item,missionInfoDto);
                listMission.add(missionInfoDto);
                return missionInfoDto;
            }).collect(Collectors.toList());
        }
        return listMission;
    }

    @Override
    public Boolean putMission(PutMissionDto putMissionDto) {
        List<MissionPatientInfo> infoList = new ArrayList<>();
        Integer nurseId = ThreadLocalTokenContextHolder.getUserDto().getId();
        for(MissionInfoDto infoDto :putMissionDto.getMissions()){
            for(Integer j: putMissionDto.getPatientIds()){
                MissionPatientInfo missionPatientInfo = new MissionPatientInfo();
                missionPatientInfo.setMissionId(infoDto.getId());
                missionPatientInfo.setPatientId(j);
                missionPatientInfo.setMissionTitle(infoDto.getMissionTitle());
                missionPatientInfo.setCreateUserId(nurseId);
                missionPatientInfo.setNurseId(nurseId);
                missionPatientInfo.setUpdateUserId(nurseId);
                infoList.add(missionPatientInfo);
            }
        }
        return  this.saveBatch(infoList, putMissionDto.getPatientIds().length * putMissionDto.getMissions().length);
    }
}
