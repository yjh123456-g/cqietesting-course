package com.example.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.dto.TreeNode;
import com.example.dto.base.ResultBase;
import com.example.dto.hospitalDto.*;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadUserDto;
import com.example.mapper.MedicalAuthorizedHospitalDao;
import com.example.pojo.MedicalAuthorizedHospital;
import com.example.service.MedicalAuthorizedHospitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 授权医院 服务实现类
 * </p>
 *
 * @author cyl
 * @since 2023年03月15日
 */
@Service
public class MedicalAuthorizedHospitalServiceImpl extends ServiceImpl<MedicalAuthorizedHospitalDao, MedicalAuthorizedHospital> implements MedicalAuthorizedHospitalService {


    @Autowired
    MedicalAuthorizedHospitalDao medicalAuthorizedHospitalDao;

    @Override
    public void addAuthorizedHospital(HospitalAddDto addDto, ThreadUserDto userDto) {

        MedicalAuthorizedHospital medicalAuthorizedHospital = new MedicalAuthorizedHospital();
        //根据其父级医院id判断给该医院几级权限
        MedicalAuthorizedHospital hospital = medicalAuthorizedHospitalDao.selectById(userDto.getHospitalId());
        BizAssertUtils.notNull(hospital, "当前登录用户所属医院不存在");
        Integer authorized = hospital.getAuthorized();
        //校验医院名称是否重复
        MedicalAuthorizedHospital byHospitalName = medicalAuthorizedHospitalDao.findByHospitalName(addDto.getName());
        BizAssertUtils.isNull(byHospitalName, "医院名称重复");
        //创建code标识
        //根据父级id查询到数据库中该级的最大code
        String maxCode = medicalAuthorizedHospitalDao.findMaxCodeByParentId(hospital.getId());
        if (maxCode == null || maxCode.equals("")) {
            //该级第一条数据
            medicalAuthorizedHospital.setCode(hospital.getCode() + "-001");
        } else {
            String[] split = maxCode.split("-");
            int i = Integer.parseInt(split[split.length - 1]) + 1;
            split[split.length - 1] = i + 1 + "";
            medicalAuthorizedHospital.setCode(String.join("-", split));
        }
        medicalAuthorizedHospital.setAuthorized(authorized + 1);
        medicalAuthorizedHospital.setParentId(hospital.getId());
        medicalAuthorizedHospital.setAuthorizedPerson(userDto.getUserName());
        medicalAuthorizedHospital.setCreateUserId(userDto.getUserId());
        medicalAuthorizedHospital.setStatus(true);

        medicalAuthorizedHospital.setAuthorizedBeginTime(addDto.getAuthorizedBeginTime());
        medicalAuthorizedHospital.setAuthorizedEndTime(addDto.getAuthorizedEndTime());
        medicalAuthorizedHospital.setAddress(addDto.getAddress());
        medicalAuthorizedHospital.setLink(addDto.getLink());
        medicalAuthorizedHospital.setLogoUrl(addDto.getLogoUrl());
        medicalAuthorizedHospital.setName(addDto.getName());
        medicalAuthorizedHospital.setPhoneNumber(addDto.getPhoneNumber());

        this.save(medicalAuthorizedHospital);
    }

    @Override
    public void updateAuthorizedHospital(Integer id, ThreadUserDto userDto) {
        //禁用的医院
        MedicalAuthorizedHospital deleteHospital = medicalAuthorizedHospitalDao.selectById(id);
        BizAssertUtils.notNull(deleteHospital, "该授权医院不存在");
        //当前登录用户的医院
        MedicalAuthorizedHospital hospital = medicalAuthorizedHospitalDao.selectById(userDto.getHospitalId());
        BizAssertUtils.notNull(hospital, "当前登录用户所属医院不存在");
        String[] deleteSplit = deleteHospital.getCode().split("-");
        String[] split = hospital.getCode().split("-");
        for (int i = 0; i < split.length; i++) {
            BizAssertUtils.isTrue(split[i].equals(deleteSplit[i]), "当前登录用户不属于该医院的上级医院");
        }
        medicalAuthorizedHospitalDao.updateStatus(deleteHospital.getId(), !deleteHospital.getStatus());
    }

    @Override
    public ResultBase<List<MedicalAuthorizedHospitalDto>> queryByPage(MedicalAuthorizedHospitalPo dto) {
        Page<MedicalAuthorizedHospital> pageInfo = medicalAuthorizedHospitalDao.queryByPage(dto);
        List<MedicalAuthorizedHospitalDto> list = new ArrayList<>();
        if(pageInfo.getRecords()!=null)
            list = BeanUtil.copyToList(pageInfo.getRecords(), MedicalAuthorizedHospitalDto.class);
        Set<Long> pid = list.stream().map(MedicalAuthorizedHospitalDto::getParentId).collect(Collectors.toSet());
        List<MedicalAuthorizedHospital> pList = medicalAuthorizedHospitalDao.findParentInfo(pid);
        list.stream().forEach(item->{
            Optional<MedicalAuthorizedHospital> optional = pList.stream().filter(i -> i.getId().equals(item.getParentId())).findFirst();
            if (optional.isPresent()) {
                item.setParentName(optional.get().getName());
            }
        });
        return ResultBase.successData(pageInfo.getTotal(), list);
    }

    @Override
    public MedicalAuthorizedHospitalDto queryById(Long id) {
        MedicalAuthorizedHospital temp = medicalAuthorizedHospitalDao.selectById(id);
        MedicalAuthorizedHospitalDto medicalAuthorizedHospitalDto = new MedicalAuthorizedHospitalDto();
        BeanUtil.copyProperties(temp, medicalAuthorizedHospitalDto);
        MedicalAuthorizedHospital parentEntity = medicalAuthorizedHospitalDao.selectById(temp.getParentId());
        medicalAuthorizedHospitalDto.setParentName(parentEntity!=null?parentEntity.getName():"");
        return medicalAuthorizedHospitalDto;
    }

    @Override
    public List<MedicalAuthorizedHospitalDto> queryAll(MedicalAuthorizedHospitalPo dto) {
        List<MedicalAuthorizedHospital> temp = medicalAuthorizedHospitalDao.queryByAll(dto);
        return BeanUtil.copyToList(temp, MedicalAuthorizedHospitalDto.class);
    }

    @Override
    public Boolean addOrUpdate(HospitalBaseDto hospitalBaseDto, ThreadUserDto userDto) {
        MedicalAuthorizedHospital medicalAuthorizedHospital = new MedicalAuthorizedHospital();
        BeanUtil.copyProperties(hospitalBaseDto, medicalAuthorizedHospital);

        MedicalAuthorizedHospital hospital = medicalAuthorizedHospitalDao.selectById(userDto.getHospitalId());
        //BizAssertUtils.notNull(hospital, "当前登录用户所属医院不存在");
        medicalAuthorizedHospital.setUpdateUserId(userDto.getId());
        medicalAuthorizedHospital.setUpdateTime(LocalDateTime.now());
        if(hospitalBaseDto.getId()==null){
            //校验医院名称是否重复
            MedicalAuthorizedHospital byHospitalName = medicalAuthorizedHospitalDao.findByHospitalName(hospitalBaseDto.getName());
            BizAssertUtils.isNull(byHospitalName, "医院名称重复");

            medicalAuthorizedHospital.setStatus(true);
            medicalAuthorizedHospital.setCreateUserId(userDto.getId());
            medicalAuthorizedHospital.setCreateTime(LocalDateTime.now());
            //创建code标识
            //根据父级id查询到数据库中该级的最大code
            String maxCode = medicalAuthorizedHospitalDao.findMaxCodeByParentId(hospital!=null?hospital.getId():0);
            if (maxCode == null || maxCode.equals("")) {
                //该级第一条数据
                medicalAuthorizedHospital.setCode(hospital!=null?hospital.getCode():"000" + "-001");
            } else {
                String[] split = maxCode.split("-");
                int i = Integer.parseInt(split[split.length - 1]) + 1;
                split[split.length - 1] = i + 1 + "";
                medicalAuthorizedHospital.setCode(String.join("-", split));
            }
            medicalAuthorizedHospital.setAuthorized(hospital!=null?(hospital.getAuthorized() + 1):1);
            medicalAuthorizedHospital.setAuthorizedPerson(userDto.getUserName());
        }
        return this.saveOrUpdate(medicalAuthorizedHospital);
    }

    @Override
    public Boolean removeOne(Long id) {
        return this.removeById(id);
    }

    @Override
    public Boolean removeBatch(List<Long> ids) {
        return medicalAuthorizedHospitalDao.deleteBatchIds(ids)>0;
    }

    @Override
    public Integer updateStatus(Long id, ThreadUserDto userDto) {
        //禁用的医院
        MedicalAuthorizedHospital deleteHospital = medicalAuthorizedHospitalDao.selectById(id);
        BizAssertUtils.notNull(deleteHospital, "该授权医院不存在");
        //当前登录用户的医院
        MedicalAuthorizedHospital hospital = medicalAuthorizedHospitalDao.selectById(userDto.getHospitalId());
        BizAssertUtils.notNull(hospital, "当前登录用户所属医院不存在");

        String[] deleteSplit = deleteHospital.getCode().split("-");
        String[] split = hospital.getCode().split("-");
        for (int i = 0; i < split.length; i++) {
            BizAssertUtils.isTrue(split[i].equals(deleteSplit[i]), "当前登录用户不属于该医院的上级医院");
        }
        return medicalAuthorizedHospitalDao.updateStatus(deleteHospital.getId(), !deleteHospital.getStatus());
    }

    @Override
    public List<TreeNode> getOptions() {
        //List<MedicalAuthorizedHospital> lst = medicalAuthorizedHospitalDao.findAllName();
        //左递归处理

        return null;
    }

    @Override
    public List<HospitalDropdownDto> getDropdownList() {
        return medicalAuthorizedHospitalDao.findAllName();
    }


}
