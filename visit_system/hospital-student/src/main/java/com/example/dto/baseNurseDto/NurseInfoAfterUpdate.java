package com.example.dto.baseNurseDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Setter
@Getter
@ToString
@ApiModel("护士修改前信息")
public class NurseInfoAfterUpdate {

    @ApiModelProperty(value = "护士表id",required = true)
    @NotNull(message = "id不能为空")
    private Integer id;

    @ApiModelProperty(value = "用户表id ",required = true)
    @NotNull(message = "用户id不能为空")
    private Integer userId;


    @ApiModelProperty(value = "姓名",required = true)
    @NotBlank(message = "用户名不能为空")
    private String nurseName;

    @ApiModelProperty(value = "年龄",required = true)
    @NotNull(message = "年龄不能为空")
    private Integer age;

    @ApiModelProperty(value = "性别，1男，0女",required = true)
    @NotNull(message = "性别不能为空")
    private Boolean sex;

    @ApiModelProperty(value = "联系方式",required = true)
    @NotNull(message = "手机号不能为空")
    @Length(max=11,min=11,message = "手机号为11位")
    private String phoneNumber;

    @ApiModelProperty(value = "修改人id",required = true)
    @NotNull(message = "修改人id不能位空")
    private Integer updateUserId;

    @ApiModelProperty(value = "修改时间",required = true)
    @NotNull(message = "修改时间不能为空")
    private LocalDateTime updateTime;

}
