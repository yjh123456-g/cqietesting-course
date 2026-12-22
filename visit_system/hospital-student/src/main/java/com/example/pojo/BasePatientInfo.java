package com.example.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sun.org.apache.xpath.internal.operations.Bool;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * <p>
 * 患者表
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("base_patient_info")
@ApiModel(value = "BasePatientInfo对象", description = "患者表")
public class BasePatientInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("患者id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("user表id")
    @TableField("user_id")
    private Integer userId;

    @ApiModelProperty("是否宣教")
    @TableField("is_education")
    private Boolean isEducation;

    @ApiModelProperty("性别，1男，0女")
    @TableField("sex")
    private Boolean sex;

    @ApiModelProperty("年龄")
    @TableField("age")
    private LocalDate age;

    @ApiModelProperty("民族")
    @TableField("ethnic_group")
    private String ethnicGroup;

    @ApiModelProperty("医保类型")
    @TableField("insurance_type")
    private String insuranceType;

    @ApiModelProperty("职位")
    @TableField("profession")
    private String profession;

    @ApiModelProperty("年收入")
    @TableField("annual_income")
    private String annualIncome;

    @ApiModelProperty("婚姻状态")
    @TableField("marriage_status")
    private String marriageStatus;

    @ApiModelProperty("护理人")
    @TableField("caregiver")
    private String caregiver;

    @ApiModelProperty("家庭关系")
    @TableField("family_relationships")
    private String familyRelationships;

    @ApiModelProperty("宗教信仰")
    @TableField("religious_status")
    private Boolean religiousStatus;

    @ApiModelProperty("家庭住址")
    @TableField("address")
    private String address;


    @ApiModelProperty("患者自理水平")
    @TableField("self_care_level")
    private String selfCareLevel;

    @ApiModelProperty("居住情况")
    @TableField("residency")
    private String residency;

    @ApiModelProperty("文化程度")
    @TableField("education_type")
    private String educationType;

    @ApiModelProperty(value = "省编号")
    @TableField("province_code")
    private String provinceCode;

    @ApiModelProperty(value = "市编号")
    @TableField("city_code")
    private String cityCode;

    @ApiModelProperty(value = "区编号")
    @TableField("district_code")
    private String districtCode;

    @ApiModelProperty("创建人id")
    @TableField("create_user_id")
    private Integer createUserId;

    @ApiModelProperty("创建时间")
    @TableField("create_time")
    private LocalDateTime createTime;

    @ApiModelProperty("最后一次更新人id")
    @TableField("last_update_id")
    private Integer lastUpdateId;

    @ApiModelProperty("最后一次修改时间")
    @TableField("last_update_time")
    private LocalDateTime lastUpdateTime;

    @ApiModelProperty("版本号")
    @TableField("version")
    private Integer version;

    @ApiModelProperty("以下为留白字段")
    @TableField("remark1")
    private String remark1;

    @TableField("remark3")
    private String remark3;

    @TableField("remark2")
    private String remark2;

    @TableField("remark4")
    private String remark4;

    @TableField("remark5")
    private String remark5;
}
