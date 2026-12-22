package com.example.dto.baseAdminDto;

import com.example.dto.imageRescourceDto.ImageUploadResultDto;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;

@ApiModel("管理员注册护士dto")
@Data
public class EnrollNurseDto {

    @ApiModelProperty("id")
    private Integer Id;

    @ApiModelProperty("用户名")
    @NotBlank(message = "护士姓名不能为空")
    @Length(max = 50,min = 1,message = "护士i姓名在1-50个字")
    private String userName;

    @ApiModelProperty("手机号")
    @NotBlank(message = "手机号不能为空")
    @Length(min = 11,max=11,message = "手机号长度为11位")
    private String phoneNumber;

    @ApiModelProperty("年龄")
    @NotNull(message = "年龄不能为空")
//    private Date age;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private LocalDate age;

//    public String getAge() {
//        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
//        return simpleDateFormat.format(age);
//    }

    @ApiModelProperty("性别，1男，0女")
    @NotNull(message = "性别必填")
    private Boolean sex;

    @ApiModelProperty("职位")
    @NotBlank(message = "职位必填")
    private String  position;

    @ApiModelProperty("科室id")
    private Integer departmentId;

    @ApiModelProperty("介绍")
    private String introduce;
}
