package com.example.dto.basePatientDto;

import com.example.dto.imageRescourceDto.ImageUploadResultDto;
import com.example.pojo.ImageResource;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.awt.*;

@Data
@ApiModel("个人信息，护士返回二维码")
public class MyHeadUrlAndNameDto {

    private String name;

    private Integer userId;

    private String headUrl;
    @ApiModelProperty("护士二维码信息")
    private String qrcodeUrl;
}
