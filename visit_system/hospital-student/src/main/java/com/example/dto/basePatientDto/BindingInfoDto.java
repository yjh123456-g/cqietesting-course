package com.example.dto.basePatientDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("家属绑定患者需要的信息")
public class BindingInfoDto {

    @ApiModelProperty("患者id")
    private Integer patientId;
    @ApiModelProperty("患者姓名")
    private String patientName;
}
