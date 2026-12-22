package com.example.dto.baseNurseDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ApiModel("扫描二维码后护士返回信息")
@Getter
@Setter
@ToString
public class QrCodeNurseInfoDto {

    @ApiModelProperty("护士id")
    private Integer id;

    @ApiModelProperty("护士名字")
    private String nurseName;

    @ApiModelProperty("医院id")
    private Integer hospitalId;

    @ApiModelProperty("医院名称")
    private String hospitalName;

}
