package com.example.dto.hospitalDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@ApiModel("医院选择列表")
@Data
public class HospitalDropdownDto {
    @ApiModelProperty("ID")
    private Integer id;

    @ApiModelProperty("医院名称")
    private String name;

    @ApiModelProperty("父节点ID")
    private Integer pid;
}
