package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.DataDictionaryTypeEnum;
import com.example.dto.base.ResultBase;
import com.example.dto.medicalInfoDto.OperationInfo;
import com.example.dto.medicalInfoDto.OperationInfoResultDto;
import com.example.dto.medicalInfoDto.UpdateOperationInfo;
import com.example.exception.BizAssertUtils;
import com.example.mapper.*;
import com.example.pojo.BasePatientInfo;
import com.example.pojo.BaseUserInfo;
import com.example.pojo.DataDictionary;
import com.example.pojo.MedicalInformation;
import com.example.service.DataDictionaryService;
import com.example.service.MedicalInformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 医疗信息表 服务实现类
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Service
public class MedicalInformationServiceImpl extends ServiceImpl<MedicalInformationDao, MedicalInformation> implements MedicalInformationService {

    @Autowired
    private MedicalInformationDao informationDao;
    @Autowired
    private BaseUserInfoDao userInfoDao;

    @Autowired
    private DataDictionaryDao dataDictionaryDao;

    @Autowired
    private BasePatientInfoDao basePatientInfoDao;

    @Resource
    @Lazy
    private DataDictionaryService dataDictionaryService;

    @Override
    public OperationInfoResultDto getOperationInfo(Integer patientId) {
        //通过病人id查询手术信息，可能存在两次情况
        LambdaQueryWrapper<MedicalInformation> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MedicalInformation::getPatientId, patientId)
                //  假如有两次住院的情况
                .orderByDesc(MedicalInformation::getCreateTime)
                .last("limit 1");
        MedicalInformation medicalInformation = informationDao.selectOne(queryWrapper);
        BizAssertUtils.notNull(medicalInformation, "手术信息尚未录入");
        //查询患者名称
        BaseUserInfo baseUserInfo = userInfoDao.selectById(medicalInformation.getPatientId());
        //查询护士名称
        BaseUserInfo baseUserInfo1 = userInfoDao.selectById(medicalInformation.getNurseId());
        BizAssertUtils.notNull(baseUserInfo, "当前患者不存在");
        OperationInfoResultDto dto = new OperationInfoResultDto();
        dto.setId(medicalInformation.getId());
        dto.setPatientName(baseUserInfo.getUserName());
        dto.setNurseName(baseUserInfo1.getUserName());
        dto.setDiagnosticType(medicalInformation.getDiagnosticType());
        dto.setDiagnosticTypeValue(dataDictionaryService.getDesc(DataDictionaryTypeEnum.TYPE_OF_DIAGNOSTIC.getCode(),
                medicalInformation.getDiagnosticType()));
        dto.setOperationType(medicalInformation.getOperationType());
        dto.setOperationTypeValue(dataDictionaryService.getDesc(DataDictionaryTypeEnum.SURGICAL_PROCEDURE.getCode(),
                medicalInformation.getOperationType()));
        dto.setOstomyType(medicalInformation.getOstomyType());
        dto.setOstomyTypeValue(dataDictionaryService.getDesc(DataDictionaryTypeEnum.TYPE_OF_STOMA.getCode(),
                medicalInformation.getOstomyType()));
        dto.setOperationTime(medicalInformation.getOperationTime());
        dto.setLeaveTime(medicalInformation.getLeaveTime());
        dto.setIntoTime(medicalInformation.getIntoTime());
        dto.setOperationName(medicalInformation.getOperationName());
        dto.setAttendingDoctor(medicalInformation.getAttendingDoctor());
        dto.setPatientId(patientId);
        return dto;
    }

    @Override
    public ResultBase<Void> inputMedicalInfoDto(OperationInfo operationInfo, Integer nurseId) {
        //BasePatientInfo basePatientInfo = basePatientInfoDao.queryPatientByUserId(operationInfo.getPatientId());
        //BizAssertUtils.isTrue(basePatientInfo.getIsEducation(),"该患者未宣教不能录入手术信息");
        //根据枚举类查询出对应的枚举信息
        List<DataDictionary> enum1 = dataDictionaryDao.queryDictionarysByTypeCodeAndValid(DataDictionaryTypeEnum.TYPE_OF_DIAGNOSTIC.getCode());//术后诊断
        BizAssertUtils.notEmpty(enum1, "暂无诊断类型");
        BizAssertUtils.notEmpty(enum1.stream().filter(x -> x.getCode().equals(operationInfo.getDiagnosticType())).collect(Collectors.toList()), "传入的诊断类型错误");

        List<DataDictionary> enum2 = dataDictionaryDao.queryDictionarysByTypeCodeAndValid(DataDictionaryTypeEnum.SURGICAL_PROCEDURE.getCode());//手术术式
        BizAssertUtils.notEmpty(enum2, "暂无手术术式");
        BizAssertUtils.notEmpty(enum2.stream().filter(x -> x.getCode().equals(operationInfo.getOperationType())).collect(Collectors.toList()), "传入的手术术式错误");

        List<DataDictionary> enum3 = dataDictionaryDao.queryDictionarysByTypeCodeAndValid(DataDictionaryTypeEnum.TYPE_OF_STOMA.getCode());//造口类型
        BizAssertUtils.notEmpty(enum3, "暂无造口类型");
        BizAssertUtils.notEmpty(enum3.stream().filter(x -> x.getCode().equals(operationInfo.getOstomyType())).collect(Collectors.toList()), "传入的造口类型错误");
        MedicalInformation medicalInformation = new MedicalInformation();
        medicalInformation.setPatientId(operationInfo.getPatientId());
        medicalInformation.setDiagnosticType(operationInfo.getDiagnosticType());
        medicalInformation.setOperationType(operationInfo.getOperationType());
        medicalInformation.setOstomyType(operationInfo.getOstomyType());
        medicalInformation.setOperationTime(operationInfo.getOperationTime());
        medicalInformation.setLeaveTime(operationInfo.getLeaveTime());
        medicalInformation.setIntoTime(operationInfo.getIntoTime());
        medicalInformation.setOperationName(operationInfo.getOperationName());
        medicalInformation.setAttendingDoctor(operationInfo.getAttendingDoctor());
        medicalInformation.setNurseId(nurseId);
        boolean save = this.save(medicalInformation);
        if (save) {
            return ResultBase.success();
        } else {
            return ResultBase.fail();
        }
    }

    @Override
    public ResultBase<Void> updateMedicalInfo(UpdateOperationInfo info, Integer userId) {
        //根据枚举类查询出对应的枚举信息
        List<DataDictionary> enum1 = dataDictionaryDao.queryDictionarysByTypeCodeAndValid(DataDictionaryTypeEnum.TYPE_OF_DIAGNOSTIC.getCode());//术后诊断
        BizAssertUtils.notEmpty(enum1, "暂无诊断类型");
        BizAssertUtils.notEmpty(enum1.stream().filter(x -> x.getCode().equals(info.getDiagnosticType())).collect(Collectors.toList()), "传入的诊断类型错误");
        List<DataDictionary> enum2 = dataDictionaryDao.queryDictionarysByTypeCodeAndValid(DataDictionaryTypeEnum.SURGICAL_PROCEDURE.getCode());//手术术式
        BizAssertUtils.notEmpty(enum2, "暂无手术术式");
        BizAssertUtils.notEmpty(enum2.stream().filter(x -> x.getCode().equals(info.getOperationType())).collect(Collectors.toList()), "传入的诊断类型错误");
        List<DataDictionary> enum3 = dataDictionaryDao.queryDictionarysByTypeCodeAndValid(DataDictionaryTypeEnum.TYPE_OF_STOMA.getCode());//造口类型
        BizAssertUtils.notEmpty(enum3, "暂无造口类型");
        BizAssertUtils.notEmpty(enum3.stream().filter(x -> x.getCode().equals(info.getOstomyType())).collect(Collectors.toList()), "传入的造口类型错误");
        //根据手术id查询手术信息
        MedicalInformation byId = this.getById(info.getId());
        BizAssertUtils.notNull(byId, "手术信息获取错误");
        byId.setDiagnosticType(info.getDiagnosticType());
        byId.setOperationType(info.getOperationType());
        byId.setOstomyType(info.getOstomyType());
        byId.setOperationTime(info.getOperationTime());
        byId.setLeaveTime(info.getLeaveTime());
        byId.setIntoTime(info.getIntoTime());
        byId.setOperationName(info.getOperationName());
        byId.setAttendingDoctor(info.getAttendingDoctor());
        boolean b = this.updateById(byId);
        if (b) {
            return ResultBase.success();
        } else {
            return ResultBase.fail();
        }
    }
}
