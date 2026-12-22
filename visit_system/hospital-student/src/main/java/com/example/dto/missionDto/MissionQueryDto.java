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
@ApiModel("护士宣教知识查询")
public class MissionQueryDto {
    @ApiModelProperty("宣教类型")
    private String type;
    @ApiModelProperty("宣教知识状态")
    private String status;
    @ApiModelProperty("当前页数")
    @NotNull(message = "请输入当前页数")
    private Integer currentPage;
    @ApiModelProperty("每页多少篇")
    private Integer pageSize = 10;
}
