package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.baseAdminDto.NurseListDto;
import com.example.dto.baseNurseDto.BaseInfoDto;
import com.example.dto.baseNurseDto.NurseDropdownDto;
import com.example.dto.baseNurseDto.NursePageDto;
import com.example.pojo.BaseNurseInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Set;

/**
 * <p>
 * 护士表 Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Mapper
public interface BaseNurseInfoDao extends BaseMapper<BaseNurseInfo> {

    BaseNurseInfo findByUserId(Integer userId);

    List<BaseNurseInfo> findByDepartmentId(Long departmentId);

    List<BaseNurseInfo> findByDepartmentIds(@Param("ids") List<Long> ids);

    List<NurseDropdownDto> findAllName();

    BaseInfoDto findByIdAll(@Param("id") Integer id);

    List<NurseListDto> queryByPage(@Param("entity") NursePageDto dto, Page<NurseListDto> page, String tpye);

    List<NurseListDto> queryByAll(@Param("entity") NursePageDto dto);
}
