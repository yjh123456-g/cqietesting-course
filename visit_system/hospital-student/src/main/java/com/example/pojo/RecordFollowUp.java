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
 * 随访记录
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("record_follow_up")
@ApiModel(value = "RecordFollowUp对象", description = "随访记录")
public class RecordFollowUp implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("随访记录表")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("随访护士id")
    @TableField("nurse_id")
    private Integer nurseId;

    @ApiModelProperty("患者id")
    @TableField("patient_id")
    private Integer patientId;

    @ApiModelProperty("问卷填写开始时间")
    @TableField("release_time")
    private LocalDateTime releaseTime;

    @ApiModelProperty("该记录的截止时间")
    @TableField("deadline")
    private LocalDateTime deadline;

    @ApiModelProperty("模板id")
    @TableField("template_id")
    private Long templateId;

    @ApiModelProperty("随访记录状态：002001:未完成，002002:已完成")
    @TableField("status")
    private String status;

    @ApiModelProperty("创建时间")
    @TableField("create_time")
    private LocalDateTime createTime;

    @ApiModelProperty("修改人id")
    @TableField("update_user_id")
    private Integer updateUserId;

    @ApiModelProperty("修改时间")
    @TableField("update_time")
    private LocalDateTime updateTime;

    @ApiModelProperty("版本号")
    @TableField("version")
    private Integer version;


}
