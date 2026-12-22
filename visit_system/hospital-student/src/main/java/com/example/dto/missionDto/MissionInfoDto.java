package com.example.dto.missionDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@ApiModel("宣教首页展示信息")
public class MissionInfoDto {
    @ApiModelProperty("主键id")
    private Integer id;

    @ApiModelProperty("宣教标题")
    private String missionTitle;

}
