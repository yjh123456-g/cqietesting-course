package com.example.dto.baseNurseDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("查询条件dto")
public class QueryConditionDto {

    @ApiModelProperty("查询姓名")
    private String name;
    @ApiModelProperty("每页页数")
    private Integer pageSize = 10;
    @ApiModelProperty("当前页")
    private Integer current;
}
