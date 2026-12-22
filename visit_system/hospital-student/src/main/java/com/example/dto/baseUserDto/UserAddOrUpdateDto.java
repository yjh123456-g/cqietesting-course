package com.example.dto.baseUserDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel("护士信息")
public class UserAddOrUpdateDto {
    @ApiModelProperty(value = "护士表id", required = false)
    private Integer id;

    @ApiModelProperty(value = "openId", required = false)
    private String openId;

    @ApiModelProperty(value = "用户名",required = true)
    @NotBlank(message = "用户名不能为空")
    private String userName;

    @ApiModelProperty(value = "所属医院",required = true)
    @NotNull(message = "所属医院不能为空")
    private Integer hospitalId;

    @ApiModelProperty(value = "联系方式",required = true)
    @NotNull(message = "手机号不能为空")
    @Length(max=11,min=11,message = "手机号为11位")
    private String phoneNumber;

    @ApiModelProperty(value = "用户角色")
    @NotBlank(message = "用户角色不能为空")
    private String role;

    @ApiModelProperty(value = "状态")
    private Boolean status;

    @ApiModelProperty("护士头像信息")
    private String headUrl;
}
