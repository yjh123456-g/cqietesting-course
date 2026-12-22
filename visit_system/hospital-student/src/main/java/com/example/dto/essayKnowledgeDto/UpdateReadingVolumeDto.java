package com.example.dto.essayKnowledgeDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/*
 * 2023/2/6 23:40
 */
@ApiModel("修改阅读量需要的参数")
@Data
public class UpdateReadingVolumeDto {

    @ApiModelProperty("活动表id")
    @NotNull(message = "文章id不能为空")
    private Integer id;

    @ApiModelProperty("一次修改多少阅读量")
    @NotNull(message = "一次修改多少阅读量不能为空")
    private Integer readingVolume;
}
