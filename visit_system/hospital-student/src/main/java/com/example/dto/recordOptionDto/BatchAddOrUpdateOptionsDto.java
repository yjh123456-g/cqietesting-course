package com.example.dto.recordOptionDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/*
 * 2023/2/12 12:39
 */
@ApiModel("批量新增或者修改选项需要的参数")
@Data
public class BatchAddOrUpdateOptionsDto {

    @ApiModelProperty(value = "问卷选择题选项id")
    private Integer id;

    @ApiModelProperty(value = "选项描述", required = true)
    @NotBlank(message = "选项的描述不能为空")
    private String description;

    @ApiModelProperty("该选项分数")
    private Integer score;

    @ApiModelProperty(value = "选项位置", required = true)
    @NotNull(message = "选项的位置不能为空")
    private Integer optionOrder;
}
