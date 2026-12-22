package com.example.dto.recordOptionDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/*
 * 2023/2/12 13:30
 */
@ApiModel("问题选项返回的数据")
@Data
public class RecordOptionDto {

    @ApiModelProperty("问卷选择题选项id")
    private Integer id;

    @ApiModelProperty("选项描述")
    private String description;

    @ApiModelProperty("选项位置")
    private Integer optionOrder;

    @ApiModelProperty("该选项分数")
    private Integer score;

    @ApiModelProperty("是否被选中")
    private Boolean checked = false;

}
