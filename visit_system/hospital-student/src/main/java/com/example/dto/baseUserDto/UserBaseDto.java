package com.example.dto.baseUserDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
@ApiModel("用户基本信息")
public class UserBaseDto implements Serializable {
    @ApiModelProperty("id")
    private Integer id;

    @ApiModelProperty("用户名")
    private String userName;
}
