package com.example.dto.recordContentDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/*
 * 2023/2/12 21:09
 */
@ApiModel("用户填写内容返回的数据")
@Data
public class RecordWriteContentDto {

    @ApiModelProperty("患者填写内容表id")
    private Integer id;

    @ApiModelProperty("绑定的患者id")
    private Integer bindPatient;

    @ApiModelProperty("选择题选项id")
    private List<Integer> bindOptions;

    @ApiModelProperty("简答题填写内容")
    private String content;
}
