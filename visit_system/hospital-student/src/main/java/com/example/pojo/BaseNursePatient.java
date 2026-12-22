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

/**
 * <p>
 * 患者与护士的关联表
 * </p>
 *
 * @author cyl
 * @since 2023年02月23日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("base_nurse_patient")
@ApiModel(value = "BaseNursePatient对象", description = "患者与护士的关联表")
public class BaseNursePatient implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("患者和护士的关联表")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("患者id")
    @TableField("patient_id")
    private Integer patientId;

    @ApiModelProperty("护士id")
    @TableField("nurse_id")
    private Integer nurseId;

    @ApiModelProperty("护理开始时间")
    @TableField("begin_time")
    private LocalDateTime beginTime;

    @ApiModelProperty("护理结束时间")
    @TableField("end_time")
    private LocalDateTime endTime;


}
