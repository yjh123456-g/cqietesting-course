package com.example.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.dto.missionDto.CreateOrUpdateMissionDto;
import com.example.dto.missionDto.MissionInfoDto;
import com.example.dto.missionDto.MissionQueryDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.mapper.MissionPatientInfoDao;
import com.example.mapper.MissionTemplateContentDao;
import com.example.pojo.MissionPatientInfo;
import com.example.pojo.MissionTemplateContent;
import com.example.service.MissionTemplateContentService;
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
public class MissionTemplateContentServiceImpl extends ServiceImpl<MissionTemplateContentDao, MissionTemplateContent> implements MissionTemplateContentService {

    @Autowired
    private MissionTemplateContentDao contentDao;
    @Autowired
    private MissionPatientInfoDao patientInfoDao;
    @Override
    public String getMissionById(Integer missionId) {
        MissionTemplateContent missionTemplateContent = contentDao.selectById(missionId);
        return missionTemplateContent.getContent();
    }

    @Override
    public Boolean updateMissStatus(Integer patientId, Integer missionId) {
        LambdaQueryWrapper<MissionPatientInfo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MissionPatientInfo::getMissionId,missionId)
                .eq(MissionPatientInfo::getPatientId,patientId);
        MissionPatientInfo missionPatientInfo = new MissionPatientInfo();
        missionPatientInfo.setStatus(true);
        int update = patientInfoDao.update(missionPatientInfo, queryWrapper);
        return update>0?true:false;
    }

    @Override
    public Boolean createOrUpdateMission(CreateOrUpdateMissionDto createMissionDto) {
        MissionTemplateContent missionTemplateContent = new MissionTemplateContent();
        //创建修改
        String type = "";
        if(createMissionDto.getId()==null) {
            if (ThreadLocalTokenContextHolder.getUserDto().getRole().equals("005888")) {
                type = "006001";
            } else if (ThreadLocalTokenContextHolder.getUserDto().getRole().equals("005222")) {
                type = "006002";
            } else {
                BizAssertUtils.isTrue(false, "没有权限创建模板");
            }
        } else {
            MissionTemplateContent missionTemplateContent1 = contentDao.selectById(createMissionDto.getId());
            BizAssertUtils.notNull(missionTemplateContent1,"宣教文章不存在");
            if (ThreadLocalTokenContextHolder.getUserDto().getRole().equals("005888")) {
                type = "006001";
            } else if (ThreadLocalTokenContextHolder.getUserDto().getRole().equals("005222")) {
                type = "006002";
            } else {
                BizAssertUtils.isTrue(false, "没有权限修改模板");
            }
        }
        BeanUtil.copyProperties(createMissionDto, missionTemplateContent);
        missionTemplateContent.setCreateUserId(ThreadLocalTokenContextHolder.getUserDto().getId());
        missionTemplateContent.setUpdateUserId(ThreadLocalTokenContextHolder.getUserDto().getId());
        missionTemplateContent.setType(type);
        return this.saveOrUpdate(missionTemplateContent);
    }

    @Override
    public List<MissionInfoDto> getListMission(MissionQueryDto queryDto) {
        Page<MissionTemplateContent> page = new Page<>(queryDto.getCurrentPage(),queryDto.getPageSize());
        QueryWrapper<MissionTemplateContent> queryWrapper = new QueryWrapper();
        queryWrapper.eq(queryDto.getStatus()!=null&!queryDto.getStatus().equals(""),
                "status",queryDto.getStatus());
        queryWrapper.eq(queryDto.getType()!=null&!queryDto.getType().equals(""),
                "type",queryDto.getStatus());
        IPage<MissionTemplateContent> iPage = contentDao.selectPage(page, queryWrapper);
        List<MissionInfoDto> missionInfoDtos = new ArrayList<>();
        if(iPage.getRecords()!=null){
            missionInfoDtos = iPage.getRecords().stream().map((item) -> {
                MissionInfoDto missionInfoDto = new MissionInfoDto();
                BeanUtil.copyProperties(item, missionInfoDto);
                return missionInfoDto;
            }).collect(Collectors.toList());
        }
        return missionInfoDtos;
    }


}
