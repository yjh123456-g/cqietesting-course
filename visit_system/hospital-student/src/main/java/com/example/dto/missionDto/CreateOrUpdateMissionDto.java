package com.example.dto.missionDto;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotNull;

@Setter
@Getter
@ToString
@ApiModel("创建宣教内容dto")
public class CreateOrUpdateMissionDto {

    @ApiModelProperty("主键id")
    private Integer id;

    @ApiModelProperty("内容")
    @NotNull(message = "宣教内容不能为空")
    private String content;

    @ApiModelProperty("类型")
    @NotNull(message = "宣教类型不能为空")
    private String type;

    @ApiModelProperty("标题")
    @NotNull(message = "宣教标题不能为空")
    private String title;
}
