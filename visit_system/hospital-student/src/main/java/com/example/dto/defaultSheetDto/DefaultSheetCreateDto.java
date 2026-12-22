package com.example.dto.defaultSheetDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @Author caishan
 * @Data 2023/4/20 20:02
 * @Description
 */
@Data
@ApiModel("新增注册填写表的关联关系")
public class DefaultSheetCreateDto {

    @ApiModelProperty("绑定的问题id")
    @NotNull(message = "问卷id不能为空")
    private Long templateId;

    @ApiModelProperty(value = "创建者【管理员】id", hidden = true)
    @NotNull(message = "创建者【管理员】id")
    private Integer userId;

    @ApiModelProperty("登录密码")
    @NotBlank(message = "登录密码不能为空")
    private String password;
}
