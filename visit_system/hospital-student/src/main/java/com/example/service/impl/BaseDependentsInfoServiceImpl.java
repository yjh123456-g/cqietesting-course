package com.example.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.ImangeMappingEnum;
import com.example.dto.base.ResultBase;
import com.example.dto.baseDependentDto.AddOrUpdateDependentDto;
import com.example.dto.baseDependentDto.QueryDependentByPageDto;
import com.example.dto.basePatientDto.PatientListDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.jwt.ThreadUserDto;
import com.example.mapper.BaseDependentsInfoDao;
import com.example.pojo.BaseDependentsInfo;
import com.example.service.BaseDependentsInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 家属表 服务实现类
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Service
public class BaseDependentsInfoServiceImpl extends ServiceImpl<BaseDependentsInfoDao, BaseDependentsInfo> implements BaseDependentsInfoService {

    @Autowired
    private BaseDependentsInfoDao baseDependentsInfoDao;
    @Override
    public void add(AddOrUpdateDependentDto dto) {
        ThreadUserDto userDto = ThreadLocalTokenContextHolder.getUserDto();
        BizAssertUtils.isTrue(userDto.getRole().equals("005000"),
                "你没有权限修改或者新增家属");
        /**
         * 校验手机号是否重复
         */
        LambdaQueryWrapper<BaseDependentsInfo> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(BaseDependentsInfo::getPhoneNumber,dto.getPhoneNumber())
                .eq(BaseDependentsInfo::getPatientId,userDto.getUserId());
        BaseDependentsInfo check = baseDependentsInfoDao.selectOne(lambdaQueryWrapper);
        BizAssertUtils.isNull(check,"手机号重复");
        // 保存数据
        BaseDependentsInfo baseDependentsInfo = new BaseDependentsInfo();
        BeanUtil.copyProperties(dto,baseDependentsInfo);
        baseDependentsInfo.setPatientId(userDto.getUserId());
        boolean b = this.saveOrUpdate(baseDependentsInfo);
        BizAssertUtils.isTrue(b,"修改或者删除失败");
    }

    @Override
    public void delete1(Integer dependentId) {
        BizAssertUtils.notNull(dependentId,"请选择删除的家属");
        BizAssertUtils.isTrue(ThreadLocalTokenContextHolder.getUserDto().getRole().equals("005000"),
                "你没有权限修改或者新增家属");
        baseDependentsInfoDao.deleteById(dependentId);
    }

    @Override
    public List<AddOrUpdateDependentDto> getDependentsList(Integer id) {
        LambdaQueryWrapper<BaseDependentsInfo> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(BaseDependentsInfo::getPatientId,id);
        List<BaseDependentsInfo> baseDependentsInfos = baseDependentsInfoDao.selectList(lambdaQueryWrapper);
        if(CollectionUtils.isEmpty(baseDependentsInfos)) {
            return null;
        }
        List<AddOrUpdateDependentDto> req = baseDependentsInfos.stream().map(item -> {
            AddOrUpdateDependentDto temp = new AddOrUpdateDependentDto();
            temp.setId(item.getId());
            temp.setName(item.getName());
            temp.setPhoneNumber(item.getPhoneNumber());
            temp.setRelation(item.getRelation());
            return temp;
        }).collect(Collectors.toList());
        return req;
    }

    @Override
    public ResultBase<List<QueryDependentByPageDto>> queryByPage(QueryDependentByPageDto dto) {
        Page<QueryDependentByPageDto> pageInfo = new Page<>(dto.getCurrentPage(),dto.getPageSize());
        pageInfo.setRecords(getBaseMapper().queryByPage(dto, pageInfo));
        return ResultBase.successData(pageInfo.getTotal(), pageInfo.getRecords());
    }
}
