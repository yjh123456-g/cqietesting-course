package com.example.dto.fiveSheetDto;

import com.example.enmu.WeekEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@ApiModel("新增5张自动发放的问卷")
@Data
public class AddFiveSheetDto {

    @ApiModelProperty("选择的问卷id")
    @NotNull(message = "选择的问卷id不能为空")
    private Long templateId;

    @ApiModelProperty("发布的周次")
    @NotNull(message = "选择的周次不能为空")
    private Integer week;

    @ApiModelProperty(value = "护士id", hidden = true)
    private Integer nurseId;
}
