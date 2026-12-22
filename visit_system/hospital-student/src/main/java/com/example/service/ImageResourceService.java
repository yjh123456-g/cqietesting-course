package com.example.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.imageRescourceDto.ImageUploadResultDto;
import com.example.pojo.ImageResource;
import io.swagger.annotations.ApiOperation;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 图片资源表 服务类
 * </p>
 *
 * @author cyl
 * @since 2023年03月15日
 */
public interface ImageResourceService extends IService<ImageResource> {

    /**
     * 根据源id，图片类型，图片路径存放图片
     */
    public void addImages(List<ImageUploadResultDto> imageUploadList, Integer sourcesId, String imageType);

    public void addOneImage(ImageUploadResultDto imageUploadResultDto,Integer sourcesId, String imageType);
    /**
     * 根据源id，图片类型查询图片信息
     */
    public List<ImageResource> findImages(Integer sourcesId, String imageType);

    ImageResource findOneImage(Integer sourcesId, String imageType);

    /**
     * 根据图片源id和类型删除图片
     *
     * @param sourceId
     * @param type
     */


    void deleteImageBySourceIdAndType(@Param("sourceId") Integer sourceId, @Param("type") String type);

}
