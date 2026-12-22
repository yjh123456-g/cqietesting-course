package com.example.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.dto.base.ResultBase;
import com.example.dto.baseNurseDto.BaseInfoDto;
import com.example.dto.dedicalDepartmentDto.DepartmentAddUpdateDto;
import com.example.dto.dedicalDepartmentDto.DepartmentPageDto;
import com.example.dto.dedicalDepartmentDto.DepartmentResultDto;
import com.example.dto.hospitalDto.HospitalDropdownDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.mapper.BaseNurseInfoDao;
import com.example.mapper.MedicalAuthorizedHospitalDao;
import com.example.mapper.MedicalDepartmentDao;
import com.example.pojo.BaseNurseInfo;
import com.example.pojo.MedicalAuthorizedHospital;
import com.example.pojo.MedicalDepartment;
import com.example.service.MedicalDepartmentService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.validation.constraints.NotNull;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 医院科室表 服务实现类
 * </p>
 *
 * @author cyl
 * @since 2023年03月15日
 */
@Service
public class MedicalDepartmentServiceImpl extends ServiceImpl<MedicalDepartmentDao, MedicalDepartment> implements MedicalDepartmentService {

    @Autowired
    MedicalAuthorizedHospitalDao medicalAuthorizedHospitalDao;

    @Autowired
    MedicalDepartmentDao medicalDepartmentDao;

    @Autowired
    BaseNurseInfoDao baseNurseInfoDao;



    @Override
    public void addDepartment(DepartmentAddUpdateDto dto, Integer hospitalId) {
        //校验医院状态是否为启用
        MedicalAuthorizedHospital byIdAndIsValid = medicalAuthorizedHospitalDao.findByIdAndIsValid(hospitalId);
        BizAssertUtils.notNull(byIdAndIsValid, "当前用户所在医院已经被停用或不存在");
        //校验科室名称是否重复
        MedicalDepartment byNameAndHospitalId = medicalDepartmentDao.findByNameAndHospitalId(dto.getName(), hospitalId);
        BizAssertUtils.isNull(byNameAndHospitalId, "该科室名称重复");
        //校验科室长是否重复
        MedicalDepartment byNurseIdAndHospitalId = medicalDepartmentDao.findByNurseIdAndHospitalId(dto.getNurseId(), hospitalId);
        BizAssertUtils.isNull(byNurseIdAndHospitalId, "一个护士长只能担任一个科室的负责人");

        MedicalDepartment department = new MedicalDepartment();
        department.setHospitalId(hospitalId);
        department.setName(dto.getName());
        department.setNurseId(dto.getNurseId());//todo 护士长
        this.save(department);
    }

    @Override
    public void deleteDepartment(Integer id, Integer hospitalId) {
        //校验医院状态是否为启用
        MedicalAuthorizedHospital byIdAndIsValid = medicalAuthorizedHospitalDao.findByIdAndIsValid(hospitalId);
        BizAssertUtils.notNull(byIdAndIsValid, "当前用户所在医院已经被停用或不存在");
        //校验当前登录用户是否属于该医院
        MedicalDepartment department = medicalDepartmentDao.selectById(id);
        BizAssertUtils.isTrue(department.getHospitalId() == hospitalId, "数据越权");
        //校验该科室下是否有护士
        List<BaseNurseInfo> byDepartmentId = baseNurseInfoDao.findByDepartmentId(Long.parseLong(department.getId().toString()));
        BizAssertUtils.isEmpty(byDepartmentId, "该科室下存在护士，不能删除科室");

        this.removeById(id);
    }

    @Override
    public void updateDepartment(DepartmentAddUpdateDto dto, Integer hospitalId) {
        MedicalDepartment department = medicalDepartmentDao.selectById(dto.getId());
        BizAssertUtils.notNull(department, "该数据不存在");
        //校验医院状态是否为启用
        MedicalAuthorizedHospital byIdAndIsValid = medicalAuthorizedHospitalDao.findByIdAndIsValid(hospitalId);
        BizAssertUtils.notNull(byIdAndIsValid, "当前用户所在医院已经被停用或不存在");
        //校验科室名称是否重复
        MedicalDepartment byNameAndHospitalId = medicalDepartmentDao.findByNameAndHospitalId(dto.getName(), hospitalId);
        if (Objects.nonNull(byNameAndHospitalId)) {
            BizAssertUtils.isTrue(byNameAndHospitalId.getId() == dto.getId(), "该科室名称重复");
        }
        //校验科室长是否重复
        MedicalDepartment byNurseIdAndHospitalId = medicalDepartmentDao.findByNurseIdAndHospitalId(dto.getNurseId(), hospitalId);
        if (Objects.nonNull(byNurseIdAndHospitalId)) {
            BizAssertUtils.isTrue(byNameAndHospitalId.getId() == dto.getId(), "一个护士长只能担任一个科室的负责人");
        }
        department.setNurseId(dto.getNurseId());
        department.setName(dto.getName());
        this.updateById(department);

    }

    @Override
    public Page<DepartmentResultDto> findDepartmentByPage(DepartmentPageDto dto) {
        //查询医院名称
        MedicalAuthorizedHospital byIdAndIsValid = medicalAuthorizedHospitalDao.findByIdAndIsValid(dto.getHospitalId());
        BizAssertUtils.notNull(byIdAndIsValid, "当前用户所在医院已经被停用或不存在");
        Page<MedicalDepartment> departmentByPage = medicalDepartmentDao.findDepartmentByPage(dto);
        Page<DepartmentResultDto> dtoPage = new Page<>();
        BeanUtils.copyProperties(departmentByPage, dtoPage, "records");

        List<DepartmentResultDto> dtoList = new ArrayList<>();
        if (departmentByPage.getRecords() != null) {
            dtoList = departmentByPage.getRecords().stream().map(item ->
                            getDepartmentResultDto(item, byIdAndIsValid))
                    .collect(Collectors.toList());
        }
        dtoPage.setRecords(dtoList);
        return dtoPage;
    }

    @Override
    public DepartmentResultDto findDepartment(Integer id) {
        MedicalDepartment byId = this.getById(id);
        BizAssertUtils.notNull(byId, "该数据不存在");
        MedicalAuthorizedHospital hospital = medicalAuthorizedHospitalDao.selectById(byId.getHospitalId());
        BizAssertUtils.notNull(hospital, "当前用户所在医院已经被停用或不存在");

        return getDepartmentResultDto(byId, hospital);
    }

    @NotNull
    private DepartmentResultDto getDepartmentResultDto(MedicalDepartment byId, MedicalAuthorizedHospital hospital) {
        DepartmentResultDto resultDto = new DepartmentResultDto();
        resultDto.setId(byId.getId());
        resultDto.setHospitalName(hospital.getName());
        resultDto.setName(byId.getName());
        resultDto.setHospitalId(byId.getHospitalId());
        resultDto.setNurseId(byId.getNurseId());
        return resultDto;
    }

    @Override
    public ResultBase<List<DepartmentResultDto>> queryByPage(DepartmentPageDto dto) {
        Page<DepartmentResultDto> pageInfo = new Page<>(dto.getCurrentPage(),dto.getPageSize());
        pageInfo.setRecords(medicalDepartmentDao.queryByPage(dto, pageInfo));
        return ResultBase.successData(pageInfo.getTotal(), pageInfo.getRecords());
    }

    @Override
    public DepartmentResultDto queryById(Long id) {
        MedicalDepartment entity = medicalDepartmentDao.selectById(id);
        DepartmentResultDto result = new DepartmentResultDto();
        BeanUtil.copyProperties(entity, result);
        MedicalAuthorizedHospital mah = medicalAuthorizedHospitalDao.selectById(entity.getHospitalId());
        if(mah!=null)
            result.setHospitalName(mah.getName());
        BaseInfoDto baseInfoDto = baseNurseInfoDao.findByIdAll(entity.getNurseId());
        if(baseInfoDto!=null)
            result.setNurseName(baseInfoDto.getName());
        return result;
    }

    @Override
    public List<DepartmentResultDto> queryAll(DepartmentPageDto dto) {
        return medicalDepartmentDao.queryByAll(dto);
    }

    @Override
    public Boolean addOrUpdate(DepartmentAddUpdateDto dto) {
        //校验医院状态是否为启用
        MedicalAuthorizedHospital byIdAndIsValid = medicalAuthorizedHospitalDao.findByIdAndIsValid(dto.getHospitalId());
        BizAssertUtils.notNull(byIdAndIsValid, "当前用户所在医院已经被停用或不存在");
        if(dto.getId()==null){
            //校验科室名称是否重复
            MedicalDepartment byNameAndHospitalId = medicalDepartmentDao.findByNameAndHospitalId(dto.getName(), dto.getHospitalId());
            BizAssertUtils.isNull(byNameAndHospitalId, "该科室名称重复");

            //校验科室长是否重复
            MedicalDepartment byNurseIdAndHospitalId = medicalDepartmentDao.findByNurseIdAndHospitalId(dto.getNurseId(), dto.getHospitalId());
            BizAssertUtils.isNull(byNurseIdAndHospitalId, "一个护士长只能担任一个科室的负责人");
        }

        MedicalDepartment department = new MedicalDepartment();
        BeanUtil.copyProperties(dto, department);
        return this.saveOrUpdate(department);
    }

    @Override
    public Boolean removeOne(Long id) {
        //校验该科室下是否有护士
        List<BaseNurseInfo> byDepartmentId = baseNurseInfoDao.findByDepartmentId(id);
        BizAssertUtils.isEmpty(byDepartmentId, "该科室下存在护士，不能删除科室");
        return this.removeById(id);
    }

    @Override
    public Boolean removeBatch(List<Long> ids) {
        //校验该科室下是否有护士
        List<BaseNurseInfo> byDepartmentId = baseNurseInfoDao.findByDepartmentIds(ids);
        BizAssertUtils.isEmpty(byDepartmentId, "科室下存在护士，不能删除科室");
        return medicalDepartmentDao.deleteBatchIds(ids)>0;
    }

    @Override
    public List<HospitalDropdownDto> getDropdownList(Long id) {
        return medicalDepartmentDao.findSimpleList(id);
    }

    @Override
    public List<MedicalDepartment> listByNurse() {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BaseNurseInfo baseNurseInfo = baseNurseInfoDao.selectOne(Wrappers.lambdaQuery(BaseNurseInfo.class)
                .eq(BaseNurseInfo::getUserId, userDto.getUserId()));
        MedicalDepartment medicalDepartment = getById(baseNurseInfo.getDepartmentId());
        return list(Wrappers.lambdaQuery(MedicalDepartment.class).eq(MedicalDepartment::getHospitalId, medicalDepartment.getHospitalId()));
    }
}
