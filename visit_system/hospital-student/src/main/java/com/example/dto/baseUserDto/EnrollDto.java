package com.example.dto.baseUserDto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.example.dto.imageRescourceDto.ImageUploadResultDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.validator.constraints.Length;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;


@Getter
@Setter
@ToString
@ApiModel("注册患者dto")
public class EnrollDto {

    @ApiModelProperty(value = "code",required = true)
//    @NotBlank(message = "code不能为空")
    private String code;

    @ApiModelProperty(value = "openid")
    private String openid;

    @ApiModelProperty(value="护士id")
    @NotNull(message = "护士id不能为空")
    private Integer nurseId;

    @ApiModelProperty(value = "医院id")
    @NotNull(message = "医院id不能为空")
    private Integer hospitalId;

    @ApiModelProperty(value = "头像图片")
//    @Valid
    private ImageUploadResultDto imageUploadResultDto;

    @ApiModelProperty(value = "患者姓名",required = true)
    @NotBlank(message = "姓名不能为空")
    private String name;

    @ApiModelProperty(value = "性别",required = true)
    @NotNull(message = "性别不能为空")
    private Boolean sex;

    @ApiModelProperty("医保类型")
    @NotBlank(message = "医保状态不能为空")
    private String insuranceType;

    @ApiModelProperty("职位")
//    @NotBlank(message = "职位不能为空")
    private String profession;

    @ApiModelProperty("年收入")
//    @NotBlank(message = "家庭年收入不能为空")
    private String annualIncome;

    @ApiModelProperty("婚姻状态")
    @NotBlank(message = "婚姻状态不能为空")
    private String marriageStatus;

    @ApiModelProperty("护理人")
    @NotBlank(message = "护理人不能为空")
    private String caregiver;

    @ApiModelProperty("家庭关系")
    @NotBlank(message = "家庭关系不能为空")
    private String familyRelationships;

    @ApiModelProperty("宗教信仰")
    @NotNull(message = "宗教信仰不能为空")
    private Boolean religiousStatus;

    @ApiModelProperty(value = "手机号",required = true)
    @NotBlank(message = "手机号不能为空")
    @Length(max = 11,min = 11,message = "手机号应为11位")
    private String phoneNumber;

    @ApiModelProperty(value = "年龄 以-的形式传给后端",required = true)
    @NotNull(message = "年龄不能为空")
    private Date age;

    @ApiModelProperty(value = "详细地址",required = true)
    @NotBlank(message = "地址不能为空")
    private String address;

    @ApiModelProperty(value = "省编号",required = true)
    @NotNull(message = "地址不能为空")
    private String provinceCode;

    @ApiModelProperty(value = "市编号",required = true)
    @NotNull(message = "地址不能为空")
    private String cityCode;

    @ApiModelProperty(value = "区编号",required = true)
    @NotNull(message = "地址不能为空")
    private String districtCode;

    @ApiModelProperty(value = "居住情况",required = true)
    @NotNull(message = "居住情况为空")
    private String residency;

    @ApiModelProperty(value = "文化程度",required = true)
    @NotNull(message = "文化程度为空")
    private String educationType;

    @ApiModelProperty("创建人id")
    private Integer createUserId;

}
