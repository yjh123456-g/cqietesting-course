package com.example.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.hospitalDto.HospitalDropdownDto;
import com.example.dto.hospitalDto.MedicalAuthorizedHospitalPo;
import com.example.pojo.MedicalAuthorizedHospital;

import org.apache.commons.lang.StringUtils;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;
import java.util.Set;

/**
 * <p>
 * 授权医院 Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年03月15日
 */
@Mapper
public interface MedicalAuthorizedHospitalDao extends BaseMapper<MedicalAuthorizedHospital> {

    /**
     * 校验医院状态是否为启用
     *
     * @return
     */
    default MedicalAuthorizedHospital findByIdAndIsValid(@Param("hospitalId") Integer hospitalId) {
        LambdaQueryWrapper<MedicalAuthorizedHospital> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(MedicalAuthorizedHospital::getId, hospitalId)
                .eq(MedicalAuthorizedHospital::getStatus, true);
        return this.selectOne(queryWrapper);
    }


    @Select("select * from  medical_authorized_hospital where  name=#{name}")
    MedicalAuthorizedHospital findByHospitalName(@Param("name") String name);

    @Select({"<script>select * from medical_authorized_hospital where id in <foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach></script>"})
    List<MedicalAuthorizedHospital> findParentInfo(@Param("ids") Set<Long> ids);

    @Select("select max(code) from  medical_authorized_hospital where  parent_id=#{parentId}")
    String findMaxCodeByParentId(@Param("parentId") Long parentId);


    @Update("update medical_authorized_hospital set status=#{status} where id=#{id}")
    int updateStatus(@Param("id") Long id, @Param("status") boolean status);

    default Page<MedicalAuthorizedHospital> queryByPage(MedicalAuthorizedHospitalPo po) {
        Page<MedicalAuthorizedHospital> page = new Page<>(po.getCurrentPage(), po.getPageSize());
        LambdaQueryWrapper<MedicalAuthorizedHospital> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.isNotEmpty(po.getName()), MedicalAuthorizedHospital::getName, po.getName());
        queryWrapper.like(StringUtils.isNotEmpty(po.getPhoneNumber()), MedicalAuthorizedHospital::getPhoneNumber, po.getPhoneNumber());
        queryWrapper.gt(po.getCreateBeginTime()!=null, MedicalAuthorizedHospital::getCreateTime, po.getCreateBeginTime());
        queryWrapper.lt(po.getCreateEndTime()!=null, MedicalAuthorizedHospital::getCreateTime, po.getCreateEndTime());
        queryWrapper.orderByAsc(MedicalAuthorizedHospital::getParentId, MedicalAuthorizedHospital::getSort);
        return this.selectPage(page, queryWrapper);
    }

    default List<MedicalAuthorizedHospital> queryByAll(MedicalAuthorizedHospitalPo po) {
        LambdaQueryWrapper<MedicalAuthorizedHospital> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.isNotEmpty(po.getName()), MedicalAuthorizedHospital::getName, po.getName());
        queryWrapper.like(StringUtils.isNotEmpty(po.getPhoneNumber()), MedicalAuthorizedHospital::getPhoneNumber, po.getPhoneNumber());
        queryWrapper.gt(po.getCreateBeginTime()!=null, MedicalAuthorizedHospital::getCreateTime, po.getCreateBeginTime());
        queryWrapper.lt(po.getCreateEndTime()!=null, MedicalAuthorizedHospital::getCreateTime, po.getCreateEndTime());
        queryWrapper.orderByAsc(MedicalAuthorizedHospital::getParentId, MedicalAuthorizedHospital::getSort);
        return this.selectList(queryWrapper);
    }

    @Select("select id,name from medical_authorized_hospital where status=1")
    List<HospitalDropdownDto> findAllName();
}
