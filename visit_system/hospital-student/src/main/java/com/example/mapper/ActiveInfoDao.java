package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.dto.active.BasicActiveDto;
import com.example.dto.active.HomePageDisplayActiveDto;
import com.example.dto.active.QueryBasicActiveByPageDto;
import com.example.pojo.ActiveInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * <p>
 * 知识推送 Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年03月25日
 */
@Mapper
public interface ActiveInfoDao extends BaseMapper<ActiveInfo> {

    List<BasicActiveDto> queryByPage(@Param("dto")QueryBasicActiveByPageDto dto);

}
