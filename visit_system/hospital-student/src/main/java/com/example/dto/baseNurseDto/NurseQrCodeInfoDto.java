package com.example.dto.baseNurseDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@ApiModel("护士二维码信息")
public class NurseQrCodeInfoDto {

    @ApiModelProperty("护士id")
    private Integer nurseId;
    @ApiModelProperty("护士姓名")
    private String nurseName;
    @ApiModelProperty("医院id")
    private Integer hospitalId;
    @ApiModelProperty("医院姓名")
    private String hospitalName;
}
