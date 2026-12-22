package com.example.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.DataDictionaryTypeEnum;
import com.example.common.ImangeMappingEnum;
import com.example.dto.baseAdminDto.NurseListDto;
import com.example.dto.baseNurseDto.NurseResultDto;
import com.example.enmu.RoleEnum;
import com.example.md5.PasswordUtil;
import com.example.common.QRCodeUtil;
import com.example.common.SystemConstants;
import com.example.config.AuthenticationFilter;
import com.example.dto.base.ResultBase;
import com.example.dto.basePatientDto.BasePatientInfoDto;
import com.example.dto.basePatientDto.MyHeadUrlAndNameDto;
import com.example.dto.baseUserDto.*;
import com.example.dto.imageRescourceDto.ImageUploadResultDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.JwtUtil;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.mapper.*;
import com.example.pojo.*;
import com.example.service.*;
import com.example.weixin.WxCode2SessionResp;
import com.twelvemonkeys.lang.StringUtil;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Service
public class BaseUserInfoServiceImpl extends ServiceImpl<BaseUserInfoDao, BaseUserInfo> implements BaseUserInfoService {


    @Autowired
    private BaseUserInfoDao userInfoDao;
    @Autowired
    private BasePatientInfoDao patientInfoDao;
    @Autowired
    private BaseNurseInfoDao nurseInfoDao;
    @Autowired
    private MedicalAuthorizedHospitalDao hospitalDao;
    @Autowired
    private BaseRelationDao RelationDao;
    @Autowired
    private BaseDependentsInfoDao dependentsInfoDao;
    @Autowired
    private BaseNursePatientDao baseNursePatientDao;
    @Autowired
    private ImageResourceDao imageResourceDao;

    @Autowired
    private ImageResourceService imageResourceService;

    @Autowired
    private RecordFollowUpService recordFollowUpServicee;
    @Autowired
    @Lazy
    private BaseNurseInfoService baseNurseInfoService;
    @Resource
    private RecordFollowUpDao recordFollowUpDao;
    //    @Resource
//    private WxService wxService;


    @Override
    public BaseUserInfo getUserByOpenId(String openId) {
        LambdaQueryWrapper<BaseUserInfo> queryWrapper = Wrappers.<BaseUserInfo>lambdaQuery();
        queryWrapper.eq(BaseUserInfo::getOpenid, openId);

        //查询是否存在这个用户的openid
        BaseUserInfo baseUserInfo = userInfoDao.selectOne(queryWrapper);
        //如果存在返回true，存在返回false
        return baseUserInfo;
    }

    @Override
    public BaseUserInfo getUserByUserId(Integer userId) {
        BaseUserInfo baseUserInfo = userInfoDao.selectById(userId);
        return baseUserInfo;
    }

    @Transactional
    public ReturnLoginDto enroll(EnrollDto enrollDto) {
        System.out.println(enrollDto);
        //返回对象
        ReturnLoginDto returnLoginDto = new ReturnLoginDto();

        //信息表id，用于存入ThreadLocal
        int id = 0;


        //通过code获取openid
//        WxCode2SessionResp resp = wxService.getOpenidByCode(enrollDto.getCode());
//        String openId = resp.getOpenid();
        String openId = null;
        if (StrUtil.isNotEmpty(enrollDto.getOpenid())){
            openId = enrollDto.getOpenid();
        }else{
            openId = getOpenId(enrollDto.getCode());
        }

        //通过openid查询用户
        BaseUserInfo userByOpenId = getUserByOpenId(openId);
        BizAssertUtils.isNull(userByOpenId, "您已注册");

        //判断是否存在手机号用户
        LambdaQueryWrapper<BaseUserInfo> lambdaQueryWrapper = Wrappers.lambdaQuery();
        lambdaQueryWrapper.eq(BaseUserInfo::getPhoneNumber, enrollDto.getPhoneNumber());
        BaseUserInfo TempUser = userInfoDao.selectOne(lambdaQueryWrapper);
        BizAssertUtils.isNull(TempUser, "手机号重复");


        /*
        1.创建用户实体对象
        2.注册信息的值赋值到用户对象
        3.存储用户
         */
        BaseUserInfo baseUserInfo = new BaseUserInfo();
        baseUserInfo.setUserName(enrollDto.getName());
        baseUserInfo.setHospitalId(enrollDto.getHospitalId());
        baseUserInfo.setOpenid(openId);
        baseUserInfo.setPhoneNumber(enrollDto.getPhoneNumber());
        //密码为手机号后六位
        String password = PasswordUtil.generate(enrollDto.getPhoneNumber().substring(5), SystemConstants.PASSWORD_KEY);
        baseUserInfo.setPassword(password);
        baseUserInfo.setRole("005000");
        baseUserInfo.setStatus(1);
        userInfoDao.insert(baseUserInfo);

        //插入头像图片
        List<ImageUploadResultDto> list = new ArrayList<>();
        list.add(enrollDto.getImageUploadResultDto());
        imageResourceService.addImages(list, baseUserInfo.getId(), "009001");

        //判断是否为本人创建，如果为本人，则为null 反之不为null
        int userId = baseUserInfo.getId();
        int createId = 0;
        if (enrollDto.getCreateUserId() != null) {
            createId = enrollDto.getCreateUserId();
            baseUserInfo.setCreateUserId(enrollDto.getCreateUserId());
            baseUserInfo.setLastUpdateUserId(enrollDto.getCreateUserId());
        } else {
            createId = userId;
            baseUserInfo.setCreateUserId(userId);
            baseUserInfo.setLastUpdateUserId(userId);
        }
        /**
         * 家属不用注册，逻辑取消
         */
//        //真为 家属，假为患者
//        int insert = 0;
//        if(enrollDto.getType()){
//            /*
//             * 1.先存入家属信息
//             * 2.在取出家属id
//             * 3.然后存患者家属关系表
//             */
//            BaseDependentsInfo dependentsInfo = new BaseDependentsInfo();
//            BeanUtil.copyProperties(enrollDto,dependentsInfo);
////            dependentsInfo.setUserId(userId);
//            dependentsInfo.setCreateUserId(createId);
//            dependentsInfo.setUpdateUserId(createId);
//            insert = dependentsInfoDao.insert(dependentsInfo);
//            BizAssertUtils.isTrue(insert>0,"创建失败");
//
//            //获取创建时间最迟的家属
//            LambdaQueryWrapper<BaseDependentsInfo> queryWrapper = Wrappers.lambdaQuery();
//            queryWrapper.orderByDesc(BaseDependentsInfo::getCreateTime)
//                    .last("limit 1");
//            BaseDependentsInfo baseDependentsInfo = dependentsInfoDao.selectOne(queryWrapper);
//            BaseRelation baseRelation = new BaseRelation();
//            baseRelation.setPatientId(enrollDto.getPatientId());
//            baseRelation.setDependentsId(baseDependentsInfo.getId());
//            int insert1 = RelationDao.insert(baseRelation);
//            BizAssertUtils.isTrue(insert1>0,"创建失败");
//
//            //存入返回信息
//            returnLoginDto.setRole("005111");
//            returnLoginDto.setId(baseDependentsInfo.getId());
//        } else {
        //患者
        BasePatientInfo patientInfo = new BasePatientInfo();
        BeanUtil.copyProperties(enrollDto, patientInfo);
        patientInfo.setAge(LocalDate.now());
        patientInfo.setUserId(userId);
        patientInfo.setCreateUserId(createId);
        patientInfo.setLastUpdateId(createId);
        patientInfo.setCreateTime(LocalDateTime.now());
        patientInfoDao.insert(patientInfo);

        //，获取患者id，存入患者护士关系表
        //获取最近注册的患者
//        LambdaQueryWrapper<BasePatientInfo> lambdaQueryWrapper1 = Wrappers.lambdaQuery();
//        lambdaQueryWrapper1.orderByDesc(BasePatientInfo::getCreateTime)
//                .last("limit 1");
//        BasePatientInfo patientInfo1 = patientInfoDao.selectOne(lambdaQueryWrapper1);
//        int patientId = patientInfo1.getUserId();
        /**
         * 存入患者护士关系表
         */
        BaseNursePatient baseNursePatient = new BaseNursePatient();
        baseNursePatient.setNurseId(enrollDto.getNurseId());
        baseNursePatient.setPatientId(patientInfo.getUserId());
        baseNursePatient.setBeginTime(LocalDateTime.now());
        int insert1 = baseNursePatientDao.insert(baseNursePatient);
        BizAssertUtils.isTrue(insert1 > 0, "创建失败");

        //存入返回信息
        returnLoginDto.setRole("005000");
        returnLoginDto.setId(patientInfo.getUserId());
//        设置本地线程
        ThreadLocalTokenContextHolder.setUserDto(returnLoginDto.getId(),
                baseUserInfo.getId(), baseUserInfo.getUserName(), baseUserInfo.getRole(), baseUserInfo.getHospitalId());

        //获取token
        TokenDto tokenDto = new TokenDto();
        tokenDto.setId(returnLoginDto.getId());
        tokenDto.setUserId(userId);
        String token = JwtUtil.createJWT(JSON.toJSONString(tokenDto));
        //存入公共返回信息
        AuthenticationFilter.tokenOnlineList.add(token);
        returnLoginDto.setUserId(userId);
        returnLoginDto.setToken(token);
        //生成注册后填写的随访记录
        Map<String, Integer> defaultSheet = recordFollowUpServicee.createRecordByDefaultSheet(userId, enrollDto.getNurseId());
        returnLoginDto.setRecordId(defaultSheet.get("recordId"));
        returnLoginDto.setOpenid(openId);
        return returnLoginDto;
    }


    /**
     * 获取患者修改前信息
     *
     * @param patientId
     * @return
     */
    @Deprecated
    public BasePatientInfoDto getBaseUserInfo(Integer patientId) {
        if (patientId == null) {
            BizAssertUtils.isNull(false, "用户不存在");
        }
        BasePatientInfo patientInfo = patientInfoDao.selectById(patientId);
        BasePatientInfoDto userInfoDto = new BasePatientInfoDto();
        BeanUtil.copyProperties(patientInfo, userInfoDto);
        return userInfoDto;
    }

    @Deprecated
    public String getLink(Integer patientId) {
        return patientInfoDao.getLink(patientId);
    }

    @Value("${hostAddress}")
    String HOST_ADDRESS;
    @Value("${server.port}")
    String PORT;

    @Override
    public String getQrCode(Integer id) {
        String content = "https://" + HOST_ADDRESS + ":" + PORT + "/passQrcode?id=" + id;
        int qrWidth = 300; //二维码宽度
        int qrHeight = 300;//高度
        String formatName = ".png";//二维码图片类型
        //存放路径
        String imgPath = System.getProperty("user.dir") + "\\src\\main\\img\\QrCode" + "\\" + LocalDate.now() + UUID.randomUUID() + formatName;
        System.out.println("二维码存储路径" + imgPath);
        QRCodeUtil.mkdirs(imgPath);
        QRCodeUtil.encode(content, qrWidth, qrHeight, formatName, imgPath);//生成二维码
        return imgPath;
    }

    @Override
    public ReturnLoginDto Login(LoginDto loginDto) {
        ReturnLoginDto returnLoginDto = new ReturnLoginDto();
        //微信登录
        BaseUserInfo user = null;
        if (loginDto.getLoginType().equals("010001")) {
            BizAssertUtils.notNull(loginDto.getCode(), "系统繁忙，请稍后登录");
            user = WxLogin(loginDto);
            if (user.getId() == null){
                //没有注册，返回openid，避免重复使用code
                returnLoginDto.setOpenid(user.getOpenid());
                return returnLoginDto;
            }
        } else if (loginDto.getLoginType().equals("010002")) {
            //手机号密码登录
            user = PhoneLogin(loginDto.getPhoneNumber(), loginDto.getPassword());
        }
        //BizAssertUtils.isNull(ThreadLocalTokenContextHolder.getUserDto(),"您已经登录");
        BizAssertUtils.isFalse(user.getStatus() == 0, "您的账号已被锁定请联系管理员");
        //获取信息表id
        Integer id = getIdByUserId(user);
        ThreadLocalTokenContextHolder.setUserDto(id, user.getId(), user.getUserName(), user.getRole(), user.getHospitalId());
        //生成token
        TokenDto tokenDto = new TokenDto();
        tokenDto.setUserId(user.getId());
        tokenDto.setId(id);
        String content = JSON.toJSONString(tokenDto);
        String token = JwtUtil.createJWT(content);
        //存入在线列表
        AuthenticationFilter.tokenOnlineList.add(token);
        returnLoginDto.setToken(token);
        returnLoginDto.setRole(user.getRole());
        returnLoginDto.setId(id);
        returnLoginDto.setUserId(user.getId());
        returnLoginDto.setOpenid(user.getOpenid());
        RecordFollowUp recordFollowUp = recordFollowUpDao.selectOne(Wrappers.lambdaQuery(RecordFollowUp.class)
                .eq(RecordFollowUp::getPatientId, user.getId()).orderByAsc(RecordFollowUp::getId).last("limit 1"));
        if (recordFollowUp != null) returnLoginDto.setRecordId(recordFollowUp.getId());
        return returnLoginDto;
    }

    /*
    通过userId查询用户
     */
    public Integer getIdByUserId(BaseUserInfo user) {
        Integer id = 0;
        QueryWrapper lambdaQueryWrapper = new QueryWrapper<>();
        lambdaQueryWrapper.eq("user_id", user.getId());
        if (user.getRole().equals("005000")) {
            //患者
            BasePatientInfo Info = patientInfoDao.selectOne(lambdaQueryWrapper);
            id = Info.getId();
        } else if (user.getRole().equals("005111")) {
            //家属
            BaseDependentsInfo Info = dependentsInfoDao.selectOne(lambdaQueryWrapper);
            id = Info.getId();
        } else if (user.getRole().equals("005222")) {
            //护士
            BaseNurseInfo Info = nurseInfoDao.selectOne(lambdaQueryWrapper);
            id = Info.getId();
        } else if (user.getRole().equals("005888")) {
            //管理员
            id = user.getId();
        }
        return id;
    }


    @Override
    public BaseUserInfo WxLogin(LoginDto loginDto) {
        //通过code获取openid
        String openId = "";
        if (StrUtil.isNotEmpty(loginDto.getOpenid())){
            openId = loginDto.getOpenid();
        }else{
            openId = getOpenId(loginDto.getCode());
        }

        //通过openid查询是否存在用户
        BaseUserInfo user = getUserByOpenId(openId);
        if (user == null){
            user = new BaseUserInfo();
            user.setOpenid(openId);
        }
        //判断是否存在用户
//        BizAssertUtils.notNull(user, openId, openId);
        return user;
    }

    /*
    微信小程序注册需要的注册码
     */
    @Value("${weiXin.appId}")
    private String appId;
    @Value("${weiXin.secret}")
    private String secret;

    /**
     * 通过code调用微信接口获取openId
     *
     * @param code
     * @return
     */
    public String getOpenId(String code) {
        String url = "https://api.weixin.qq.com/sns/jscode2session?" +
                "appId=" + appId +
                "&secret=" + secret +
                "&js_code=" + code +
                "&grant_type=authorization_code";
        String content = HttpUtil.get(url);
        System.out.println(content);
        WxLoginDto loginDto = JSON.parseObject(content, WxLoginDto.class);
        BizAssertUtils.notNull(loginDto.getOpenid(), "注册失败");
        String openid = loginDto.getOpenid();
        return openid;
    }

    /**
     * 通过手机号登录
     *
     * @param phoneNumber 手机号
     * @param pwd         密码
     * @return
     */
    @Override
    public BaseUserInfo PhoneLogin(String phoneNumber, String pwd) {
        BizAssertUtils.notNull(phoneNumber, "手机号不能为空");
        BizAssertUtils.notNull(pwd, "密码不能为空");
        //用手机号为条件，查询用户
        LambdaQueryWrapper<BaseUserInfo> lambdaQueryWrapper = Wrappers.lambdaQuery();
        lambdaQueryWrapper.eq(BaseUserInfo::getPhoneNumber, phoneNumber);
        BaseUserInfo user = userInfoDao.selectOne(lambdaQueryWrapper);
        //判断是否存在次用户
        BizAssertUtils.notNull(user, "用户未注册");
        //患者不能手机号登录
        BizAssertUtils.isFalse(user.getRole().equals("005000"),"你不能手机号登录");
        String generate = PasswordUtil.generate(pwd, SystemConstants.PASSWORD_KEY);
        String password = user.getPassword();
        BizAssertUtils.isTrue(password.equals(generate), "密码错误");
        return user;
    }

    @Override
    public MyHeadUrlAndNameDto getMyInfo() {
        MyHeadUrlAndNameDto myHeadUrlAndNameDto = new MyHeadUrlAndNameDto();
        BaseUserInfo baseUserInfo = null;
        if(ThreadLocalTokenContextHolder.getUserDto()==null) return null;
        //病人
        if (ThreadLocalTokenContextHolder.getUserDto().getRole().equals("005000")) {
//            BasePatientInfo patientInfo = patientInfoDao.selectById(ThreadLocalTokenContextHolder.getUserDto().getId());
//            baseUserInfo = userInfoDao.selectById(patientInfo.getUserId());
            baseUserInfo = userInfoDao.selectById(ThreadLocalTokenContextHolder.getUserDto().getUserId());
        } else if (ThreadLocalTokenContextHolder.getUserDto().getRole().equals("005111")) {
            BaseDependentsInfo baseDependentsInfo = dependentsInfoDao.selectById(ThreadLocalTokenContextHolder.getUserDto().getId());
//            baseUserInfo = userInfoDao.selectById(baseDependentsInfo.getUserId());
        } else if (ThreadLocalTokenContextHolder.getUserDto().getRole().equals("005222")) {
            BaseNurseInfo baseNurseInfo = nurseInfoDao.selectById(ThreadLocalTokenContextHolder.getUserDto().getId());
            baseUserInfo = userInfoDao.selectById(baseNurseInfo.getUserId());
            ImageUploadResultDto imageUploadResultDto = baseNurseInfoService.queryQrcode(baseNurseInfo.getUserId());
//            myHeadUrlAndNameDto.setQrcodeUrl("upload/NurseQrCode9aae63d09a7a42b99493a5e20f6a0cef.png");
            myHeadUrlAndNameDto.setQrcodeUrl(imageUploadResultDto.getFileUrl());
        } else if (ThreadLocalTokenContextHolder.getUserDto().getRole().equals("005888")) {
            baseUserInfo = userInfoDao.selectById(ThreadLocalTokenContextHolder.getUserDto().getId());
        }
        myHeadUrlAndNameDto.setUserId(ThreadLocalTokenContextHolder
                .getUserDto().getUserId());
        myHeadUrlAndNameDto.setName(baseUserInfo.getUserName());
        ImageResource imageResource = imageResourceService.findOneImage(baseUserInfo.getId(), "009001");
        //String baseUrl = "http://" + HOST_ADDRESS + ":" + PORT + "/";
        if(imageResource!=null) imageResource.setFileUrl(imageResource.getFileUrl());
        myHeadUrlAndNameDto.setHeadUrl(imageResource.getFileUrl());
        return myHeadUrlAndNameDto;
    }

    @Override
    public ResultBase<Void> updatePwd(UpdatePasswordDto updatePasswordDto) {
        //获得当前用户
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BaseUserInfo baseUserInfo = userInfoDao.selectById(userDto.getUserId());
        String oldPassword = PasswordUtil.generate(updatePasswordDto.getOldPwd(), SystemConstants.PASSWORD_KEY);
        BizAssertUtils.isTrue(oldPassword.equals(baseUserInfo.getPassword()), "旧密码错误");
        BizAssertUtils.isTrue(updatePasswordDto.getNewPwd().equals(
                updatePasswordDto.getConfirmPwd()), "前后密码不一致");
        //保存信息
        String newPassword = PasswordUtil.generate(updatePasswordDto.getConfirmPwd(), SystemConstants.PASSWORD_KEY);
        baseUserInfo.setPassword(newPassword);
        userInfoDao.updateById(baseUserInfo);
        return ResultBase.success();

    }

    @Override
    public List<UserBaseDto> getAdminList() {
        LambdaQueryWrapper<BaseUserInfo> lambdaQueryWrapper = Wrappers.lambdaQuery();
        lambdaQueryWrapper.eq(BaseUserInfo::getRole, RoleEnum.ADMIN.getCode());
        List<BaseUserInfo> temp = userInfoDao.selectList(lambdaQueryWrapper);
        List<UserBaseDto> list = BeanUtil.copyToList(temp, UserBaseDto.class);
        return list;
    }

    @Override
    public ResultBase<List<UserListDto>> queryByPage(UserPageDto dto) {
        Page<UserListDto> pageInfo = new Page<>(dto.getCurrentPage(),dto.getPageSize());
        pageInfo.setRecords(userInfoDao.queryByPage(dto, pageInfo, ImangeMappingEnum.USER_HEAD.getCode()));
        if(pageInfo.getRecords()!=null && pageInfo.getRecords().size()>0){
            pageInfo.getRecords().stream().forEach(i->{
                i.setRoleName(RoleEnum.getByCode(i.getRole()).getMessage());
            });
        }
        return ResultBase.successData(pageInfo.getTotal(), pageInfo.getRecords());
    }

    @Override
    public List<UserListDto> queryAll(UserPageDto dto) {
        List<UserListDto> list = userInfoDao.queryByAll(dto, ImangeMappingEnum.USER_HEAD.getCode());
        if(list!=null && list.size()>0){
            list.stream().forEach(i->{
                i.setRoleName(RoleEnum.getByCode(i.getRole()).getMessage());
            });
        }
        return list;
    }

    @Override
    public UserResultDto queryById(Long id) {
        BaseUserInfo entity = userInfoDao.selectById(id);
        UserResultDto result = new UserResultDto();
        BeanUtil.copyProperties(entity, result);
        result.setOpenId(entity.getOpenid());
        MedicalAuthorizedHospital hospital = hospitalDao.selectById(entity.getHospitalId());
        if(hospital!=null){
            result.setHospitalName(hospital.getName());
        }
        LambdaQueryWrapper<ImageResource> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(ImageResource::getSourceId, entity.getId())
                .eq(ImageResource::getImageType, ImangeMappingEnum.USER_HEAD.getCode());
        ImageResource imageResource = imageResourceDao.selectOne(lambdaQueryWrapper);
        //String baseUrl = "http://" + HOST_ADDRESS + ":" + PORT + "/";
        if(imageResource!=null) result.setHeadUrl(imageResource.getFileUrl());
        if(!StringUtil.isEmpty(entity.getRole())) result.setRoleName(RoleEnum.getByCode(entity.getRole()).getMessage());
        return result;
    }

    @Override
    public Boolean addOrUpdate(UserAddOrUpdateDto dto) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BaseUserInfo baseUserInfo = new BaseUserInfo();
        BeanUtil.copyProperties(dto, baseUserInfo);
        int ret = 0;
        if(dto.getId()!=null){
            baseUserInfo.setLastUpdateUserId(userDto.getUserId());
            baseUserInfo.setLastUpdateTime(LocalDateTime.now());
            ret = userInfoDao.updateById(baseUserInfo);
        } else {
            BaseUserInfo temp = userInfoDao.selectByPhone(dto.getPhoneNumber());
            BizAssertUtils.isNull(temp, "手机号已存在！");
            String password = dto.getPhoneNumber().substring(5);
            String generate = PasswordUtil.generate(password, SystemConstants.PASSWORD_KEY);
            baseUserInfo.setPassword(generate);
            baseUserInfo.setStatus(1);
            baseUserInfo.setCreateUserId(userDto.getUserId());
            baseUserInfo.setCreateTime(LocalDateTime.now());
            ret = userInfoDao.insert(baseUserInfo);
        }
        if(!StringUtils.isEmpty(dto.getHeadUrl())){
            LambdaQueryWrapper<ImageResource> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(ImageResource::getSourceId, baseUserInfo.getId())
                    .eq(ImageResource::getImageType, ImangeMappingEnum.USER_HEAD.getCode());
            ImageResource imageResource = imageResourceDao.selectOne(lambdaQueryWrapper);
            if(imageResource!=null) {
                imageResource.setFileUrl(dto.getHeadUrl());
                imageResource.setFileId(Long.parseLong(ImangeMappingEnum.USER_HEAD.getCode()));
                imageResource.setUpdateTime(LocalDateTime.now());
                imageResourceDao.updateById(imageResource);
            } else {
                imageResource = new ImageResource();
                imageResource.setFileUrl(dto.getHeadUrl());
                imageResource.setFileId(Long.parseLong(ImangeMappingEnum.USER_HEAD.getCode()));
                imageResource.setCreateTime(LocalDateTime.now());
                imageResource.setSourceId(baseUserInfo.getId());
                imageResource.setImageType(ImangeMappingEnum.USER_HEAD.getCode());
                imageResourceDao.insert(imageResource);
            }
        }
        return ret>0;
    }

    @Override
    public Boolean removeOne(Long id) {
        BaseUserInfo entity = userInfoDao.selectById(id);
        if(entity.getRole()!=null && entity.getRole().equals(RoleEnum.NURSE.getCode())) {
            LambdaQueryWrapper<BaseNurseInfo> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(BaseNurseInfo::getUserId, id);
            nurseInfoDao.delete(lambdaQueryWrapper);
        } else if(entity.getRole()!=null && entity.getRole().equals(RoleEnum.PATIENT.getCode())){
            LambdaQueryWrapper<BasePatientInfo> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(BasePatientInfo::getUserId, id);
            patientInfoDao.delete(lambdaQueryWrapper);
        }
        LambdaQueryWrapper<ImageResource> lqw = new LambdaQueryWrapper<>();
        lqw.eq(ImageResource::getSourceId, id)
                .eq(ImageResource::getImageType, ImangeMappingEnum.USER_HEAD.getCode());
        ImageResource imageResource = imageResourceDao.selectOne(lqw);
        if(imageResource!=null)
            imageResourceDao.deleteById(imageResource.getId());
        return this.removeById(id);
    }

    @Override
    public Boolean removeBatch(List<Long> ids) {
        List<BaseUserInfo> list = userInfoDao.selectBatchIds(ids);
        if(list!=null && list.size()>0){
            List<Integer> userList= list.stream().map(BaseUserInfo::getId).collect(Collectors.toList());
            List<Integer> nurseList= list.stream().filter(i->i.getRole().equals(RoleEnum.NURSE.getCode())).map(BaseUserInfo::getId).collect(Collectors.toList());
            List<Integer> patientList= list.stream().filter(i->i.getRole().equals(RoleEnum.PATIENT.getCode())).map(BaseUserInfo::getId).collect(Collectors.toList());
            if(nurseList!=null && nurseList.size()>0){
                LambdaQueryWrapper<BaseNurseInfo> lambdaQueryWrapper = new LambdaQueryWrapper<>();
                lambdaQueryWrapper.in(BaseNurseInfo::getUserId, nurseList);
                nurseInfoDao.delete(lambdaQueryWrapper);
            }
            if(patientList!=null && patientList.size()>0){
                LambdaQueryWrapper<BasePatientInfo> lambdaQueryWrapper = new LambdaQueryWrapper<>();
                lambdaQueryWrapper.in(BasePatientInfo::getUserId, patientList);
                patientInfoDao.delete(lambdaQueryWrapper);
            }
            LambdaQueryWrapper<ImageResource> lqw = new LambdaQueryWrapper<>();
            lqw.in(ImageResource::getSourceId, userList)
                    .eq(ImageResource::getImageType, ImangeMappingEnum.USER_HEAD.getCode());
            List<ImageResource> imageList = imageResourceDao.selectList(lqw);
            if(imageList!=null && imageList.size()>0)
                imageResourceDao.deleteBatchIds(imageList.stream().map(ImageResource::getId).collect(Collectors.toList()));
        }
        return userInfoDao.deleteBatchIds(ids)>0;
    }

    @Override
    public List<UserDdlDto> getDropdownList(Integer type) {
        RoleEnum temp = null;
        if(type!=null) temp = RoleEnum.getByNum(type.toString());
        String role = "";
        if(temp!=null) role = temp.getCode();
        return userInfoDao.queryDropdownList(role, ImangeMappingEnum.USER_HEAD.getCode());
    }


}
