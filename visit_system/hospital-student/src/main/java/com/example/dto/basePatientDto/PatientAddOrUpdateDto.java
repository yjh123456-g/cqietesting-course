package com.example.dto.basePatientDto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Data
@ApiModel("患者信息")
public class PatientAddOrUpdateDto {
    @ApiModelProperty(value = "患者表id",required = false)
    private Integer id;

    @ApiModelProperty(value = "用户表id ",required = true)
    @NotNull(message = "用户id不能为空")
    private Integer userId;

    @ApiModelProperty(value = "性别，1男，0女",required = true)
    @NotNull(message = "性别不能为空")
    private Boolean sex;

    @ApiModelProperty(value = "民族")
    private String ethnicGroup;

    @ApiModelProperty(value = "年龄",required = true)
    @NotNull(message = "年龄不能为空")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private LocalDate age;

    @ApiModelProperty(value = "患者自理水平")
    private String selfCareLevel;

    @ApiModelProperty(value = "文化程度",required = true)
    @NotNull(message = "文化程度不能为空")
    private String educationType;

    @ApiModelProperty(value = "是否宣教完成,1宣教完成，0未完成",required = true)
    private Boolean isEducation;

    @ApiModelProperty(value = "医保类型",required = true)
    @NotNull(message = "医保类型不能为空")
    private String insuranceType;

    @ApiModelProperty(value = "职业")
    private String profession;

    @ApiModelProperty(value = "家庭收入")
    private String annualIncome;

    @ApiModelProperty(value = "婚姻状态")
    private String marriageStatus;

    @ApiModelProperty(value = "护理人")
    private String caregiver;

    @ApiModelProperty(value = "家庭关系")
    private String familyRelationships;

    @ApiModelProperty(value = "宗教信仰 1：有，0无")
    private Boolean religiousStatus;

    @ApiModelProperty(value = "家庭住址")
    private String address;

    @ApiModelProperty(value = "居住情况")
    private String residency;

    @ApiModelProperty(value = "省份")
    private String provinceCode;

    @ApiModelProperty(value = "城市")
    private String cityCode;

    @ApiModelProperty(value = "街道")
    private String districtCode;

}
