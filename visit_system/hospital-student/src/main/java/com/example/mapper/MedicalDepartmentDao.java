package com.example.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.dedicalDepartmentDto.DepartmentPageDto;
import com.example.dto.dedicalDepartmentDto.DepartmentResultDto;
import com.example.dto.hospitalDto.HospitalDropdownDto;
import com.example.pojo.BaseUserInfo;
import com.example.pojo.MedicalAuthorizedHospital;
import com.example.pojo.MedicalDepartment;
import org.apache.commons.lang.StringUtils;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 医院科室表 Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年03月15日
 */
@Mapper
public interface MedicalDepartmentDao extends BaseMapper<MedicalDepartment> {
    default Page<MedicalDepartment> findDepartmentByPage(DepartmentPageDto dto) {
        Page<MedicalDepartment> pageInfo = new Page<>(dto.getCurrentPage(), dto.getPageSize());
        LambdaQueryWrapper<MedicalDepartment> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(dto.getHospitalId() != null, MedicalDepartment::getHospitalId, dto.getHospitalId())
                .eq(dto.getNurseId() != null, MedicalDepartment::getNurseId, dto.getNurseId())
                .like(dto.getName() != null && dto.getName() != "", MedicalDepartment::getName, dto.getName());
        return this.selectPage(pageInfo, queryWrapper);
    }

    @Select("select * from  medical_department where name=#{name} and hospital_id=#{hospitalId}")
    MedicalDepartment findByNameAndHospitalId(@Param("name") String name, @Param("hospitalId") Integer hospitalId);


    @Select("select * from  medical_department where nurse_id=#{nurseId} and hospital_id=#{hospitalId}")
    MedicalDepartment findByNurseIdAndHospitalId(@Param("nurseId") Integer nurseId, @Param("hospitalId") Integer hospitalId);

    @Select("<script>select a.id, a.name, a.hospital_id, a.nurse_id, b.name as hospital_name, d.user_name as nurse_name from medical_department a left join medical_authorized_hospital b on a.hospital_id=b.id left join base_nurse_info c on c.user_id=a.nurse_id left join base_user_info d on d.id=c.user_id <where><if test='entity.name!=null and entity.name!=\"\"'>and a.name like CONCAT('%', #{ entity.name }, '%')</if><if test='entity.hospitalName!=null and entity.hospitalName!=\"\"'>and b.name like CONCAT('%', #{entity.hospitalName}, '%')</if><if test='entity.nurseName!=null and entity.nurseName!=\"\"'>and (d.user_name like CONCAT('%', #{entity.nurseName}, '%') or c.nurse_name like CONCAT('%', #{entity.nurseName}, '%'))</if></where></script>")
    List<DepartmentResultDto> queryByPage(@Param("entity") DepartmentPageDto dto, Page<DepartmentResultDto> page);
    @Select("<script>" +
            "select a.id, a.name, a.hospital_id, a.nurse_id, b.name as hospital_name, " +
            "d.user_name as nurse_name from medical_department a " +
            "left join medical_authorized_hospital b on a.hospital_id=b.id " +
            "left join base_nurse_info c on c.user_id=a.nurse_id left join base_user_info d on d.id=c.user_id " +
            "<where><if test='entity.name!=null and entity.name!=\"\"'> " +
            "and a.name like CONCAT('%', #{ entity.name }, '%')</if>" +
            "<if test='entity.hospitalName!=null and entity.hospitalName!=\"\"'>" +
            "and b.name like CONCAT('%', #{entity.hospitalName}, '%')</if>" +
            "<if test='entity.nurseName!=null and entity.nurseName!=\"\"'>" +
            "and (d.user_name like CONCAT('%', #{entity.nurseName}, '%') or c.nurse_name like CONCAT('%', #{entity.nurseName}, '%'))</if>" +
            "</where></script>")
    List<DepartmentResultDto> queryByAll(@Param("entity") DepartmentPageDto dto);

    @Select("<script>select id,name,hospital_id as pid from medical_department<where><if test='id!=null and id!=0'>hospital_id=#{id}</if></where></script>")
    List<HospitalDropdownDto> findSimpleList(Long id);
}
