package com.example.dto.essayKnowledgeDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/*
 * 2023/2/6 23:58
 */
@ApiModel("修改文章状态需要的参数")
@Data
public class UpdateKnowledgeStatusDto {

    @ApiModelProperty("知识推送表id")
    @NotNull(message = "文章id不能为空")
    private Integer id;

    @ApiModelProperty("发布状态：000001审核中,000002审核通过,000003审核失败")
    private String status;
}
