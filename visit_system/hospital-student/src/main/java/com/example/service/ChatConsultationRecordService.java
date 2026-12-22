package com.example.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.base.RequestPageBase;
import com.example.dto.base.ResultBase;
import com.example.dto.chatConsultationDto.*;
import com.example.jwt.ThreadUserDto;
import com.example.pojo.ChatConsultationRecord;

import java.util.List;

/**
 * <p>
 * 问诊记录表 服务类
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
public interface ChatConsultationRecordService extends IService<ChatConsultationRecord> {
    /**
     * 添加聊天信息
     * @param chatInfoDto
     * @return
     */
    Boolean insertChatInfo(ChatInfoDto chatInfoDto);

    /**
     * 获取历史聊天记录
     * @param
     * @return
     */
    Page<ChatConsultationRecord> getHistoryChat(RequestPageBase dto);

    /**
     * 获取头像和用户信息
     * @param patientId
     * @param nurseId
     * @return
     */
    ChatUserInfoDto getChatUserInfo(Integer patientId, Integer nurseId);

    ResultBase<Void> setChatStatus(ChatStatusDto chatStatusDto);

    /**
     * 查询单条留言记录
     * @param id
     * @return
     */
    QueryChatInfoByIdDto queryById(Integer id);

    HistoryChatPatientDto getNurseInfo(ThreadUserDto userDto);

    Page<NurseHistoryChatDto> getNurseHistoryChat(RequestPageBase dto);

    Page<QueryChatInfoForNurseDto> queryChatByNurse(QueryChatConditionForNurseDto dto);

    Page<QueryChatInfoForNurseDto> queryPatientChat(QueryChatConditionForNurseDto dto);
}
