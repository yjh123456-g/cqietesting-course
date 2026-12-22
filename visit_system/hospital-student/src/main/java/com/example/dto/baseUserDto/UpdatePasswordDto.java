package com.example.dto.baseUserDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel("修改密码Dto")
public class UpdatePasswordDto {

    @ApiModelProperty("旧密码")
    @NotBlank(message = "旧密码不能为空")
    @Length(min = 6,max = 18,message = "密码长度6-18位")
    private String oldPwd;

    @ApiModelProperty("新密码")
    @NotBlank(message = "密码不能为空")
    @Length(min = 6,max = 18,message = "密码长度6-18位")
    private String newPwd;

    @ApiModelProperty("确认新密码")
    @NotBlank(message = "密码不能为空")
    @Length(min = 6,max = 18,message = "密码长度6-18位")
    private String confirmPwd;
}
