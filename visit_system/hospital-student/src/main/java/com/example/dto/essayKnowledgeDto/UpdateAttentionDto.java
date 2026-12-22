package com.example.dto.essayKnowledgeDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/*
 * 2023/2/6 23:47
 */
@ApiModel("修改关注度需要的参数")
@Data
public class UpdateAttentionDto {

    @ApiModelProperty("知识推送表id")
    @NotNull(message = "文章id不能为空")
    private Integer id;

    @ApiModelProperty("一次修改多少阅读量")
    @NotNull(message = "一次修改多少阅读量不能为空")
    private Integer attention;
}
