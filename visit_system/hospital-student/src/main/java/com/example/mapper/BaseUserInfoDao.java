package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.baseAdminDto.NurseListDto;
import com.example.dto.baseAdminDto.QueryConditionDto;
import com.example.dto.baseUserDto.*;
import com.example.pojo.BaseUserInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Mapper
public interface BaseUserInfoDao extends BaseMapper<BaseUserInfo> {
    @Select("select id from base_user_info order by id desc limit 1")
    Integer queryMaxId();

    /*
    通过id和电话查询用户
     */
    @Select("select * from base_user_info where phone_number= #{phoneNumber}")
    BaseUserInfo selectByPhone(@Param("phoneNumber") String phoneNumber);

    void insertUser(@Param("dto") BaseUserInfo baseUserInfo);

    /**
     * 查询用户列表
     * @param dto
     * @return
     */
    Page<FindUserPageDto> findUserPage(@Param("dto") QueryUserConditionDto dto,
                                       @Param("page") Page<FindUserPageDto> page
                                       );
    Integer findUserCount(@Param("dto") QueryUserConditionDto dto);

    Integer findPatientByPatientList(@Param("patientIds") List<Integer> patientIds);

    Page<NurseListDto> findNurseListByAdmin(@Param("dto") QueryConditionDto queryConditionDto,
                                            @Param("page") Page<NurseListDto> page);
    List<UserListDto> queryByPage(@Param("entity") UserPageDto dto, Page<UserListDto> page, String type);

    List<UserListDto> queryByAll(@Param("entity") UserPageDto dto, String type);

    List<UserDdlDto> queryDropdownList(String code, String type);
}
