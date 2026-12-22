package com.example.dto.baseNurseDto;


import com.baomidou.mybatisplus.annotation.TableField;
import com.example.pojo.ImageResource;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;

@Data
@ApiModel("护士个人信息Dto")
public class BaseInfoDto {
    @ApiModelProperty("id")
    private Integer id;

    @ApiModelProperty("图片信息")
    private String headUrl;

    @ApiModelProperty("护士姓名")
    private String name;

    @ApiModelProperty("联系电话")
    private String phoneNumber;

    @ApiModelProperty("职位")
    private String position;

    @ApiModelProperty("部门名称")
    private String departmentName;

    @ApiModelProperty("介绍")
    private String introduce;

    @ApiModelProperty("userId")
    private Integer userId;

    @ApiModelProperty("年龄")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private LocalDate age;

    @ApiModelProperty("性别，1男，0女")
    private Boolean sex;

    @ApiModelProperty("科室id")
    private Integer departmentId;

}
