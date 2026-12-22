package com.example.dto.baseUserDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
@ApiModel("登录dto")
public class LoginDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("code")
    private String code;

    @ApiModelProperty("openid")
    private String openid;

    @ApiModelProperty("手机号")
    private String phoneNumber;

    @ApiModelProperty("密码")
    private String password;

    @ApiModelProperty("登录类型 010001(微信登录) 010002(手机号登录)")
    private String loginType;
}
