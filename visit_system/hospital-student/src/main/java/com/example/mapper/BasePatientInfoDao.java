package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.baseNurseDto.QueryConditionDto;
import com.example.dto.baseNurseDto.QueryPatientListDto;
import com.example.dto.basePatientDto.PatientListDto;
import com.example.dto.basePatientDto.PatientPageDto;
import com.example.dto.basePatientDto.QueryByPageDto;
import com.example.dto.recordFollowUpDto.FollowUpPatientDto;
import com.example.pojo.BasePatientInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 患者表 Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Mapper
public interface BasePatientInfoDao extends BaseMapper<BasePatientInfo> {

    /*
     通过电话查询患者
     */
    @Select("select * from base_patient_info where phone_number= #{phoneNumber}")
    BasePatientInfo selectByPhone(String phoneNumber);

    /*
    查询最大id
     */
    @Select("select id from base_patient_info order by id desc limit 1")
    Integer queryMaxId();

    /*
    查询医院预约连接
     */
    @Select("select link from base_patient_info patient,base_authorized_hospital hospital where patient.id=#{id} " +
            "and hospital.id = patient.hospital_id")
    String getLink(Integer id);

    /**
     * 查询出全部的患者id
     */
    @Select("select id from base_patient_info ")
    List<Integer> queryAllPatient();

    /**
     * 根据护士id查询出相关患者id
     */
    @Select("select id from base_patient_info where nurse_id=${nurseId}")
    List<Integer> queryPatientByNurseId(Integer nurseId);

    /**
     * 通过护士id查询所有的患者
     */
    default Page<QueryPatientListDto> queryListByIds(List<Integer> baseNurseInfos, QueryConditionDto queryConditionDto, Integer hospitalId) {
        Page<QueryPatientListDto> page = new Page<>(queryConditionDto.getCurrent(), queryConditionDto.getPageSize());
        //获取护士长管理的病人
        Page<QueryPatientListDto> basePatientInfos = queryByNurseBoosId(queryConditionDto, baseNurseInfos, hospitalId, page);
        return basePatientInfos;
    }

    /**
     * 通过护士id查询所有的患者
     *
     * @param id
     * @param hospitalId
     * @return
     */
    Page<QueryPatientListDto> queryByNurseBoosId(@Param("dto") QueryConditionDto queryConditionDto,
                                                 @Param("ids") List<Integer> id,
                                                 @Param("hospitalId") Integer hospitalId,
                                                 @Param("page") Page<QueryPatientListDto> page);


    FollowUpPatientDto queryFollowUpPatient(@Param("patientId") Integer patientId);

    @Select("select * from  base_patient_info where user_id=#{patientId}")
    BasePatientInfo queryPatientByUserId(@Param("patientId") Integer patientId);

    Page<FollowUpPatientDto> queryPatientByPage(Page<FollowUpPatientDto> pageInfo, @Param("dto") QueryByPageDto dto);

    BasePatientInfo findByUserId(Integer userId);
    List<PatientListDto> queryByPage(@Param("entity") PatientPageDto dto, Page<PatientListDto> page, String tpye);

    List<PatientListDto> queryByAll(@Param("entity") PatientPageDto dto);
}
