package com.example.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * <p>
 * 医疗信息表
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("medical_information")
@ApiModel(value = "MedicalInformation对象", description = "医疗信息表")
public class MedicalInformation implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("医疗信息表")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("患者id")
    @TableField("patient_id")
    private Integer patientId;

    @ApiModelProperty("主治医生")
    @TableField("attending_doctor")
    private String attendingDoctor;

    @ApiModelProperty("护理护士id")
    @TableField("nurse_id")
    private Integer nurseId;

    @ApiModelProperty("诊断类型")
    @TableField("diagnostic_type")
    private String diagnosticType;

    @ApiModelProperty("造口类型")
    @TableField("ostomy_type")
    private String ostomyType;

    @ApiModelProperty("手术名称")
    @TableField("operation_name")
    private String operationName;

    @ApiModelProperty("手术类型")
    @TableField("operation_type")
    private String operationType;

    @ApiModelProperty("手术时间")
    @TableField("operation_time")
    private Date operationTime;

    @ApiModelProperty("入院时间")
    @TableField("into_time")
    private Date intoTime;

    @ApiModelProperty("出院时间")
    @TableField("leave_time")
    private Date leaveTime;

    @ApiModelProperty("创建时间")
    @TableField("create_time")
    private Date createTime;

    @ApiModelProperty("修改时间")
    @TableField("update_time")
    private Date updateTime;

    @ApiModelProperty("版本号")
    @TableField("version")
    private Integer version;

    @TableField("remark4")
    private String remark4;

    @TableField("remark5")
    private String remark5;

    @TableField("remark3")
    private String remark3;

    @TableField("remark2")
    private String remark2;

    @TableField("remark1")
    private String remark1;

}
