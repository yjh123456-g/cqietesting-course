package com.example.dto.recordFollowUpDto;

/*
 * 2023/2/13 20:48
 */

import com.example.dto.recordContentDto.RecordWriteContentDto;
import com.example.dto.recordOptionDto.RecordOptionDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 *
 */
@Data
@ApiModel("一个随访记录问卷问题的完整信息（问题，选项，患者填写内容）")
public class RecordComplete {

    @ApiModelProperty("问题id")
    private Integer id;//问题id

    @ApiModelProperty("问题描述")
    private String description;//问题

    @ApiModelProperty("问题类型，选择题008001，简答题008002")
    private String questionType;

    @ApiModelProperty("问题顺序")
    private Integer questionOrder;

    @ApiModelProperty("一个选项的集合")
    private List<RecordOptionDto> options;//一个选项的集合

    @ApiModelProperty("患者填写的内容")
    private RecordWriteContentDto recordWriteContentDto;

}
