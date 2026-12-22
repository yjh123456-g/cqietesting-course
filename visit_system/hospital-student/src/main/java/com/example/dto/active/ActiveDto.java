package com.example.dto.active;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

/*
 * 2023/2/6 23:32
 */
@Data
@ApiModel("返回给前端的文章详细")
public class ActiveDto {

    @ApiModelProperty("活动表")
    private Integer id;

    @ApiModelProperty("活动内容")
    private String content;

    @ApiModelProperty("开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date beginTime;

    @ApiModelProperty("结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endTime;

    @ApiModelProperty("参加最大人数")
    private Integer personNumber;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("医院名")
    private String hospitalName;

    @ApiModelProperty("发布者id")
    private String publisherId;

    @ApiModelProperty("发布者姓名")
    private String publisherName;

    @ApiModelProperty("阅读量")
    private Integer reading;

    @ApiModelProperty("关注度")
    private Integer attention;

    @ApiModelProperty("发布状态：000001审核中,000002审核通过,000003审核失败")
    private String status;

    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;

    @ApiModelProperty("封面")
    private String fileurl;

}
