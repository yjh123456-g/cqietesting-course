package com.example.dto.imageRescourceDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @Author caishan
 * @Data 2023/3/25 11:38
 * @Description 图片上传返回结果
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("图片上传返回结果")
public class ImageUploadResultDto {

    @ApiModelProperty("图片访问路径")
    @NotBlank(message = "路径不能为空")
    private String fileUrl;

    @ApiModelProperty("图片id")
    private Long fileId;

}
