package com.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.mapper.BaseRelationDao;
import com.example.pojo.BaseRelation;
import com.example.service.BaseRelationService;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 患者和家属的关联表 服务实现类
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Service
public class BaseRelationServiceImpl extends ServiceImpl<BaseRelationDao, BaseRelation> implements BaseRelationService {

}
