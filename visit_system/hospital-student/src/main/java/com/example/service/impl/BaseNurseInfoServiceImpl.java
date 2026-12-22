package com.example.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.*;
import com.example.dto.base.PageResult;
import com.example.dto.base.ResultBase;
import com.example.dto.baseAdminDto.NurseListDto;
import com.example.dto.baseNurseDto.*;
import com.example.dto.imageRescourceDto.ImageUploadResultDto;
import com.example.enmu.RoleEnum;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.mapper.*;
import com.example.md5.PasswordUtil;
import com.example.pojo.*;
import com.example.service.BaseNurseInfoService;
import com.example.service.ImageResourceService;
import lombok.Data;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 护士表 服务实现类
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Service
@Data
public class BaseNurseInfoServiceImpl extends ServiceImpl<BaseNurseInfoDao, BaseNurseInfo> implements BaseNurseInfoService {
    @Autowired
    private BaseNurseInfoDao nurseInfoDao;
    @Autowired
    private BaseUserInfoDao userInfoDao;
    @Autowired
    private MedicalAuthorizedHospitalDao hospitalDao;
    @Autowired
    private MedicalDepartmentDao departmentDao;
    @Autowired
    private BasePatientInfoDao patientInfoDao;
    @Autowired
    private ImageResourceDao imageResourceDao;
    @Autowired
    private DataDictionaryDao dataDictionaryDao;

    @Autowired
    private ImageResourceService imageResourceService;

    /**
     * 解析二维码
     *
     * @param check 由md5生成的随机数
     * @return
     */
    @Override
    public QrCodeNurseInfoDto passQrCode(String check) {
        //校验check是否对应内部密钥是自己
        QrCodeDto qrCodeDto = null;
        try {
            qrCodeDto = JSON.parseObject(check, QrCodeDto.class);
        } catch (Exception e) {
            log.warn("外部扫描非本系统二维码");
            BizAssertUtils.notNull(null, "非护士二维码");
        }
        BizAssertUtils.isTrue(PasswordUtil.generate(SystemConstants.qrCodeMd5, SystemConstants.qrcodeSalt).equals(qrCodeDto.getMd5()), "非护士二维码");
        Integer userId = qrCodeDto.getNurseUserId();
        BaseUserInfo baseUserInfo = userInfoDao.selectById(userId);
        BizAssertUtils.notNull(baseUserInfo, "非护士二维码");
        LambdaQueryWrapper<BaseNurseInfo> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(BaseNurseInfo::getUserId, userId);
        BaseNurseInfo baseNurseInfo = nurseInfoDao.selectOne(lambdaQueryWrapper);
        MedicalAuthorizedHospital medicalAuthorizedHospital = hospitalDao.selectById(baseUserInfo.getHospitalId());
        QrCodeNurseInfoDto qrCodeNurseInfoDto = new QrCodeNurseInfoDto();
        qrCodeNurseInfoDto.setNurseName(baseUserInfo.getUserName());
        qrCodeNurseInfoDto.setHospitalId(baseUserInfo.getHospitalId());
        qrCodeNurseInfoDto.setId(baseNurseInfo.getId());
        qrCodeNurseInfoDto.setHospitalName(medicalAuthorizedHospital.getName());
        return qrCodeNurseInfoDto;
    }

    /**
     * 获取护士信息
     *
     * @return
     */
    @Override
    public ResultBase<BaseInfoDto> getInfo() {
        BizAssertUtils.isTrue(ThreadLocalTokenContextHolder.getUserDto().getRole().equals("005222"), "不能获取护士信息");
        Integer nurseId = ThreadLocalTokenContextHolder.getUserDto().getId();
        BaseNurseInfo baseNurseInfo = nurseInfoDao.selectById(nurseId);
        BaseUserInfo baseUserInfo = userInfoDao.selectById(baseNurseInfo.getUserId());
        BaseInfoDto baseInfoDto = new BaseInfoDto();
        BeanUtil.copyProperties(baseUserInfo, baseInfoDto);
        BeanUtil.copyProperties(baseNurseInfo, baseInfoDto);
        baseInfoDto.setName(baseUserInfo.getUserName());
        baseInfoDto.setUserId(ThreadLocalTokenContextHolder.getUserDto().getUserId());
        ImageResource oneImage = imageResourceService.findOneImage(baseUserInfo.getId(), "009001");
        //String baseUrl = "http://" + HOST_ADDRESS + ":" + PORT + "/";
        if (Objects.nonNull(oneImage))
            baseInfoDto.setHeadUrl(oneImage.getFileUrl());
        return ResultBase.successData(baseInfoDto);
    }

    /**
     * 查询患者
     *
     * @param queryConditionDto
     * @return
     */
    @Transactional
    @Override
    public PageResult<QueryPatientListDto> queryPatient(QueryConditionDto queryConditionDto) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BizAssertUtils.isTrue(userDto.getRole().equals("005222"), "不能查询病人信息");
        /*
         * 1.判断身份是否位护士长
         * 2.如果是则查询部门下的全部护士
         * 3.在查询护士下的所有患者
         * 4.不是则直接查询护士下的所有患者
         */
        BaseNurseInfo baseNurseInfo = nurseInfoDao.selectById(userDto.getId());
        MedicalDepartment baseDepartment = departmentDao.selectById(baseNurseInfo.getDepartmentId());
        //筛选条件
        LambdaQueryWrapper<BaseNurseInfo> lambdaQueryWrapper = Wrappers.lambdaQuery();

        //科室下的所有护士信息
        List<Integer> baseNurseInfos = new ArrayList<>();
        baseNurseInfos.add(userDto.getId());
        //判断是否为护士长
        if (baseDepartment != null && baseDepartment.getNurseId() == userDto.getId()) {
            lambdaQueryWrapper.eq(BaseNurseInfo::getDepartmentId, baseDepartment.getId());
            lambdaQueryWrapper.ne(BaseNurseInfo::getId, userDto.getId());
            List<BaseNurseInfo> baseNurseInfos1 = nurseInfoDao.selectList(lambdaQueryWrapper);
            for (BaseNurseInfo baseNurseInfo1 : baseNurseInfos1) {
                baseNurseInfos.add(baseNurseInfo1.getId());
            }
        }
        Page<QueryPatientListDto> page = new Page<>(queryConditionDto.getCurrent(), queryConditionDto.getPageSize());
        //查询患者信息
        Page<QueryPatientListDto> basePatientInfos = patientInfoDao.queryListByIds(baseNurseInfos, queryConditionDto, userDto.getHospitalId());
        return PageResult.from(basePatientInfos);
    }

    @Override
    public ImageUploadResultDto queryQrcode(Integer id) {
        ImageUploadResultDto imageUploadResultDto = new ImageUploadResultDto();
        BaseUserInfo baseUserInfo = userInfoDao.selectById(id);
        BizAssertUtils.notNull(baseUserInfo, "二维码不存在");
        ImageResource oneImage = imageResourceService.findOneImage(id, "009002");
        BizAssertUtils.notNull(oneImage, "二维码不存在");
        BeanUtil.copyProperties(oneImage, imageUploadResultDto);
        return imageUploadResultDto;
    }

    @Override
    public void preservationHead(ImageUploadResultDto dto, Integer userId, String imageType) {
        //判断是否已经存在头像
        List<ImageResource> images = imageResourceService.findImages(userId, imageType);
        if (CollectionUtils.isNotEmpty(images))
            imageResourceService.deleteImageBySourceIdAndType(userId, imageType);
        imageResourceService.addImages(Collections.singletonList(dto), userId, imageType);
    }

    @Value("${hostAddress}")
    String HOST_ADDRESS;
    @Value("${server.port}")
    String PORT;

    @Autowired
    private FileUtils fileUtils;

    /**
     * 生成护士二维码
     * 并直接存入云服务器中
     *
     * @return
     */
    @Override
    public ImageUploadResultDto getQrCode(Integer nurseUserId) {
        //生成随机数，校验二维码是否是系统生成
        BaseUserInfo baseUserInfo = userInfoDao.selectById(nurseUserId);
        QrCodeDto qrCodeDto = new QrCodeDto();
        String md5 = PasswordUtil.generate(SystemConstants.qrCodeMd5, SystemConstants.qrcodeSalt);
//        qrCodeDto.setMd5(md5);
        qrCodeDto.setNurseUserId(nurseUserId);
        qrCodeDto.setNurseName(baseUserInfo.getUserName());
        qrCodeDto.setHospitalId(baseUserInfo.getHospitalId());
        final String url = "https://cqhz.site/qrcode?hospitalId=##hid##&nurseName=##nname##&nurseUserId=##nid##";

        String content = null;
        try {
            content = url.replace("##hid##", ""+qrCodeDto.getHospitalId())
                    .replace("##nid##", ""+qrCodeDto.getNurseUserId())
                    .replace("##nname##", URLEncoder.encode(qrCodeDto.getNurseName(), "utf-8"));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        //二维码基本属性
        int qrWidth = 300; //二维码宽度
        int qrHeight = 300;//高度
        String formatName = "png";//二维码图片类型

        //文件名称
        String imgPath = "NurseQrCode" + UUID.randomUUID().toString().replaceAll("-", "") + ".png";
        //生成二维码，底部加上二维码附上护士名称等内（可扩展）
//        File file = QRCodeUtil.encode(content, qrWidth, qrHeight, formatName, imgPath, baseUserInfo.getUserName());//生成二维码
        File file = QRCodeUtil.encode(content, qrWidth, qrHeight, formatName, imgPath, null);//生成二维码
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
    public List<NurseDropdownDto> getDropdownList() {
        return nurseInfoDao.findAllName();
    }

    @Override
    public ResultBase<List<NurseListDto>> queryByPage(NursePageDto dto) {
        Page<NurseListDto> pageInfo = new Page<>(dto.getCurrentPage(),dto.getPageSize());
        pageInfo.setRecords(nurseInfoDao.queryByPage(dto, pageInfo, ImangeMappingEnum.USER_HEAD.getCode()));
        return ResultBase.successData(pageInfo.getTotal(), pageInfo.getRecords());
    }

    @Override
    public NurseResultDto queryById(Long userid) {
        BaseNurseInfo entity = nurseInfoDao.selectOne(Wrappers.lambdaQuery(BaseNurseInfo.class).eq(BaseNurseInfo::getUserId, userid));
        NurseResultDto result = new NurseResultDto();
        BeanUtil.copyProperties(entity, result);
        BaseUserInfo baseUserInfo = userInfoDao.selectById(result.getUserId());
        if(baseUserInfo!=null) {
            result.setUserName(baseUserInfo.getUserName());
            result.setPhoneNumber(baseUserInfo.getPhoneNumber());
            result.setHospitalId(baseUserInfo.getHospitalId());
            result.setStatus(baseUserInfo.getStatus());
        }
        MedicalAuthorizedHospital hospital = hospitalDao.selectById(baseUserInfo.getHospitalId());
        if(hospital!=null){
            result.setHospitalName(hospital.getName());
        }
        MedicalDepartment department = departmentDao.selectById(result.getDepartmentId());
        if(department!=null) result.setDepartmentName(department.getName());
        LambdaQueryWrapper<ImageResource> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(ImageResource::getSourceId, entity.getUserId())
                .eq(ImageResource::getImageType, ImangeMappingEnum.USER_HEAD.getCode());
        ImageResource imageResource = imageResourceDao.selectOne(lambdaQueryWrapper);
        //String baseUrl = "http://" + HOST_ADDRESS + ":" + PORT + "/";
        if(imageResource!=null) result.setHeadUrl(imageResource.getFileUrl());
        List<DataDictionary> list = dataDictionaryDao.queryDictionarysByTypeCodeAndValid(DataDictionaryTypeEnum.NURSE_POSITION.getCode());
        if(list!=null && list.size()>0) {
            Optional<DataDictionary> optional = list.stream().filter(i->i.getValid() && i.getCode().toUpperCase().equals(result.getPosition().toUpperCase())).findFirst();
            if(optional.isPresent())
                result.setPositionLabel(optional.get().getDesc());
        }
        return result;
    }

    @Override
    public List<NurseListDto> queryAll(NursePageDto dto) {
        return nurseInfoDao.queryByAll(dto);
    }

    @Transactional
    @Override
    public Boolean addOrUpdate(NurseInfoAddOrUpdateDto dto) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BaseNurseInfo baseNurseInfo = new BaseNurseInfo();
        BeanUtil.copyProperties(dto, baseNurseInfo);
        BaseNurseInfo temp = nurseInfoDao.findByUserId(dto.getUserId());
        int ret = 0;
        if(temp==null){
            baseNurseInfo.setCreateUserId(userDto.getUserId());
            baseNurseInfo.setCreateTime(LocalDateTime.now());
            baseNurseInfo.setUpdateUserId(userDto.getUserId());
            baseNurseInfo.setUpdateTime(LocalDateTime.now());
            //插入二维码
            ImageUploadResultDto qrCode = getQrCode(dto.getUserId());
            imageResourceService.addOneImage(qrCode, dto.getUserId(),ImangeMappingEnum.NURSE_QRCODE.getCode());
            ret = nurseInfoDao.insert(baseNurseInfo);
        } else{
            baseNurseInfo.setId(temp.getId());
            baseNurseInfo.setUpdateUserId(userDto.getUserId());
            baseNurseInfo.setUpdateTime(LocalDateTime.now());
            ret = nurseInfoDao.updateById(baseNurseInfo);
        }
        /*if(!StringUtils.isEmpty(dto.getHeadUrl())){
            LambdaQueryWrapper<ImageResource> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(ImageResource::getSourceId, baseNurseInfo.getUserId())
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
                imageResource.setSourceId(baseNurseInfo.getUserId());
                imageResource.setImageType(ImangeMappingEnum.USER_HEAD.getCode());
                imageResourceDao.insert(imageResource);
            }
        }*/
        return ret>0;
    }

    @Transactional
    @Override
    public Boolean removeOne(Long id) {
        /*BaseNurseInfo entity = nurseInfoDao.selectById(id);
        if(entity.getUserId()!=null) {
            userInfoDao.deleteById(entity.getUserId());
            LambdaQueryWrapper<ImageResource> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(ImageResource::getSourceId, entity.getUserId())
                    .eq(ImageResource::getImageType, ImangeMappingEnum.USER_HEAD.getCode());
            ImageResource imageResource = imageResourceDao.selectOne(lambdaQueryWrapper);
            if(imageResource!=null)
                imageResourceDao.deleteById(imageResource.getId());
        }*/

        return this.removeById(id);
    }

    @Override
    public Boolean removeBatch(List<Long> ids) {
        /*List<BaseNurseInfo> list = nurseInfoDao.selectBatchIds(ids);
        if(list!=null && list.size()>0){
            List<Integer> userList= list.stream().map(BaseNurseInfo::getUserId).collect(Collectors.toList());
            if(userList!=null && userList.size()>0){
                userInfoDao.deleteBatchIds(userList);
            }
            LambdaQueryWrapper<ImageResource> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.in(ImageResource::getSourceId, userList)
                    .eq(ImageResource::getImageType, ImangeMappingEnum.USER_HEAD.getCode());
            List<ImageResource> imageList = imageResourceDao.selectList(lambdaQueryWrapper);
            if(imageList!=null && imageList.size()>0)
                imageResourceDao.deleteBatchIds(imageList.stream().map(ImageResource::getId).collect(Collectors.toList()));
        }*/
        return nurseInfoDao.deleteBatchIds(ids)>0;
    }

    @Override
    public ImageUploadResultDto createQrcode(Integer id) {
        ImageUploadResultDto imageUploadResultDto = null;
        try {
            imageUploadResultDto = queryQrcode(id);
        }catch (Exception e){
            imageUploadResultDto = null;
        }

        if (imageUploadResultDto != null) return imageUploadResultDto;
        //插入二维码
        ImageUploadResultDto qrCode = getQrCode(id);
        imageResourceService.addOneImage(qrCode, id,ImangeMappingEnum.NURSE_QRCODE.getCode());
        return queryQrcode(id);
    }

}
