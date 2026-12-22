package com.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.mapper.BaseNursePatientDao;
import com.example.pojo.BaseNursePatient;
import com.example.service.BaseNursePatientService;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 患者与护士的关联表 服务实现类
 * </p>
 *
 * @author cyl
 * @since 2023年02月23日
 */
@Service
public class BaseNursePatientServiceImpl extends ServiceImpl<BaseNursePatientDao, BaseNursePatient> implements BaseNursePatientService {

}
