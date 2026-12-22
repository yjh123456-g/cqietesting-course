package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.base.RequestPageBase;
import com.example.dto.chatConsultationDto.NurseHistoryChatDto;
import com.example.dto.chatConsultationDto.QueryChatInfoForNurseDto;
import com.example.pojo.ChatConsultationRecord;
import io.swagger.models.auth.In;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 问诊记录表 Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Mapper
public interface ChatConsultationRecordDao extends BaseMapper<ChatConsultationRecord> {

    @Select("select * from chat_consultation_record " +
            "where patient_id=#{patientId} " +
            "order By id desc limit #{begin},#{end}")
    List<ChatConsultationRecord> getListChat(@Param("patientId") Integer patientId,
                                             @Param("begin")Integer begin,
                                             @Param("end")Integer end);

    Page<NurseHistoryChatDto> findNursePage(@Param("page") Page<NurseHistoryChatDto> page,
                                            @Param("ids")List<Integer> ids,
                                            @Param("nurseId")Integer nurseId);

    Page<QueryChatInfoForNurseDto> findChatedByNurse(@Param("id") Integer id,@Param("page") Page<QueryChatInfoForNurseDto> req);

    Page<QueryChatInfoForNurseDto> findPatientChat(@Param("patientId") Integer patientId,@Param("page") Page<QueryChatInfoForNurseDto> req);

}
