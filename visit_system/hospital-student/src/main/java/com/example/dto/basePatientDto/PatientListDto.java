package com.example.dto.basePatientDto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.validator.constraints.Length;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Data
@ApiModel("病患全部信息dto")
public class PatientListDto {

    @ApiModelProperty(value = "患者ID")
    private Long id;

    @ApiModelProperty(value = "OpenId")
    private String openId;

    @ApiModelProperty(value = "患者用户ID")
    private Long userId;

    @ApiModelProperty(value = "姓名")
    private String userName;

    @ApiModelProperty(value = "手机号")
    private String phoneNumber;

    @ApiModelProperty(value = "所属医院ID")
    private Long hospitalId;

    @ApiModelProperty(value = "所属医院名称")
    private String hospitalName;

    @ApiModelProperty(value = "头像url地址")
    private String headUrl;

    @ApiModelProperty(value = "性别")
    private Boolean sex;

    @ApiModelProperty(value = "民族")
    private String ethnicGroup;

    @ApiModelProperty(value = "生日")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private LocalDate age;

    @ApiModelProperty(value = "患者自理水平")
    private String selfCareLevel;

    @ApiModelProperty(value = "文化程度")
    private String educationType;

    @ApiModelProperty(value = "家庭住址")
    private String address;

    @ApiModelProperty(value = "居住情况")
    private String residency;

    @ApiModelProperty(value = "医保类型")
    private String insuranceType;

    @ApiModelProperty(value = "职业")
    private String profession;

    @ApiModelProperty(value = "家庭收入")
    private String annualIncome;

    @ApiModelProperty(value = "婚姻状态")
    private String marriageStatus;

    @ApiModelProperty(value = "是否宣教完成,1宣教完成，0未完成")
    private Boolean isEducation;

    @ApiModelProperty(value = "护士姓名")
    private String nurseName;
}
