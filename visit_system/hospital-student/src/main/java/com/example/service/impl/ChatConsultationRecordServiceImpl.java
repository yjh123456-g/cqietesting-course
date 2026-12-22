package com.example.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.dto.base.RequestPageBase;
import com.example.dto.base.ResultBase;
import com.example.dto.chatConsultationDto.*;
import com.example.dto.imageRescourceDto.ImageUploadResultDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.mapper.*;
import com.example.pojo.*;
import com.example.service.ChatConsultationRecordService;
import com.example.service.ImageResourceService;
import com.sun.org.apache.bcel.internal.generic.LADD;
import net.bytebuddy.agent.builder.AgentBuilder;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.javassist.runtime.Desc;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 问诊记录表 服务实现类
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Service
public class ChatConsultationRecordServiceImpl extends ServiceImpl<ChatConsultationRecordDao, ChatConsultationRecord> implements ChatConsultationRecordService {
    @Autowired
    private ChatConsultationRecordDao recordDao;
    @Autowired
    private BaseNurseInfoDao nurseInfoDao;
    @Autowired
    private BasePatientInfoDao patientInfoDao;
    @Autowired
    private BaseUserInfoDao userInfoDao;

    @Autowired
    private BaseNursePatientDao baseNursePatientDao;

    @Autowired
    private ImageResourceService imageResourceService;

    @Transactional
    @Override
    public Boolean insertChatInfo(ChatInfoDto chatInfoDto) {
        Integer chatId = chatInfoDto.getId();
        Boolean flag = false;
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        ChatConsultationRecord chatConsultationRecord = new ChatConsultationRecord();
        if(chatInfoDto.getId()==null){
            //患者留言
            chatConsultationRecord.setIsView(false);
            chatConsultationRecord.setContent(chatInfoDto.getContent());
            //在患者护士关系表查询：护士id
            LambdaQueryWrapper<BaseNursePatient> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(BaseNursePatient::getPatientId,userDto.getUserId());
            lambdaQueryWrapper.orderByDesc(BaseNursePatient::getId);
            BaseNursePatient baseNursePatient = baseNursePatientDao.selectOne(lambdaQueryWrapper);
            chatConsultationRecord.setNurseId(baseNursePatient.getNurseId());
            chatConsultationRecord.setStatus(false);
            chatConsultationRecord.setPatientId(userDto.getUserId());

            LambdaQueryWrapper<ChatConsultationRecord> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper
                    .orderByDesc(ChatConsultationRecord::getId)
                    .last("limit 1");
            ChatConsultationRecord chatConsultationRecord1 = recordDao.selectOne(queryWrapper);
            if (chatConsultationRecord1 == null) chatId = 1;
            else chatId = chatConsultationRecord1.getId()+1;
        } else {
            //护士回复
            chatConsultationRecord.setId(chatInfoDto.getId());
            chatConsultationRecord.setIsView(true);
            chatConsultationRecord.setStatus(true);
            chatConsultationRecord.setNurseContent(chatInfoDto.getContent());
            flag = true;
        }
        if(!CollectionUtils.isEmpty(chatInfoDto.getImageUrlList())) {
            List<ImageUploadResultDto> imgList = chatInfoDto.getImageUrlList().stream().map(item -> {
                ImageUploadResultDto imageUploadResultDto = new ImageUploadResultDto();
                BeanUtils.copyProperties(item, imageUploadResultDto);
                return imageUploadResultDto;
            }).collect(Collectors.toList());
            imageResourceService.addImages(imgList,chatId,flag?"009008":"009007");
        }
        return this.saveOrUpdate(chatConsultationRecord);
    }

    @Override
    public Page<ChatConsultationRecord> getHistoryChat(RequestPageBase dto) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BizAssertUtils.isTrue(userDto.getRole().equals("005000"),"不能查看问诊信息");
        Page<ChatConsultationRecord> page = new Page<>(dto.getCurrentPage(),dto.getPageSize());
        LambdaQueryWrapper<ChatConsultationRecord> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(ChatConsultationRecord::getPatientId,userDto.getUserId())
                .orderByDesc(ChatConsultationRecord::getId);
        Page<ChatConsultationRecord> chatConsultationRecordPage = recordDao.selectPage(page, lambdaQueryWrapper);
        return chatConsultationRecordPage;
    }

    @Override
    public ChatUserInfoDto getChatUserInfo(Integer patientId, Integer nurseId) {
        BasePatientInfo patientInfo = patientInfoDao.selectById(patientId);
        BaseNurseInfo baseNurseInfo = nurseInfoDao.selectOne(Wrappers.lambdaQuery(BaseNurseInfo.class).eq(BaseNurseInfo::getUserId, nurseId));
//        BaseNurseInfo baseNurseInfo = nurseInfoDao.selectById(nurseId);

        //护士信息
        BaseUserInfo baseUserInfo = userInfoDao.selectById(baseNurseInfo.getUserId());
        ChatUserInfoDto chatUserInfoDto = new ChatUserInfoDto();
        chatUserInfoDto.setNurseName(baseUserInfo.getUserName());
//        chatUserInfoDto.setNurseHeadUrl(baseUserInfo.getHeadUrl());
        chatUserInfoDto.setNurseId(baseNurseInfo.getId());


        chatUserInfoDto.setPatientId(patientId);
        baseUserInfo = userInfoDao.selectById(patientInfo.getUserId());
        chatUserInfoDto.setPatientName(baseUserInfo.getUserName());
//        chatUserInfoDto.setPatientHeadUrl(baseUserInfo.getHeadUrl());
        return chatUserInfoDto;
    }

    @Override
    public ResultBase<Void> setChatStatus(ChatStatusDto chatStatusDto) {
        LambdaQueryWrapper<ChatConsultationRecord> lambdaQueryWrapper = new LambdaQueryWrapper();
        if(chatStatusDto.getSenderTtpe()){
            //护士发送
            lambdaQueryWrapper.eq(ChatConsultationRecord::getNurseId, ThreadLocalTokenContextHolder
                    .getUserDto().getId());
            lambdaQueryWrapper.eq(ChatConsultationRecord::getPatientId,chatStatusDto.getId());
        } else {
            //患者发送
            lambdaQueryWrapper.eq(ChatConsultationRecord::getPatientId,ThreadLocalTokenContextHolder
                    .getUserDto().getUserId());
            lambdaQueryWrapper.eq(ChatConsultationRecord::getNurseId,chatStatusDto.getId());
        }
        /*
         */
        List<ChatConsultationRecord> chatConsultationRecords = recordDao.selectList(lambdaQueryWrapper);
        List<Integer> chatIds = new ArrayList<>();
        for(ChatConsultationRecord record : chatConsultationRecords) {
            LambdaQueryWrapper<ChatConsultationRecord> lambdaQueryWrapper1 = new LambdaQueryWrapper();
            lambdaQueryWrapper1.eq(ChatConsultationRecord::getId, record.getId());
            record.setIsView(true);
            this.update(record, lambdaQueryWrapper1);
        }
        return ResultBase.success();
    }

    @Override
    public QueryChatInfoByIdDto queryById(Integer id) {
        BizAssertUtils.notNull(id,"请选择查询聊天");
        ChatConsultationRecord chatConsultationRecord = recordDao.selectById(id);
        BizAssertUtils.notNull(chatConsultationRecord,"留言不存在");
        QueryChatInfoByIdDto req = new QueryChatInfoByIdDto();
        BeanUtil.copyProperties(chatConsultationRecord,req);
        BaseUserInfo patientUser = userInfoDao.selectById(chatConsultationRecord.getPatientId());
//        BaseNurseInfo baseNurseInfo = nurseInfoDao.selectOne(Wrappers.lambdaQuery(BaseNurseInfo.class).eq(BaseNurseInfo::getUserId, chatConsultationRecord.getNurseId()));
//        BaseNurseInfo baseNurseInfo = nurseInfoDao.selectById(chatConsultationRecord.getNurseId());
        BaseUserInfo nurseUserInfo = userInfoDao.selectById(chatConsultationRecord.getNurseId());
        req.setPatientName(patientUser.getUserName());
        req.setNurseName(nurseUserInfo.getUserName());
        List<ImageResource> patientImageList = imageResourceService.findImages(id, "009007");
        List<ImageResource> nurseImageList = imageResourceService.findImages(id, "009008");
        req.setImageNurseRescourceList(nurseImageList);
        req.setImagePatientRescourceList(patientImageList);
        return req;

    }

    @Override
    public HistoryChatPatientDto getNurseInfo(ThreadUserDto userDto) {
        HistoryChatPatientDto historyChatPatientDto = new HistoryChatPatientDto();
        LambdaQueryWrapper<BaseNursePatient> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(BaseNursePatient::getPatientId,userDto.getUserId());
        BaseNursePatient baseNursePatient = baseNursePatientDao.selectOne(lambdaQueryWrapper);
        BaseNurseInfo baseNurseInfo = nurseInfoDao.selectOne(Wrappers.lambdaQuery(BaseNurseInfo.class).eq(BaseNurseInfo::getUserId, baseNursePatient.getNurseId()));
//        BaseNurseInfo baseNurseInfo = nurseInfoDao.selectById(baseNursePatient.getNurseId());
        BaseUserInfo baseUserInfo = userInfoDao.selectById(baseNurseInfo.getUserId());
        ImageResource oneImage = imageResourceService.findOneImage(baseUserInfo.getId(), "009001");
        historyChatPatientDto.setImageResource(oneImage);
        historyChatPatientDto.setPhoneNumber(baseUserInfo.getPhoneNumber());
        historyChatPatientDto.setNurseName(baseUserInfo.getUserName());
        return historyChatPatientDto;
    }

    @Override
    public Page<NurseHistoryChatDto> getNurseHistoryChat(RequestPageBase dto) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        Page<NurseHistoryChatDto> page = new Page<>(dto.getCurrentPage(),dto.getPageSize());
        LambdaQueryWrapper<BaseNursePatient> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(BaseNursePatient::getNurseId,userDto.getUserId());
        List<BaseNursePatient> baseNursePatients = baseNursePatientDao.selectList(lambdaQueryWrapper);
        if(CollectionUtils.isEmpty(baseNursePatients)){
            return page;
        }
        List<Integer> patientIds = baseNursePatients.stream().map(BaseNursePatient::getPatientId).collect(Collectors.toList());
        Page<NurseHistoryChatDto> reqData = recordDao.findNursePage(page,patientIds,userDto.getUserId());
        return reqData;
    }

    @Override
    public Page<QueryChatInfoForNurseDto> queryChatByNurse(QueryChatConditionForNurseDto dto) {
        Page<QueryChatInfoForNurseDto> req = new Page<>(dto.getCurrentPage(),dto.getPageSize());
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        req = recordDao.findChatedByNurse(userDto.getUserId(),req);
        return req;
    }
    @Override
    public Page<QueryChatInfoForNurseDto> queryPatientChat(QueryChatConditionForNurseDto dto) {
        Page<QueryChatInfoForNurseDto> req = new Page<>(dto.getCurrentPage(),dto.getPageSize());
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        req = recordDao.findPatientChat(dto.getPatientId(), req);
        return req;
    }

}
