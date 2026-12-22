package com.example.dto.chatConsultationDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@ApiModel("聊天双方的信息")
public class ChatUserInfoDto {
    @ApiModelProperty("患者id")
    private Integer patientId;
    @ApiModelProperty("患者姓名")
    private String patientName;
    @ApiModelProperty("患者头像地址")
    private String patientHeadUrl;

    @ApiModelProperty("护士id")
    private Integer nurseId;
    @ApiModelProperty("护士姓名")
    private String nurseName;
    @ApiModelProperty("护士头像地址")
    private String nurseHeadUrl;
}
