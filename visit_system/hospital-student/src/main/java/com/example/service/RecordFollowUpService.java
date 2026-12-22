package com.example.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.basePatientDto.ConfirmEducationDto;
import com.example.dto.recordFollowUpDto.*;
import com.example.jwt.ThreadUserDto;
import com.example.pojo.RecordFollowUp;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * <p>
 * 随访记录 服务类
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
public interface RecordFollowUpService extends IService<RecordFollowUp> {
    /**
     * 发布随访记录（与患者，模板建立联系）(根据患者数组批量创建)
     */
    void releaseRecord(ReleaseRecordDto releaseRecordDto, ThreadUserDto userDto);

    /**
     * 根据随访记录id查询问卷详细信息
     */
    RecordCompleteVo queryRecordById(Integer recordId);

    /**
     * 根据当前登录用户+条件分页查询随访记录基础信息
     */
    Page<BasicRecordDto> queryBasicRecordByPage(QueryContentByPageDto queryContentByPageDto, Integer nurseId);

    boolean isCompelectRecored(Integer nurseUserId, Integer patientId);

    /**
     * 根据宣教完成创建5条随访记录
     */
    boolean createRecordByUserCreateTime(ConfirmEducationDto confirmEducationDto, Integer nurseId);

    /**
     * 生成注册后需要填写的随访记录
     * @param patientId
     * @param nurseId
     * @return
     */
    Map<String, Integer> createRecordByDefaultSheet(Integer patientId, Integer nurseId);

    Page<PatientRecordDto> queryPatientByRecordStatus(QueryPatientDto dto);

    Page<QueryFollowUpResultDto> queryFollowUpByPatientId(QueryFollowUpByPatientIdDto dto);

    FollowUpPatientDto queryFollowUpPatient(Integer patientId);

    void deleteRecord(Integer recordId, ThreadUserDto userDto);

    RecordFollowUpDto queryRecord(Integer recordId);
}
