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
 * 问诊记录表
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("chat_consultation_record")
@ApiModel(value = "ChatConsultationRecord对象", description = "问诊记录表")
public class    ChatConsultationRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("问诊记录表id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("问诊患者id")
    @TableField("patient_id")
    private Integer patientId;

    @ApiModelProperty("处理护士id")
    @TableField("nurse_id")
    private Integer nurseId;
    @ApiModelProperty("患者问诊内容")
    @TableField("content")
    private String content;
    @ApiModelProperty("护士问诊内容")
    @TableField("nurse_content")
    private String nurseContent;

    @ApiModelProperty("消息状态:1:已恢复,0未回复,")
    @TableField("status")
    private Boolean status;

    @ApiModelProperty("患者评级")
    @TableField("grade")
    private Integer grade;

    @ApiModelProperty("是否查看")
    @TableField("is_view")
    private Boolean isView;

    @ApiModelProperty("创建时间")
    @TableField("create_time")
    private Date createTime;

    @ApiModelProperty("修改时间")
    @TableField("update_time")
    private Date updateTime;

    @ApiModelProperty("版本号")
    @TableField("version")
    private Integer version;

    @TableField("remark1")
    private String remark1;

    @TableField("remark2")
    private String remark2;

    @TableField("remark3")
    private String remark3;

    @TableField("remark5")
    private String remark5;

    @TableField("remark4")
    private String remark4;


}
