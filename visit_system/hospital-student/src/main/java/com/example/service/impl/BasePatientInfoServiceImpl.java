package com.example.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.DataDictionaryTypeEnum;
import com.example.common.FileUtils;
import com.example.common.ImangeMappingEnum;
import com.example.common.QRCodeUtil;
import com.example.dto.base.ResultBase;
import com.example.dto.basePatientDto.*;
import com.example.dto.imageRescourceDto.ImageUploadResultDto;
import com.example.dto.recordFollowUpDto.FollowUpPatientDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.mapper.*;
import com.example.pojo.*;
import com.example.service.BasePatientInfoService;
import com.example.service.ImageResourceService;
import com.example.service.RecordFollowUpService;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * <p>
 * 患者表 服务实现类
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Service
public class BasePatientInfoServiceImpl extends ServiceImpl<BasePatientInfoDao, BasePatientInfo> implements BasePatientInfoService {
    @Autowired
    private BasePatientInfoDao patientInfoDao;
    @Autowired
    private BaseUserInfoDao userInfoDao;
    @Autowired
    private BaseNurseInfoDao nurseInfoDao;
    @Autowired
    private BaseRelationDao RelationDao;

    @Autowired
    private BaseNursePatientDao baseNursePatientDao;
    @Autowired
    private BaseDependentsInfoDao dependentsInfoDao;
    @Autowired
    private MedicalAuthorizedHospitalDao hospitalDao;
    @Autowired
    private DataDictionaryDao dataDictionaryDao;

    @Autowired
    private ImageResourceDao imageResourceDao;

    @Autowired
    private ImageResourceService imageResourceService;

    @Autowired
    private RecordFollowUpService recordFollowUpService;

    @Autowired
    private MedicalInformationDao medicalInformationDao;

    @Autowired
    private FileUtils fileUtils;


    @Override
    public Boolean UpdateUserInfo(BasePatientInfoDto baseUserInfoDto) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BaseUserInfo userInfo = userInfoDao.selectById(userDto.getUserId());
        userInfo.setUserName(baseUserInfoDto.getPatientName());
        userInfo.setPhoneNumber(baseUserInfoDto.getPhoneNumber());
        userInfo.setHospitalId(baseUserInfoDto.getHospitalId());
        userInfoDao.updateById(userInfo);
//        BizAssertUtils.isNull(patientInfo1, "手机号已存在");

        BasePatientInfo patientInfo = patientInfoDao.selectOne(Wrappers.lambdaQuery(BasePatientInfo.class)
                .eq(BasePatientInfo::getUserId, userDto.getUserId()));
        if (baseUserInfoDto.getLastUpdateId() == null) {
            patientInfo.setLastUpdateId(userDto.getUserId());
        } else {
            patientInfo.setLastUpdateId(baseUserInfoDto.getLastUpdateId());
        }
        BeanUtil.copyProperties(baseUserInfoDto, patientInfo);
        return updateById(patientInfo);
//        return this.update(patientInfo, null);
    }

    @Value("${hostAddress}")
    String HOST_ADDRESS;
    @Value("${server.port}")
    String PORT;

    @Override
    public String getQrCode() {
        BasePatientInfo patientInfo = patientInfoDao.selectById(ThreadLocalTokenContextHolder.getUserDto().getId());
        String content = "http://" + HOST_ADDRESS + ":" + PORT + "/basePatientInfo/getBingDingInfo /" + patientInfo.getId();
        System.out.println("访问地址" + content);
        int qrWidth = 300; //二维码宽度
        int qrHeight = 300;//高度
        String formatName = "png";
        String imgPath = System.getProperty("user.dir") + "\\src\\main\\img\\QrCode" + "\\" + LocalDate.now() + UUID.randomUUID() + ".png";
        QRCodeUtil.mkdirs(imgPath);
        QRCodeUtil.encode(content, qrWidth, qrHeight, formatName, imgPath);//生成二维码
        return imgPath;
    }

    public ImageUploadResultDto getQrCode(Integer userId) {
        BasePatientInfo patientInfo = patientInfoDao.findByUserId(userId);
        String content = "http://" + HOST_ADDRESS + ":" + PORT + "/basePatientInfo/getBingDingInfo /" + patientInfo.getId();

        int qrWidth = 300; //二维码宽度
        int qrHeight = 300;//高度
        String formatName = "png";

        //文件名称
        String imgPath = "PatientQrCode" + UUID.randomUUID().toString().replaceAll("-", "") + ".png";
        File file = QRCodeUtil.encode(content, qrWidth, qrHeight, formatName, imgPath);//生成二维码
        /**
         * 以下操作为上传图片服务器
         */
        byte[] data = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            int len;
            byte[] buffer = new byte[1024];
            while ((len = fileInputStream.read(buffer)) != -1) {
                baos.write(buffer, 0, len);
            }
            data = baos.toByteArray();
            fileInputStream.close();
            baos.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        ImageUploadResultDto imageUploadResultDto = fileUtils.upLoadQrCode(data, imgPath);
        return imageUploadResultDto;
    }

    @Override
    public BindingInfoDto getBingDingInfo(Integer id) {
        BasePatientInfo patientInfo = patientInfoDao.selectById(id);
        BindingInfoDto bindingInfoDto = new BindingInfoDto();
        bindingInfoDto.setPatientId(id);
        BeanUtil.copyProperties(patientInfo, bindingInfoDto);
        return bindingInfoDto;
    }

    @Override
    public PatientInfoDto getUserInfoById() {
        Integer patientId = ThreadLocalTokenContextHolder.getUserDto().getId();
        PatientInfoDto patientInfoDto = new PatientInfoDto();
        //获取病人信息
        BasePatientInfo patientInfo = patientInfoDao.selectById(patientId);
        BaseUserInfo baseUserInfo = userInfoDao.selectById(patientInfo.getUserId());
        patientInfoDto.setPatientName(baseUserInfo.getUserName());
        BeanUtil.copyProperties(patientInfo, patientInfoDto);

        List<ImageResource> images = imageResourceService.findImages(baseUserInfo.getId(), "009001");
        ImageResource headUrl = images.get(0);
        //String baseUrl = "http://" + HOST_ADDRESS + ":" + PORT + "/";
        if(headUrl!=null) headUrl.setFileUrl(headUrl.getFileUrl());
        patientInfoDto.setHeadUrl(headUrl);
        patientInfoDto.setPhoneNumber(baseUserInfo.getPhoneNumber());
        patientInfoDto.setUserId(ThreadLocalTokenContextHolder
                .getUserDto().getUserId());

        //通过关系表 查询护士id关系(条件：患者id排序 获得最迟管理病人的护士一个护士)
        LambdaQueryWrapper<BaseNursePatient> lambdaQueryWrapper = new LambdaQueryWrapper();
        lambdaQueryWrapper.eq(BaseNursePatient::getPatientId, patientInfo.getId())
                .orderByDesc(BaseNursePatient::getId)
                .last("limit 1");
        BaseNursePatient baseNursePatient = baseNursePatientDao.selectOne(lambdaQueryWrapper);
        Integer nurseId = baseNursePatient.getNurseId();
        patientInfoDto.setNurseId(nurseId);
        //获取护士信息

        BaseNurseInfo baseNurseInfo = nurseInfoDao.selectById(nurseId);
        BeanUtil.copyProperties(baseNurseInfo, patientInfoDto);
        baseUserInfo = userInfoDao.selectById(baseNurseInfo.getUserId());
        patientInfoDto.setNurseName(baseUserInfo.getUserName());
        patientInfoDto.setNursePhone(baseUserInfo.getPhoneNumber());


        //获取医院信息
        Integer hospitalId = baseUserInfo.getHospitalId();
        MedicalAuthorizedHospital baseAuthorizedHospital = hospitalDao.selectById(hospitalId);
        BeanUtil.copyProperties(baseAuthorizedHospital, patientInfoDto);
        patientInfoDto.setHospitalName(baseAuthorizedHospital.getName());


        // 随访表状态没有添加
        patientInfoDto.setRecordStatus(recordFollowUpService.isCompelectRecored(baseNurseInfo.getUserId(), patientId));


        //判断是否有家属，有就进行家属表查询获取所有的家属并存入返回对象
        //获取对应患者的所有绑定家属
        LambdaQueryWrapper<BaseDependentsInfo> lambdaQueryWrapper1 = new LambdaQueryWrapper<>();
        lambdaQueryWrapper1.eq(BaseDependentsInfo::getPatientId, patientInfo.getId());
        List<BaseDependentsInfo> baseDependentsInfos = dependentsInfoDao.selectList(lambdaQueryWrapper1);
        List<PatientInfoDto.dependentsDto> dependentsDtos = new ArrayList<>();
        for (BaseDependentsInfo baseDependentsInfo : baseDependentsInfos) {
            PatientInfoDto.dependentsDto dependentsDto = new PatientInfoDto.dependentsDto();
            BeanUtil.copyProperties(baseDependentsInfo, dependentsDto);
            //获取家属id
            dependentsDtos.add(dependentsDto);
        }
        patientInfoDto.setDependents(dependentsDtos);
        return patientInfoDto;
    }

    /**
     * 获取患者修改前信息
     *
     * @return
     */
    @Override
    public BasePatientInfoDto getBaseUserInfo() {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BizAssertUtils.isTrue(userDto.getRole().equals("005000"), "操作越权");
        Integer patientId = userDto.getId();

        if (patientId == null) {
            BizAssertUtils.isNull(false, "用户不存在");
        }
        BasePatientInfo patientInfo = patientInfoDao.selectById(patientId);
        BasePatientInfoDto userInfoDto = new BasePatientInfoDto();
        BeanUtil.copyProperties(patientInfo, userInfoDto);
        //获取患者用户表信息
        BaseUserInfo baseUserInfo = userInfoDao.selectById(patientInfo.getUserId());
        BeanUtil.copyProperties(baseUserInfo, userInfoDto);
        userInfoDto.setPatientName(baseUserInfo.getUserName());
        return userInfoDto;
    }

    @Override
    public String getLink() {
        Integer patientId = ThreadLocalTokenContextHolder.getUserDto().getId();
        return patientInfoDao.getLink(patientId);
    }

    @Override
    @Transactional
    public void confirmEducation(ConfirmEducationDto confirmEducationDto) {
        //根据患者id查询患者信息
        BasePatientInfo basePatientInfo = patientInfoDao.queryPatientByUserId(confirmEducationDto.getPatientId());
        BizAssertUtils.notNull(basePatientInfo, "当前患者不存在");
        BizAssertUtils.isFalse(basePatientInfo.getIsEducation(), "该患者宣教已完成");
        //护士id
        Integer nurseId = ThreadLocalTokenContextHolder.getUserDto().getUserId();
        //生成默认的5次随访记
        boolean isSuccess = recordFollowUpService.createRecordByUserCreateTime(confirmEducationDto, nurseId);

        if (isSuccess){
            basePatientInfo.setIsEducation(true);
            this.updateById(basePatientInfo);
        }
    }

    @Override
    public Page<FollowUpPatientDto> queryPatientByPage(QueryByPageDto dto) {
        Page<FollowUpPatientDto> pageInfo = new Page<>(dto.getCurrentPage(), dto.getPageSize());

        return patientInfoDao.queryPatientByPage(pageInfo, dto);
    }

    @Override
    public ResultBase<List<PatientListDto>> queryByPage(PatientPageDto dto) {
        Page<PatientListDto> pageInfo = new Page<>(dto.getCurrentPage(),dto.getPageSize());
        pageInfo.setRecords(patientInfoDao.queryByPage(dto, pageInfo, ImangeMappingEnum.USER_HEAD.getCode()));
        return ResultBase.successData(pageInfo.getTotal(), pageInfo.getRecords());
    }

    @Override
    public List<PatientListDto> queryAll(PatientPageDto dto) {
        return patientInfoDao.queryByAll(dto);
    }

    @Override
    public PatientDetailDto queryById(Long id) {
//        BasePatientInfo entity = patientInfoDao.selectById(id);
        BasePatientInfo entity = patientInfoDao.selectOne(Wrappers.lambdaQuery(BasePatientInfo.class).eq(
           BasePatientInfo::getUserId, id)
        );
        PatientDetailDto result = new PatientDetailDto();
        BeanUtil.copyProperties(entity, result);
        BaseUserInfo baseUserInfo = userInfoDao.selectById(result.getUserId());
        if(baseUserInfo!=null) {
            result.setUserName(baseUserInfo.getUserName());
            result.setPhoneNumber(baseUserInfo.getPhoneNumber());
            result.setHospitalId(Long.parseLong(baseUserInfo.getHospitalId().toString()));
        }
        BaseNursePatient baseNursePatient = baseNursePatientDao.selectOne(Wrappers.lambdaQuery(BaseNursePatient.class)
                .eq(BaseNursePatient::getPatientId, entity.getUserId()));
        if (baseNursePatient != null){
            result.setNurseId(baseNursePatient.getNurseId());
            BaseNurseInfo baseNurseInfo = nurseInfoDao.selectOne(Wrappers.lambdaQuery(BaseNurseInfo.class).eq(BaseNurseInfo::getUserId, baseNursePatient.getNurseId()));
            result.setNurseName(baseNurseInfo.getNurseName());
        }
        MedicalAuthorizedHospital hospital = hospitalDao.selectById(baseUserInfo.getHospitalId());
        if(hospital!=null){
            result.setHospitalName(hospital.getName());
        }
        LambdaQueryWrapper<ImageResource> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(ImageResource::getSourceId, entity.getUserId())
                .eq(ImageResource::getImageType, ImangeMappingEnum.USER_HEAD.getCode());
        ImageResource imageResource = imageResourceDao.selectOne(lambdaQueryWrapper);
        if(imageResource!=null) result.setHeadUrl(imageResource.getFileUrl());
        if(StringUtils.isNotEmpty(result.getEthnicGroup())){
            List<DataDictionary> dictList = dataDictionaryDao.queryDictionarysByTypeCode(DataDictionaryTypeEnum.TYPE_OF_ETHNIC.getCode());
            DataDictionary dataDictionary = dictList.stream().filter(i->i.getCode().equalsIgnoreCase(result.getEthnicGroup())).findFirst().get();
            result.setEthnicGroupName(dataDictionary.getDesc());
        }
        if(StringUtils.isNotEmpty(result.getSelfCareLevel())){
            List<DataDictionary> dictList = dataDictionaryDao.queryDictionarysByTypeCode(DataDictionaryTypeEnum.TYPE_OF_CARE_LEVEL.getCode());
            DataDictionary dataDictionary = dictList.stream().filter(i->i.getCode().equalsIgnoreCase(result.getSelfCareLevel())).findFirst().get();
            result.setSelfCareLevelName(dataDictionary.getDesc());
        }
        if(StringUtils.isNotEmpty(result.getInsuranceType())){
            List<DataDictionary> dictList = dataDictionaryDao.queryDictionarysByTypeCode(DataDictionaryTypeEnum.TYPE_OF_INSURANCE.getCode());
            DataDictionary dataDictionary = dictList.stream().filter(i->i.getCode().equalsIgnoreCase(result.getInsuranceType())).findFirst().get();
            result.setInsuranceTypeName(dataDictionary.getDesc());
        }
        if(StringUtils.isNotEmpty(result.getAnnualIncome())){
            List<DataDictionary> dictList = dataDictionaryDao.queryDictionarysByTypeCode(DataDictionaryTypeEnum.TYPE_OF_ANNUAL_INCOME.getCode());
            DataDictionary dataDictionary = dictList.stream().filter(i->i.getCode().equalsIgnoreCase(result.getAnnualIncome())).findFirst().get();
            result.setAnnualIncomeName(dataDictionary.getDesc());
        }
        return result;
    }

    @Transactional
    @Override
    public Boolean addOrUpdate(PatientAddOrUpdateDto dto) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BasePatientInfo basePatientInfo = new BasePatientInfo();
        BeanUtil.copyProperties(dto, basePatientInfo);
        BasePatientInfo temp = patientInfoDao.findByUserId(dto.getUserId());
        int ret = 0;
        if(temp==null){
            basePatientInfo.setCreateUserId(userDto.getUserId());
            basePatientInfo.setCreateTime(LocalDateTime.now());
            basePatientInfo.setLastUpdateId(userDto.getUserId());
            basePatientInfo.setLastUpdateTime(LocalDateTime.now());
            ret = patientInfoDao.insert(basePatientInfo);
            //插入二维码
            ImageUploadResultDto qrCode = getQrCode(dto.getUserId());
            imageResourceService.addOneImage(qrCode, dto.getUserId(), ImangeMappingEnum.PATIENT_QRCODE.getCode());
        } else{
            basePatientInfo.setId(temp.getId());
            basePatientInfo.setLastUpdateId(userDto.getUserId());
            basePatientInfo.setLastUpdateTime(LocalDateTime.now());
            ret = patientInfoDao.updateById(basePatientInfo);
        }
        return ret>0;
    }

    @Transactional
    @Override
    public Boolean removeOne(Long id) {
        return this.removeById(id);
    }

    @Override
    public Boolean removeBatch(List<Long> ids) {
        return patientInfoDao.deleteBatchIds(ids)>0;
    }
}
