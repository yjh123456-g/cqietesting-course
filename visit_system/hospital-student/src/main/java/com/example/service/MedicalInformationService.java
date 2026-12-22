package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.base.ResultBase;
import com.example.dto.medicalInfoDto.OperationInfo;
import com.example.dto.medicalInfoDto.OperationInfoResultDto;
import com.example.dto.medicalInfoDto.UpdateOperationInfo;
import com.example.pojo.MedicalInformation;

/**
 * <p>
 * 医疗信息表 服务类
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
public interface MedicalInformationService extends IService<MedicalInformation> {
    /**
     * 获取手术信息
     *
     * @return
     */
    OperationInfoResultDto getOperationInfo(Integer patientId);

    /**
     * 录入手术信息
     *
     * @param OperationInfo
     * @return
     */
    ResultBase<Void> inputMedicalInfoDto(OperationInfo OperationInfo, Integer nurseId);

    ResultBase<Void> updateMedicalInfo(UpdateOperationInfo info, Integer userId);
}
