package com.example.dto.baseUserDto;

import com.example.dto.imageRescourceDto.ImageUploadResultDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
@ApiModel("用户dto")
public class UserListDto {
    @ApiModelProperty(value = "ID",required = false)
    private Long id;

    @ApiModelProperty(value = "openId",required = false)
    private String openId;

    @ApiModelProperty(value="用户名")
    private String userName;

    @ApiModelProperty(value = "医院id")
    private Integer hospitalId;

    @ApiModelProperty(value = "医院名")
    private String hospitalName;

    @ApiModelProperty(value = "电话号码")
    private String phoneNumber;

    @ApiModelProperty(value = "角色值")
    private String role;

    @ApiModelProperty(value = "角色名")
    private String roleName;

    @ApiModelProperty(value = "状态")
    private Boolean status;

    @ApiModelProperty("图片信息")
    private String headUrl;
}
