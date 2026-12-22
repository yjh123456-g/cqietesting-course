package com.example.dto.dataDictionaryDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/*
 * 2023/2/26 10:38
 */
@Data
@ApiModel("停用/启用数据字典项需要的参数")
public class UpdateDictionaryValidDto {

    @ApiModelProperty("数据字典项表id")
    @NotNull(message = "数据字典项表id")
    private Integer id;

    @ApiModelProperty("是否有效,true有效，false无效;前端传递当前状态")
    @NotNull(message = "字典状态不能为空")
    private Boolean valid;
}
