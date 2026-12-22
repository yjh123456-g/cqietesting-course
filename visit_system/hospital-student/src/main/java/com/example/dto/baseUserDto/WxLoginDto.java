package com.example.dto.baseUserDto;


import io.swagger.annotations.ApiModel;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@ApiModel("微信登录返回类")
public class WxLoginDto {
    private String session_key;
    private String unionid;
    private String openid;
    private Integer errcode;
    private String errmsg;
}
