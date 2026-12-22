package com.example.dto.baseNurseDto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Date;

@Data
@ApiModel("护士个人信息Dto")
public class NurseResultDto {
    @ApiModelProperty("id")
    private Integer id;

    @ApiModelProperty("登录名")
    private String userName;

    @ApiModelProperty("用户ID")
    private Integer userId;

    @ApiModelProperty("护士名称")
    private String nurseName;

    @ApiModelProperty("医院ID")
    private Integer hospitalId;

    @ApiModelProperty("医院名称")
    private String hospitalName;

    @ApiModelProperty("手机号码")
    private String phoneNumber;

    @ApiModelProperty("出生年月")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private LocalDate age;

    @ApiModelProperty("性别")
    private Boolean sex;

    @ApiModelProperty("部门ID")
    private Integer departmentId;

    @ApiModelProperty("部门名称")
    private String departmentName;

    @ApiModelProperty("职位")
    private String position;

    @ApiModelProperty("职位名")
    private String positionLabel;

    @ApiModelProperty("简介")
    private String introduce;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("图片信息")
    private String headUrl;
}
