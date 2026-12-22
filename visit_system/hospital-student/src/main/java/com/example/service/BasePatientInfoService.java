package com.example.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.base.ResultBase;
import com.example.dto.basePatientDto.*;
import com.example.dto.recordFollowUpDto.FollowUpPatientDto;
import com.example.pojo.BasePatientInfo;

import java.util.List;

/**
 * <p>
 * 患者表 服务类
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
public interface BasePatientInfoService extends IService<BasePatientInfo> {
    /**
     * 存储修改后信息
     * @param baseUserInfo
     * @return
     */
    Boolean UpdateUserInfo(BasePatientInfoDto baseUserInfo);

    /**
     * 获取患者二维码地址
     * @return
     */
    String getQrCode();

    /**
     * 扫描二维码返回信息
     * @param id
     * @return
     */
    BindingInfoDto getBingDingInfo(Integer id);


    /**
     * 获取患者信息
     * @param
     * @return
     */
    PatientInfoDto getUserInfoById();

    /**
     * 获取患者修改前信息
     * @param
     * @return 患者信息
     */
    BasePatientInfoDto getBaseUserInfo();

    /**
     * 获取医院预约链接
     * @param
     * @return 返回预约链接
     */
    String getLink();

    void confirmEducation(ConfirmEducationDto confirmEducationDto);

    Page<FollowUpPatientDto> queryPatientByPage(QueryByPageDto dto);

    /**
     * 分页+条件查询
     * @param dto
     * @return
     */
    ResultBase<List<PatientListDto>> queryByPage(PatientPageDto dto);

    List<PatientListDto> queryAll(PatientPageDto dto);

    /**
     * 根据id查询
     */
    PatientDetailDto queryById(Long id);
    /**
     * 保存(新增或修改)
     *
     * @param dto
     */
    Boolean addOrUpdate(PatientAddOrUpdateDto dto);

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
}
