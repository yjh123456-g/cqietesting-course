package com.example.dto.chatConsultationDto;

import com.example.pojo.ImageResource;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("患者留言板页面")
public class HistoryChatPatientDto {

    @ApiModelProperty("护士姓名")
    private String nurseName;

    @ApiModelProperty("电话")
    private String phoneNumber;

    @ApiModelProperty("图片")
    private ImageResource imageResource;
}
