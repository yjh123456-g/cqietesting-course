package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.base.ResultBase;
import com.example.dto.basePatientDto.MyHeadUrlAndNameDto;
import com.example.dto.baseUserDto.*;
import com.example.pojo.BaseUserInfo;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
public interface BaseUserInfoService extends IService<BaseUserInfo> {
    /**
     * 判断微信用户是否注册
     *
     * @param openId 微信id
     * @return
     */
    BaseUserInfo getUserByOpenId(String openId);

    /**
     * 获取用户
     *
     * @param userId
     * @return
     */
    BaseUserInfo getUserByUserId(Integer userId);

    /**
     * 微信用户注册
     *
     * @param enrollDto 注册用户信息
     * @return
     */
    ReturnLoginDto enroll(EnrollDto enrollDto);


    /**
     * 生成用户二维码图片并保存在项目路径下
     *
     * @param id
     * @return 返回二维码路径
     */
    String getQrCode(Integer id);

    /**
     * 登录返回token 和需要的个人信息
     *
     * @param LoginDto 登录信息
     * @return token
     */
    ReturnLoginDto Login(LoginDto LoginDto);

    /**
     * 微信登录
     *
     * @param loginDto 微信识别码
     * @return 返回token
     */
    BaseUserInfo WxLogin(LoginDto loginDto);

    Integer getIdByUserId(BaseUserInfo user);


    /**
     * 手机号登录
     *
     * @param phoneNumber 手机号
     * @param pwd         密码
     * @return 返回token
     */
    BaseUserInfo PhoneLogin(String phoneNumber, String pwd);

    /**
     * 获取头像信息和姓名
     *
     * @return
     */

    MyHeadUrlAndNameDto getMyInfo();

    /**
     * 修改密码
     *
     * @param updatePasswordDto
     * @return
     */
    ResultBase<Void> updatePwd(UpdatePasswordDto updatePasswordDto);

    List<UserBaseDto> getAdminList();

    /**
     * 分页+条件查询
     * @param dto
     * @return
     */
    ResultBase<List<UserListDto>> queryByPage(UserPageDto dto);

    List<UserListDto> queryAll(UserPageDto dto);

    /**
     * 根据id查询
     */
    UserResultDto queryById(Long id);
    /**
     * 保存(新增或修改)
     *
     * @param hospitalBaseDto
     */
    Boolean addOrUpdate(UserAddOrUpdateDto hospitalBaseDto);

    /**
     * 根据ID单条删除
     * @param id
     */
    Boolean removeOne(Long id);

    /**
     * 根据ID批量删除
     * @param ids
     */
    Boolean removeBatch(List<Long> ids);

    /**
     * 下来菜单选项
     * @return
     */
    List<UserDdlDto> getDropdownList(Integer type);
}
