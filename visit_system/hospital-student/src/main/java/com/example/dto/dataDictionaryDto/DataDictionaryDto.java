package com.example.dto.dataDictionaryDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/*
 * 2023/2/26 10:56
 */
@Data
@ApiModel("字典项返回的参数")
public class DataDictionaryDto {

    @ApiModelProperty("数据字典项表id")
    private Integer id;

    @ApiModelProperty("字典类型code(三位)")
    private String typeCode;

    @ApiModelProperty("字典项名称")
    private String desc;

    @ApiModelProperty("字典项code(6位)")
    private String code;

    @ApiModelProperty("是否有效,1有效，0无效")
    private Boolean valid;

    @ApiModelProperty("父id")
    private Integer parentId;
}
