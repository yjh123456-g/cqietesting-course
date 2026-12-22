package com.example.dto.baseUserDto;

import com.example.dto.base.RequestPageBase;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel
public class QueryUserConditionDto extends RequestPageBase {

    @ApiModelProperty("姓名")
    private String name;

    @ApiModelProperty("手机号")
    private String phoneNumber;

    @ApiModelProperty("状态")
    private Boolean status;

    @ApiModelProperty("医院id")
    private Integer hospitalId;
}
