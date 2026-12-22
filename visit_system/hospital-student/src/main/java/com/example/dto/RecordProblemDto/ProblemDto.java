package com.example.dto.RecordProblemDto;

import com.example.dto.recordContentDto.RecordWriteContentDto;
import com.example.dto.recordOptionDto.RecordOptionDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/*
 * 2023/2/24 12:13
 */
@Data
@ApiModel("返回问题+选项")
public class ProblemDto {
    @ApiModelProperty("问题id")
    private Long id;

    @ApiModelProperty("问题描述")
    private String description;//问题

    @ApiModelProperty("问题类型，选择题008001，简答题008002,多选题008003")
    private String questionType;

    @ApiModelProperty("问题分数")
    private Integer score;

    @ApiModelProperty("问题顺序")
    private Integer seat;

    @ApiModelProperty("一个选项的集合")
    private List<RecordOptionDto> options;//一个选项的集合

    @ApiModelProperty("患者填写情况")
    private RecordWriteContentDto writeDto;
}
