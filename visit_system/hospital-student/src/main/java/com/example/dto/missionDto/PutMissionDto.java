package com.example.dto.missionDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotNull;

@Getter
@Setter
@ToString
@ApiModel("发布宣教内容")
public class PutMissionDto {

    @ApiModelProperty(value = "病人们id",required = true)
    @NotNull(message = "请选择发送病人")
    private Integer[] patientIds;
    @ApiModelProperty(value = "需要发布的宣教id号",required = true)
    @NotNull(message = "请选择宣教文章")
    private MissionInfoDto[] missions;

}
