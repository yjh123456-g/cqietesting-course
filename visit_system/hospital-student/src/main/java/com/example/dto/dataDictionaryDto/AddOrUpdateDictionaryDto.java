package com.example.dto.dataDictionaryDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/*
 * 2023/2/26 9:33
 */
@Data
@ApiModel("新增或者修改数据字典项需要的参数")
public class AddOrUpdateDictionaryDto {

    @ApiModelProperty("数据字典项表id")
    private Integer id;

    @ApiModelProperty("字典类型code(三位)")
    @NotBlank(message = "字典类型code不能为空")
    private String typeCode;

    @ApiModelProperty("字典项名称")
    @NotBlank(message = "字典项描述不能为空")
    private String desc;

    @ApiModelProperty("父id")
    private Integer parentId;

}
