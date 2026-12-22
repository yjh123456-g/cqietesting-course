package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pojo.DefaultSheet;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * Mapper 接口
 * </p>
 *
 * @author 作者
 * @since 2023年04月20日
 */
@Mapper
public interface DefaultSheetDao extends BaseMapper<DefaultSheet> {

    @Select("select * from default_sheet where template_id=#{templateId}")
    DefaultSheet findByTemplate(@Param("templateId") Long templateId);

    @Select("select * from default_sheet where `status`=#{status}")
    List<DefaultSheet> findByStatus(@Param("status") Boolean status);
}
