package com.example.dto.basePatientDto;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Getter
@Setter
@ToString
@ApiModel("病患全部信息dto")
public class BasePatientInfoDto {

    @ApiModelProperty(value = "头像url地址",required = true)
    @NotNull
    private String headUrl;

    @ApiModelProperty("医院id")
    private Integer hospitalId;

    @ApiModelProperty("护理人")
    private String caregiver;

    @ApiModelProperty("家庭关系")
    private String familyRelationships;

    @ApiModelProperty("宗教信仰")
    private Boolean religiousStatus;

    @ApiModelProperty("职位")
    private String profession;

    @ApiModelProperty("年收入")
    private String annualIncome;

    @ApiModelProperty(value = "市编号")
    private String cityCode;

    @ApiModelProperty(value = "区编号")
    private String districtCode;

    @ApiModelProperty("医保类型")
    private String insuranceType;

    @ApiModelProperty("婚姻状态")
    private String marriageStatus;

    @ApiModelProperty(value = "省编号")
    private String provinceCode;

    @ApiModelProperty(value = "患者姓名",required = true)
    @NotBlank
    private String patientName;

    @ApiModelProperty(value = "性别",required = true)
    @NotNull
    private Boolean sex;

    @ApiModelProperty(value = "民族",required = true)
    @NotNull
    private String ethnicGroup;

    @ApiModelProperty(value = "手机号",required = true)
    @NotBlank
    @Length(max = 11,min = 11)
    private String phoneNumber;

    @ApiModelProperty(value = "年龄",required = true)
    @NotNull
    private LocalDate age;

    @ApiModelProperty(value = "家庭住址",required = true)
    @NotBlank
    private String address;

    @ApiModelProperty(value = "患者自理水平",required = true)
    @NotNull
    private String selfCareLevel;

    @ApiModelProperty(value = "居住情况",required = true)
    @NotNull
    private String residency;

    @ApiModelProperty(value = "文化程度",required = true)
    @NotNull
    private String educationType;

    @ApiModelProperty(value = "修改人id",required = true)
    private Integer lastUpdateId;
}
