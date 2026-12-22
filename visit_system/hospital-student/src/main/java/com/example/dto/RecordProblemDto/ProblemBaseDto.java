package com.example.dto.RecordProblemDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author caishan
 * @Data 2023/3/21 22:20
 * @Description 返回的问题基本信息
 */
@Data
@ApiModel("返回的问题基本信息")
public class ProblemBaseDto {

    @ApiModelProperty("问题id")
    private Long id;

    @ApiModelProperty("问题描述")
    private String description;

    @ApiModelProperty("问题类型，选择题008001，简答题008002,多选题008003")
    private String questionType;

}
