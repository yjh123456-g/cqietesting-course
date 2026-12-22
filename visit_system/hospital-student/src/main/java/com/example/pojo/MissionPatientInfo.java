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
 * 
 * </p>
 *
 * @author cyl
 * @since 2023年02月07日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("mission_patient_info")
@ApiModel(value = "MissionPatientInfo对象", description = "")
public class MissionPatientInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("护士id")
    @TableField("nurse_id")
    private Integer nurseId;

    @ApiModelProperty("病人id")
    @TableField("patient_id")
    private Integer patientId;

    @ApiModelProperty("宣教内容id")
    @TableField("mission_id")
    private Integer missionId;

    @ApiModelProperty("宣教标题")
    @TableField("mission_title")
    private String missionTitle;

    @ApiModelProperty("是否完成 1:宣教内容已经阅读，0 未阅读")
    @TableField("status")
    private Boolean status;

    @ApiModelProperty("创建人id")
    @TableField("create_user_id")
    private Integer createUserId;

    @ApiModelProperty("创建时间")
    @TableField("create_time")
    private LocalDateTime createTime;

    @ApiModelProperty("更新时间")
    @TableField("update_time")
    private LocalDateTime updateTime;

    @ApiModelProperty("更新人id")
    @TableField("update_user_Id")
    private Integer updateUserId;

    @ApiModelProperty("版本号")
    @TableField("version")
    private Integer version;


}
