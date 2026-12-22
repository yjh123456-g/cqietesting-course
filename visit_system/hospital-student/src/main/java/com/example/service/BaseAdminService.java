package com.example.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.dto.base.PageResult;
import com.example.dto.base.ResultBase;
import com.example.dto.baseAdminDto.EnrollNurseDto;
import com.example.dto.baseAdminDto.NurseListDto;
import com.example.dto.baseAdminDto.QueryConditionDto;
import com.example.dto.baseAdminDto.UpdateByIdsDto;
import com.example.dto.baseUserDto.FindUserPageDto;
import com.example.dto.baseUserDto.QueryUserConditionDto;

public interface BaseAdminService {
    /**
     * 护士注册
     * @param enrollNurseDto
     * @return
     */
    ResultBase<Void> enroll(EnrollNurseDto enrollNurseDto);

    /**
     * 批量修改用户状态
     * @return
     */
    ResultBase<Void> updateByIds(Integer id);


    /**
     * 条件查询护士
     * @param queryConditionDto
     */
    PageResult<NurseListDto> queryNurse(QueryConditionDto queryConditionDto);

    /**
     * 分页查询用户
     * @param dto
     * @return
     */
    Page<FindUserPageDto> queryUserPage(QueryUserConditionDto dto);

    /**
     * 获取护士详情
     * @param id
     * @return
     */
    ResultBase<EnrollNurseDto> getDetail(Integer id);

    /**
     * 修改护士信息
     * @param dto
     */
    void updateNurseInfo(EnrollNurseDto dto);

    void resetPassword(Integer userId);
}
