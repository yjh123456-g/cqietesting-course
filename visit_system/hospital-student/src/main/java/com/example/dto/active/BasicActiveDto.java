package com.example.dto.active;

import com.baomidou.mybatisplus.annotation.TableField;
import com.example.dto.imageRescourceDto.ImageUploadResultDto;
import com.example.pojo.ImageResource;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

/*
 * 2023/2/7 0:04
 */
@Data
@ApiModel("返回给前端的文章基本信息")
public class BasicActiveDto {

    @ApiModelProperty("id")
    private Integer id;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("发布者姓名")
    private String publisherName;//根据id查询

    @ApiModelProperty("阅读量")
    private Integer reading;

    @ApiModelProperty("关注度")
    private Integer attention;

    @ApiModelProperty("发布状态：000001审核中,000002审核通过,000003审核失败")
    private String status;

    @ApiModelProperty("开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date beginTime;

    @ApiModelProperty("结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endTime;

    @ApiModelProperty("参加最大人数")
    @TableField("person_number")
    private Integer personNumber;

    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @ApiModelProperty("封面")
    private String fileurl;

    @ApiModelProperty("封面图片")
    private ImageUploadResultDto imageUploadResultDto;
}
