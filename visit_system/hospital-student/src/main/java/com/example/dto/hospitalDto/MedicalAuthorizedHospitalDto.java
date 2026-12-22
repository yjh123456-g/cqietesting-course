package com.example.dto.hospitalDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@ApiModel("返回的医院基本信息")
public class MedicalAuthorizedHospitalDto implements Serializable {
    @ApiModelProperty("授权医院表id")
    private Long id;

    @ApiModelProperty("父医院id")
    private Long parentId;

    @ApiModelProperty("排序值")
    private Integer sort;

    @ApiModelProperty("父医院名称")
    private String parentName;

    @ApiModelProperty("医院层级标识")
    private String code;

    @ApiModelProperty("名称")
    private String name;

    @ApiModelProperty("医院logo")
    private String logoUrl;

    @ApiModelProperty("联系方式")
    private String phoneNumber;

    @ApiModelProperty("地址")
    private String address;

    @ApiModelProperty("权限")
    private Integer authorized;

    @ApiModelProperty("预约链接")
    private String link;

    @ApiModelProperty("授权起始日期")
    private LocalDateTime authorizedBeginTime;

    @ApiModelProperty("授权结束日期")
    private LocalDateTime authorizedEndTime;

    @ApiModelProperty("授权人")
    private String authorizedPerson;

    @ApiModelProperty("创建日期")
    private LocalDateTime createTime;
}
