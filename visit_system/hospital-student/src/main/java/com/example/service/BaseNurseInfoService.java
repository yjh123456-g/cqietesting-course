package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.base.ListResult;
import com.example.dto.base.PageResult;
import com.example.dto.base.ResultBase;
import com.example.dto.baseAdminDto.NurseListDto;
import com.example.dto.baseNurseDto.*;
import com.example.dto.imageRescourceDto.ImageUploadResultDto;
import com.example.pojo.BaseNurseInfo;

import java.util.List;

/**
 * <p>
 * 护士表 服务类
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
public interface BaseNurseInfoService extends IService<BaseNurseInfo> {

    /**
     * 解析二维码
     * @return
     */
    QrCodeNurseInfoDto passQrCode(String check);

    /**
     *
     * 获取护士二维码
     * @return
     */
    ImageUploadResultDto getQrCode(Integer nurseUserId);

    /**
     * 获取护士个人信息
     * @return
     */
    ResultBase<BaseInfoDto> getInfo();

    PageResult<QueryPatientListDto> queryPatient(QueryConditionDto queryConditionDto);

    ImageUploadResultDto queryQrcode(Integer id);

    void preservationHead(ImageUploadResultDto dto, Integer userId, String imageType);

    List<NurseDropdownDto> getDropdownList();

    /**
     * 分页+条件查询
     * @param dto
     * @return
     */
    ResultBase<List<NurseListDto>> queryByPage(NursePageDto dto);

    List<NurseListDto> queryAll(NursePageDto dto);

    /**
     * 根据id查询
     */
    NurseResultDto queryById(Long id);
    /**
     * 保存(新增或修改)
     *
     * @param hospitalBaseDto
     */
    Boolean addOrUpdate(NurseInfoAddOrUpdateDto hospitalBaseDto);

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

    ImageUploadResultDto createQrcode(Integer id);
}
