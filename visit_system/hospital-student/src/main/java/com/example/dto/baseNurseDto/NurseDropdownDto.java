package com.example.dto.baseNurseDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("护士下拉选择信息")
public class NurseDropdownDto {
    @ApiModelProperty("id")
    private Integer id;

    @ApiModelProperty("护士id")
    private Integer userId;

    @ApiModelProperty("护士姓名")
    private String name;
}
