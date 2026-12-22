package com.example.dto.baseNurseDto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.Date;

@Data
@ApiModel("护士信息")
public class NurseInfoAddOrUpdateDto {
    @ApiModelProperty(value = "护士表id",required = false)
    private Integer id;

    @ApiModelProperty(value = "用户表id ",required = true)
    @NotNull(message = "用户id不能为空")
    private Integer userId;

    @ApiModelProperty(value = "姓名",required = true)
    @NotBlank(message = "用户名不能为空")
    private String nurseName;

    @ApiModelProperty(value = "年龄",required = true)
    @NotNull(message = "年龄不能为空")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private LocalDate age;

    @ApiModelProperty(value = "性别，1男，0女",required = true)
    @NotNull(message = "性别不能为空")
    private Boolean sex;

    @ApiModelProperty(value = "部门ID",required = true)
    private Integer departmentId;

    @ApiModelProperty(value = "职位",required = true)
    private String position;

    @ApiModelProperty(value = "简介",required = true)
    private String introduce;

    @ApiModelProperty(value = "用户名",required = true)
    @NotBlank(message = "用户名不能为空")
    private String userName;

    @ApiModelProperty(value = "所属医院",required = true)
    private Integer hospitalId;

    @ApiModelProperty(value = "联系方式",required = true)
    @NotNull(message = "手机号不能为空")
    @Length(max=11,min=11,message = "手机号为11位")
    private String phoneNumber;

    @ApiModelProperty("护士头像信息")
    private String headUrl;
}
