package com.example.dto.recordTemplateDto;

import com.example.dto.RecordProblemDto.ProblemDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/*
 * 2023/2/24 12:11
 */
@Data
@ApiModel("返回问卷的id,问题+选项")
public class TemplateDto {
    @ApiModelProperty("模板id")
    private Long templateId;

    @ApiModelProperty("问卷标题")
    private String title;

    @ApiModelProperty("问卷描述")
    private String desc;

    @ApiModelProperty("问卷类型")
    private String type;

    @ApiModelProperty("创建护士的名称")
    private String nurseName;

    @ApiModelProperty("一份问卷的所有数据")
    List<ProblemDto> problemDtoList;
}
