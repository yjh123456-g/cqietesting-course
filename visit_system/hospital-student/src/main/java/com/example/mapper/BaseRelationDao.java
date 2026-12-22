package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pojo.BaseRelation;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 患者和家属的关联表 Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Mapper
public interface BaseRelationDao extends BaseMapper<BaseRelation> {

}
