package com.example.dto.baseAdminDto;

import com.example.dto.base.RequestPageBase;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class QueryConditionDto extends RequestPageBase {

    @ApiModelProperty("名称")
    private String name;

    @ApiModelProperty("部门")
    private Integer departId;

    @ApiModelProperty("状态")
    private Boolean status;

    @ApiModelProperty("医院")
    private Integer hospitalId;

}
