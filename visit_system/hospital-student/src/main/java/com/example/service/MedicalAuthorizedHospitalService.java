package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.TreeNode;
import com.example.dto.base.ResultBase;
import com.example.dto.hospitalDto.*;
import com.example.jwt.ThreadUserDto;
import com.example.pojo.MedicalAuthorizedHospital;

import java.util.List;

/**
 * <p>
 * 授权医院 服务类
 * </p>
 *
 * @author cyl
 * @since 2023年03月15日
 */
public interface MedicalAuthorizedHospitalService extends IService<MedicalAuthorizedHospital> {
    /**
     * 新增授权医院
     *
     * @param addDto
     * @param userDto
     */
    void addAuthorizedHospital(HospitalAddDto addDto, ThreadUserDto userDto);

    /**
     * 禁用/启用授权医院
     *
     * @param id
     * @param userDto
     */
    void updateAuthorizedHospital(Integer id, ThreadUserDto userDto);

    /**
     * 分页+条件查询
     * @param dto
     * @return
     */
    ResultBase<List<MedicalAuthorizedHospitalDto>> queryByPage(MedicalAuthorizedHospitalPo dto);

    /**
     * 根据id查询
     */
    MedicalAuthorizedHospitalDto queryById(Long id);

    List<MedicalAuthorizedHospitalDto> queryAll(MedicalAuthorizedHospitalPo dto);
    /**
     * 新增授权医院
     *
     * @param hospitalBaseDto
     * @param userDto
     */
    Boolean addOrUpdate(HospitalBaseDto hospitalBaseDto, ThreadUserDto userDto);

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
     * 禁用/启用授权医院
     *
     * @param id
     * @param userDto
     */
    Integer updateStatus(Long id, ThreadUserDto userDto);

    List<TreeNode> getOptions();

    List<HospitalDropdownDto> getDropdownList();
}
