package com.example.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.md5.PasswordUtil;
import com.example.common.FileUtils;
import com.example.common.SystemConstants;
import com.example.dto.base.PageResult;
import com.example.dto.base.ResultBase;
import com.example.dto.baseAdminDto.EnrollNurseDto;
import com.example.dto.baseAdminDto.NurseListDto;
import com.example.dto.baseAdminDto.QueryConditionDto;
import com.example.dto.baseUserDto.FindUserPageDto;
import com.example.dto.baseUserDto.QueryUserConditionDto;
import com.example.dto.imageRescourceDto.ImageUploadResultDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.mapper.BaseNurseInfoDao;
import com.example.mapper.BaseUserInfoDao;
import com.example.pojo.BaseNurseInfo;
import com.example.pojo.BaseUserInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class BaseAdminServiceImpl implements BaseAdminService{
    @Autowired
    private BaseUserInfoDao userInfoDao;
    @Autowired
    private BaseNurseInfoDao nurseInfoDao;

    @Autowired
    private ImageResourceService imageResourceService;

    @Autowired
    private BaseNurseInfoService nurseInfoService;

    @Autowired
    private FileUtils fileUtils;
    @Override
    @Transactional
    public ResultBase<Void> enroll(EnrollNurseDto enrollNurseDto) {
        BizAssertUtils.notNull(enrollNurseDto.getDepartmentId(),"科室id不能为空");
        BaseUserInfo basePatientInfo = userInfoDao.selectByPhone(enrollNurseDto.getPhoneNumber());
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        /*
         * 1.通过手机号判断是否存在创建
         * 2.存储信息到user表
         * 3.设置创建人id为管理员id
         * 3.
         */
        BaseUserInfo baseUserInfo = null;
        //通过手机号查询是否存在这个手机号用户用户
        LambdaQueryWrapper<BaseUserInfo> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(BaseUserInfo::getPhoneNumber,enrollNurseDto.getPhoneNumber());
        baseUserInfo = userInfoDao.selectOne(lambdaQueryWrapper);
        BizAssertUtils.isNull(baseUserInfo,"该手机号已经注册");
        //存储信息到user表
        baseUserInfo = new BaseUserInfo();
        baseUserInfo.setUserName(enrollNurseDto.getUserName());
        baseUserInfo.setStatus(1);
        baseUserInfo.setPhoneNumber(enrollNurseDto.getPhoneNumber());
        String generate = PasswordUtil.generate(enrollNurseDto.getPhoneNumber().substring(5), SystemConstants.PASSWORD_KEY);
        baseUserInfo.setPassword(generate);
        baseUserInfo.setLastUpdateUserId(userDto.getUserId());
        baseUserInfo.setCreateUserId(userDto.getUserId());
        baseUserInfo.setRole("005222");
        BaseUserInfo admin = userInfoDao.selectById(userDto.getUserId());
        baseUserInfo.setHospitalId(admin.getHospitalId());

        //插入用户表数据
        int insert = userInfoDao.insert(baseUserInfo);
        BizAssertUtils.isTrue(insert>0,"注册失败");

        //获取护士id
        lambdaQueryWrapper.clear();
        lambdaQueryWrapper.orderByDesc(BaseUserInfo::getCreateTime).last("limit 1");
        BaseUserInfo nurseInfo = userInfoDao.selectOne(lambdaQueryWrapper);
//        //插入护士头像
//        List<ImageUploadResultDto> imageUploadResultDtos = new ArrayList<>();
//        ImageUploadResultDto imageUploadResultDto = new ImageUploadResultDto();
//        imageUploadResultDtos.add(imageUploadResultDto);
//        imageResourceService.addImages(imageUploadResultDtos,nurseInfo.getId(),"009001");
        //插入二维码
        ImageUploadResultDto qrCode = nurseInfoService.getQrCode(nurseInfo.getId());
        imageResourceService.addOneImage(qrCode,nurseInfo.getId(),"009002");

        BaseNurseInfo baseNurseInfo = new BaseNurseInfo();
        BeanUtil.copyProperties(enrollNurseDto,baseNurseInfo);
        baseNurseInfo.setCreateUserId(userDto.getUserId());
        baseNurseInfo.setUpdateUserId(userDto.getUserId());
        baseNurseInfo.setUserId(nurseInfo.getId());

        int insert1 = nurseInfoDao.insert(baseNurseInfo);
        BizAssertUtils.isTrue(insert1>0,"新增护士失败");
        return ResultBase.success();
    }

    @Override
    @Transactional
    public ResultBase<Void> updateByIds(Integer id) {
        BaseUserInfo baseUserInfo = userInfoDao.selectById(id);
        BizAssertUtils.notNull(baseUserInfo,"护士不存在");
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        baseUserInfo.setLastUpdateUserId(userDto.getUserId());
        baseUserInfo.setLastUpdateTime(LocalDateTime.now());
        baseUserInfo.setStatus(baseUserInfo.getStatus()==1?0:1);
        userInfoDao.updateById(baseUserInfo);
        return ResultBase.success();
    }

    /**
     * （
     *    1.departmentID和position直接查询护士表，
     *    2.在将护士表将查询结果设置到返回列表
     *    3.护士表查询结果user_id写成数组，
     *    4.在通过name和status查询护士表，将user_id设置为查询条件（in）
     *    5.在将用户表数据填入返回列表
     * ）
     * @param queryConditionDto
     * @return queryList
     */
    @Override
    public PageResult<NurseListDto> queryNurse(QueryConditionDto queryConditionDto) {
        //todo 护士长查询护士
        BizAssertUtils.isTrue(ThreadLocalTokenContextHolder.getUserDto()
                .getRole().equals("005888"),"您没有权限");
        Page<NurseListDto> page = new Page(queryConditionDto.getCurrentPage(),queryConditionDto.getPageSize());
        Page<NurseListDto> req = userInfoDao.findNurseListByAdmin(queryConditionDto,page);
        return PageResult.from(req);
    }

    @Override
    public Page<FindUserPageDto> queryUserPage(QueryUserConditionDto dto) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BizAssertUtils.isTrue(userDto.getRole().equals("005888"),"您没有权限");
        Page<FindUserPageDto> page = new Page<>(dto.getCurrentPage(),dto.getPageSize());
        Page<FindUserPageDto> data = userInfoDao.findUserPage(dto,page);
        return data;
    }

    @Override
    public ResultBase<EnrollNurseDto> getDetail(Integer id) {
        BaseUserInfo baseUserInfo = userInfoDao.selectById(id);
        BizAssertUtils.notNull(baseUserInfo,"该护士不存在");
        EnrollNurseDto enrollNurseDto = new EnrollNurseDto();
        BeanUtil.copyProperties(baseUserInfo,enrollNurseDto);
        LambdaQueryWrapper<BaseNurseInfo> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(BaseNurseInfo::getUserId,id);
        BaseNurseInfo baseNurseInfo = nurseInfoDao.selectOne(lambdaQueryWrapper);
        BeanUtil.copyProperties(baseNurseInfo,enrollNurseDto);
        return ResultBase.successData(enrollNurseDto);
    }

    @Override
    @Transactional
    public void updateNurseInfo(EnrollNurseDto dto) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BizAssertUtils.notNull(dto.getId(),"id不能为空");
        BaseNurseInfo baseNurseInfo = nurseInfoDao.selectById(dto.getId());
        BizAssertUtils.notNull(baseNurseInfo,"修改的护士不存在");
        if (userDto.getRole().equals("005222")) {
            BizAssertUtils.isTrue(baseNurseInfo.getDepartmentId().equals(baseNurseInfo.getDepartmentId()),"不能修改科室");
        }
        Integer userId = baseNurseInfo.getUserId();
        BaseUserInfo baseUserInfo = userInfoDao.selectById(userId);
        BizAssertUtils.notNull(baseUserInfo,"用户信息不存在");

        baseNurseInfo.setIntroduce(dto.getIntroduce());
        baseNurseInfo.setAge(dto.getAge());
        baseNurseInfo.setUpdateUserId(ThreadLocalTokenContextHolder.getUserDto().getUserId());
        baseNurseInfo.setSex(dto.getSex());
        baseNurseInfo.setPosition(dto.getPosition());
        nurseInfoDao.updateById(baseNurseInfo);
        baseUserInfo.setUserName(dto.getUserName());
        baseUserInfo.setPhoneNumber(dto.getPhoneNumber());
        userInfoDao.updateById(baseUserInfo);
    }

    @Override
    public void resetPassword(Integer userId) {
        BaseUserInfo baseUserInfo = userInfoDao.selectById(userId);
        BizAssertUtils.notNull(baseUserInfo,"用户不存在");
        String phoneNumber = baseUserInfo.getPhoneNumber();
        String password = phoneNumber.substring(5);
        String generate = PasswordUtil.generate(password, SystemConstants.PASSWORD_KEY);
        baseUserInfo.setPassword(generate);
        userInfoDao.updateById(baseUserInfo);
    }
}
