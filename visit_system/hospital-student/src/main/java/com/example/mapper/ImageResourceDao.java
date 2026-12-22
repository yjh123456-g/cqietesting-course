package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.dto.imageRescourceDto.ImageUploadResultDto;
import com.example.pojo.ImageResource;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 图片资源表 Mapper 接口
 * </p>
 *
 * @author cyl
 * @since 2023年03月15日
 */
@Mapper
public interface ImageResourceDao extends BaseMapper<ImageResource> {

    /**
     * 根据条件批量插入图片
     *
     * @param imageUploadList
     * @param sourceId
     * @param imageType
     */
    void addImages(@Param("imageUploadList") List<ImageUploadResultDto> imageUploadList, @Param("sourceId") Integer sourceId, @Param("imageType") String imageType);

    /**
     * 根据条件批量查询图片
     *
     * @param sourceId
     * @param imageType
     * @return
     */
    @Select("select * from image_resource where source_id=#{sourceId} and image_type=#{imageType}")
    List<ImageResource> findImages(Integer sourceId, String imageType);

    @Delete("delete from image_resource where source_id=#{sourceId} and image_type=#{type} ")
    void deleteImageBySourceIdAndType(@Param("sourceId") Integer sourceId, @Param("type") String type);
}
