package com.example.mapper;

import com.example.dto.fiveSheetDto.FiveSheetGroupDto;
import com.example.pojo.FiveSheets;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 护士选中的自动生成的5条记录 Mapper 接口
 * </p>
 *
 * @author 作者
 * @since 2023年03月26日
 */
@Mapper
public interface FiveSheetsDao extends BaseMapper<FiveSheets> {

    /**
     * 根据模板id删除记录
     *
     * @param templateId
     */
    @Delete("delete from five_sheets where template_id=#{templateId}")
    void deleteByTemplateId(@Param("templateId") Long templateId);

    /**
     * 根据模板id查询表记录
     *
     * @param
     */
    @Select("select * from five_sheets where template_id=#{templateId} and nurse_id=#{nurseId}")
    FiveSheets findByTemplateIdAndNurseId(@Param("nurseId") Integer nurseId, @Param("templateId") Long templateId);


    @Select("select * from five_sheets where nurse_id=#{nurseId} and release_order>0")
    List<FiveSheets> findByNurseId(@Param("nurseId") Integer nurseId);

    @Select("select * from five_sheets where release_order=#{week} and nurse_id=#{nurseId}")
    FiveSheets findByWeekAndNurseId(@Param("nurseId") Integer nurseId, @Param("week") Integer week);

    List<FiveSheetGroupDto> findGroupDtoByNurseId(@Param("nurseId") Integer nurseId);
}
