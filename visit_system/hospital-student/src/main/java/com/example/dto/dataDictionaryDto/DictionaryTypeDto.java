package com.example.dto.dataDictionaryDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/*
 * 2023/2/26 9:41
 */
@Data
@ApiModel("字典类型返回参数")
public class DictionaryTypeDto {

    @ApiModelProperty("字典类型code")
    private String code;

    @ApiModelProperty("字典类型描述")
    private String message;
}
