package com.example.dto.fiveSheetDto;


import com.example.enmu.WeekEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@ApiModel("根据当前登录用户查询到的5张问卷记录")
@Data
public class FiveSheetGroupDto {
    @ApiModelProperty("选择的问卷id")
    private Long templateId;

    @ApiModelProperty("选择的问卷名称")
    private String templateName;

    @ApiModelProperty("发布的周次")
    private Integer week;

    @ApiModelProperty("护士名")
    private String nurseName;

    @ApiModelProperty("id")
    private String id;

}
