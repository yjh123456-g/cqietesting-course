package com.example.dto.baseUserDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@ApiModel("登录返回")
public class ReturnLoginDto {

    @ApiModelProperty("userId")
    private Integer userId;

    @ApiModelProperty("openid")
    private String openid;

    @ApiModelProperty("token")
    private String token;

    @ApiModelProperty("信息表主键")
    private Integer id;

    @ApiModelProperty("身份")
    private String role;

    @ApiModelProperty("头像地址")
    private String headUrl;

    @ApiModelProperty("随访记录Id")
    private Integer recordId;
}
