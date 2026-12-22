package com.example.mapper;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.recordFollowUpDto.*;
import com.example.pojo.RecordFollowUp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * <p>
 * 随访记录 Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Mapper
public interface RecordFollowUpDao extends BaseMapper<RecordFollowUp> {

    Page<BasicRecordDto> queryBasicRecordByPage(@Param("dto") QueryContentByPageDto dto, Page<BasicRecordDto> page, @Param("nurseId") Integer nurseId);

    /**
     * 修改随访记录状态
     *
//     * @param status
     */
//    default void updateStatusByRecordId(String status, Integer recordId) {
//        LambdaUpdateWrapper<RecordFollowUp> updateWrapper = new LambdaUpdateWrapper<>();
//        updateWrapper.set(RecordFollowUp::getStatus, status)
//                .eq(RecordFollowUp::getId, recordId);
//        this.update(null, updateWrapper);
//    }

    Page<PatientRecordDto> findPatientByRecordStatus(@Param("dto") QueryPatientDto dto, Page<PatientRecordDto> page);

    Page<QueryFollowUpResultDto> queryFollowUpByPatientId(@Param("dto") QueryFollowUpByPatientIdDto dto, Page<PatientRecordDto> pageInfo);

    RecordFollowUpDto queryRecord(@Param("recordId") Integer recordId);

    List<RecordFollowUp> findRecordByNowDateAndStatus(@Param("status") String status, @Param("nowDate") LocalDateTime dateTime);

    //最新新增的记录id
    @Select("select id from record_follow_up order by id desc limit 1")
    Integer findNowestRecord();
    @Select("SELECT bui.id, bui.user_name as sexname, bui.phone_number AS phone, ir.file_url AS headUrl, mi.operation_type AS operationtype FROM " +
            "base_user_info bui " +
            "LEFT JOIN medical_information mi ON mi.patient_id = bui.id " +
            "LEFT JOIN image_resource ir ON bui.id = ir.source_id " +
            "AND ir.image_type = '009001' " +
            "WHERE " +
            "bui.id IN (${ids})")
    List<Map<String, Objects>> selectPatientInfos(@Param("ids")String ids);
}
