package com.example.dto.baseUserDto;

import com.example.dto.base.RequestPageBase;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("分页查询需要参数")
public class UserPageDto extends RequestPageBase {
    @ApiModelProperty("用户名")
    private String userName;

    @ApiModelProperty(value = "医院名称")
    private String hospitalName;
}
