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
 * 知识推送
 * </p>
 *
 * @author 作者
 * @since 2023年03月25日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("active_info")
@ApiModel(value = "ActiveInfo对象", description = "活动表")
public class ActiveInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("活动表")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("医院id")
    @TableField("hospital_id")
    private Integer hospitalId;
    @ApiModelProperty("标题")
    @TableField("title")
    private String title;
    @ApiModelProperty("开始时间")
    @TableField("begin_time")
    private Date beginTime;
    @ApiModelProperty("结束时间")
    @TableField("end_time")
    private Date endTime;

    @ApiModelProperty("参加最大人数")
    @TableField("person_number")
    private Integer personNumber;

    @ApiModelProperty("推送内容")
    @TableField("content")
    private String content;

    @ApiModelProperty("发布者id")
    @TableField("publisher_id")
    private Integer publisherId;

    @ApiModelProperty("发布者")
    @TableField("publisher_name")
    private String publisherName;

    @ApiModelProperty("阅读量")
    @TableField("reading")
    private Integer reading;

    @ApiModelProperty("关注度")
    @TableField("attention")
    private Integer attention;

    @ApiModelProperty("创建时间")
    @TableField("create_time")
    private LocalDateTime createTime;

    @ApiModelProperty("修改人id")
    @TableField("update_user_id")
    private Integer updateUserId;

    @ApiModelProperty("修改时间")
    @TableField("update_time")
    private LocalDateTime updateTime;

    @ApiModelProperty("发布状态：000001审核中,000002审核通过,000003审核失败")
    @TableField("status")
    private String status;

    @ApiModelProperty("版本号")
    @TableField("version")
    private Integer version;

    @ApiModelProperty("封面")
    @TableField("fileurl")
    private String fileurl;

    @TableField("remark1")
    private String remark1;

    @TableField("ramark2")
    private String ramark2;

    @TableField("remark3")
    private String remark3;

    @TableField("remark4")
    private String remark4;



}
