package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pojo.BaseNursePatient;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 患者与护士的关联表 Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年02月23日
 */
@Mapper
public interface BaseNursePatientDao extends BaseMapper<BaseNursePatient> {

}
