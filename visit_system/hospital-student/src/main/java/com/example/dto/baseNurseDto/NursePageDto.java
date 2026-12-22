package com.example.dto.baseNurseDto;

import com.example.dto.base.RequestPageBase;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("分页查询需要参数")
public class NursePageDto extends RequestPageBase {
    @ApiModelProperty("名称")
    private String name;

    @ApiModelProperty(value = "部门名称")
    private String departmentName;
}
