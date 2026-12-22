package com.example.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.base.ResultBase;
import com.example.dto.dedicalDepartmentDto.DepartmentAddUpdateDto;
import com.example.dto.dedicalDepartmentDto.DepartmentPageDto;
import com.example.dto.dedicalDepartmentDto.DepartmentResultDto;
import com.example.dto.hospitalDto.HospitalDropdownDto;
import com.example.pojo.MedicalDepartment;

import java.util.List;

/**
 * <p>
 * 医院科室表 服务类
 * </p>
 *
 * @author cyl
 * @since 2023年03月15日
 */
public interface MedicalDepartmentService extends IService<MedicalDepartment> {
    /**
     * 新增科室
     *
     * @param dto
     * @param hospitalId
     */
    void addDepartment(DepartmentAddUpdateDto dto, Integer hospitalId);

    /**
     * 删除科室
     *
     * @param id
     * @param hospitalId
     */
    void deleteDepartment(Integer id, Integer hospitalId);

    /**
     * 修改科室
     *
     * @param dto
     * @param hospitalId
     */
    void updateDepartment(DepartmentAddUpdateDto dto, Integer hospitalId);

    /**
     * 根据条件分页查询科室
     *
     * @param dto
     * @return
     */
    Page<DepartmentResultDto> findDepartmentByPage(DepartmentPageDto dto);

    /**
     * 根据科室id查询科室信息
     *
     * @param id
     * @return
     */
    DepartmentResultDto findDepartment(Integer id);

    /**
     * 分页+条件查询
     * @param dto
     * @return
     */
    ResultBase<List<DepartmentResultDto>> queryByPage(DepartmentPageDto dto);

    /**
     * 根据id查询
     */
    DepartmentResultDto queryById(Long id);

    List<DepartmentResultDto> queryAll(DepartmentPageDto dto);
    /**
     * 保存(新增或修改)
     *
     * @param hospitalBaseDto
     */
    Boolean addOrUpdate(DepartmentAddUpdateDto hospitalBaseDto);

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
    List<HospitalDropdownDto> getDropdownList(Long id);

    List<MedicalDepartment> listByNurse();
}
