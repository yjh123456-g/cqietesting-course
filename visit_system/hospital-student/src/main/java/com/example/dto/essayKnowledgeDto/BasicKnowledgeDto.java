package com.example.dto.essayKnowledgeDto;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/*
 * 2023/2/7 0:04
 */
@Data
@ApiModel("返回给前端的文章基本信息")
public class BasicKnowledgeDto {

    @ApiModelProperty("知识推送表id")
    private Integer id;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("封面图片")
    private String imageUrl;

    @ApiModelProperty("发布者姓名")
    private String publisherName;

    @ApiModelProperty("阅读量")
    private Integer reading;

    @ApiModelProperty("关注度")
    private Integer attention;

    @ApiModelProperty("发布状态：000001审核中,000002审核通过,000003审核失败")
    private String status;

    @ApiModelProperty("创建时间")
    private LocalDateTime createTime;

    @ApiModelProperty("封面")
    private String fileurl;
}
