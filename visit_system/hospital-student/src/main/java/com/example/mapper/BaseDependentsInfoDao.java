package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.baseDependentDto.AddOrUpdateDependentDto;
import com.example.dto.baseDependentDto.QueryDependentByPageDto;
import com.example.pojo.BaseDependentsInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 家属表 Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Mapper
public interface BaseDependentsInfoDao extends BaseMapper<BaseDependentsInfo> {

    @Select("<script> SELECT d.*, u.user_name as patient_name FROM `base_dependents_info` d " +
            "LEFT JOIN base_user_info u ON u.id = d.patient_id " +
            "<where> " +
            "<if test=\"dto.patientId != null\"> And patient_id=#{dto.patientId} </if>" +
            "</where> " +
            " </script>")
    List<QueryDependentByPageDto> queryByPage(@Param("dto") QueryDependentByPageDto dto, Page<QueryDependentByPageDto> pageInfo);
}
