package com.example.dto.baseUserDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel("护士个人信息Dto")
public class UserResultDto {
    @ApiModelProperty(value = "ID")
    private Long id;

    @ApiModelProperty(value = "openId")
    private String openId;

    @ApiModelProperty(value="用户名")
    private String userName;

    @ApiModelProperty(value = "医院id")
    private Integer hospitalId;

    @ApiModelProperty(value = "医院名")
    private String hospitalName;

    @ApiModelProperty(value = "电话号码")
    private String phoneNumber;

    @ApiModelProperty(value = "用户角色")
    private String role;

    @ApiModelProperty(value = "角色名")
    private String roleName;

    @ApiModelProperty(value = "状态")
    private Boolean status;

    @ApiModelProperty("图片信息")
    private String headUrl;
}
