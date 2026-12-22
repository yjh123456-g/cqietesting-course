package com.example.dto.recordTemplateDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/*
 * 2023/2/23 22:22
 */
@Data
@ApiModel("问卷模板返回的基础信息")
public class RecordTemplateDto {

    @ApiModelProperty("问卷模板id")
    private Long id;

    @ApiModelProperty("问卷标题")
    private String title;

    @ApiModelProperty("问卷描述")
    private String desc;

    @ApiModelProperty("问卷类型，003001：默认型，003002：临时型")
    private String type;

    @ApiModelProperty("创建者名称")
    private String nurseName;
}
