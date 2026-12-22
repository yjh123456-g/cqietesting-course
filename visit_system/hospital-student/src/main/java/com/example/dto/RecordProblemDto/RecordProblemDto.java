package com.example.dto.RecordProblemDto;

import com.example.dto.recordOptionDto.BatchAddOrUpdateOptionsDto;
import com.example.pojo.RecordOption;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/*
 * 2023/2/12 19:50
 */
@ApiModel("问题返回的数据")
@Data
public class RecordProblemDto {

    @ApiModelProperty("随访记录问题表id")
    private Long id;

    @ApiModelProperty("问题描述")
    private String description;

    @ApiModelProperty("问题类型，选择题008001，简答题008002")
    private String questionType;

    @ApiModelProperty("问题选项集合")
    private List<BatchAddOrUpdateOptionsDto> optionsList;


}
