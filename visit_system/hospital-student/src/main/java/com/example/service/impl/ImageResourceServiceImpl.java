package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.dto.imageRescourceDto.ImageUploadResultDto;
import com.example.mapper.ImageResourceDao;
import com.example.pojo.ImageResource;
import com.example.service.ImageResourceService;
import io.swagger.models.auth.In;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 图片资源表 服务实现类
 * </p>
 *
 * @author cyl
 * @since 2023年03月15日
 */
@Service
public class ImageResourceServiceImpl extends ServiceImpl<ImageResourceDao, ImageResource> implements ImageResourceService {

    @Autowired
    ImageResourceDao imageResourceDao;

    @Override
    public void addImages(List<ImageUploadResultDto> imageUploadList, Integer sourcesId, String imageType) {
        imageResourceDao.addImages(imageUploadList, sourcesId, imageType);
    }

    public void addOneImage(ImageUploadResultDto imageUpload, Integer sourcesId, String imageType) {
        ImageResource imageResource = new ImageResource();
        imageResource.setImageType(imageType);
        imageResource.setFileId(imageUpload.getFileId());
        imageResource.setFileUrl(imageUpload.getFileUrl());
        imageResource.setSourceId(sourcesId);
        this.save(imageResource);
    }

    @Override
    public  List<ImageResource>  findImages(Integer sourcesId, String imageType) {
        return imageResourceDao.findImages(sourcesId, imageType);
    }

    @Override
    public ImageResource findOneImage(Integer sourcesId, String imageType) {
        LambdaQueryWrapper<ImageResource> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(ImageResource::getSourceId,sourcesId)
                .eq(ImageResource::getImageType,imageType);
        return imageResourceDao.selectOne(lambdaQueryWrapper);
    }

    @Override
    public void deleteImageBySourceIdAndType(Integer sourceId, String type) {
        imageResourceDao.deleteImageBySourceIdAndType(sourceId,type);

    }


}
