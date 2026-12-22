package com.example.controller;

import com.example.common.FileUtils;
import com.example.common.ImagePathEnum;
import com.example.dto.base.ResultBase;
import com.example.dto.imageRescourceDto.ImageUploadResultDto;
import com.example.exception.BizAssertUtils;
import com.example.service.BaseUserInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * @Author caishan
 * @Data 2023/3/25 11:30
 * @Description 文件操作controller
 */
@Api(tags = "文件操作controller")
@RequestMapping("file")
@RestController
public class FileController {

    @Autowired
    FileUtils fileUtils;
    @Autowired
    BaseUserInfoService baseUserInfoService;

    @ApiOperation("多张图片上传")
    @PostMapping("/imageUpload/{pathEnum}")
    public ResultBase<List<ImageUploadResultDto>> imageUpload(@RequestParam("files") MultipartFile[] files, @PathVariable("pathEnum") String pathEnum) {
        ImagePathEnum imagePathEnum = ImagePathEnum.valueOf(pathEnum);
//        BizAssertUtils.notNull(imagePathEnum, "该图片类型不存在");
        List<ImageUploadResultDto> resultDtoList = fileUtils.upLoad(files, imagePathEnum);
        return ResultBase.successData(resultDtoList);
    }

}
