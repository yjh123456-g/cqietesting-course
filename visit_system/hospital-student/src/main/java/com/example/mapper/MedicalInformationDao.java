package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pojo.MedicalDepartment;
import com.example.pojo.MedicalInformation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * <p>
 * 医疗信息表 Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Mapper
public interface MedicalInformationDao extends BaseMapper<MedicalInformation> {

    @Select("select * from  medical_information where patient_id=#{patientId} order by id desc limit 1")
    MedicalInformation findByPatientId(@Param("patientId") Integer patientId);
}
