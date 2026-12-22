package com.example.dto.active;

import com.baomidou.mybatisplus.annotation.TableField;
import com.example.pojo.ImageResource;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.awt.*;
import java.time.LocalDateTime;

@Data
@ApiModel("首页展示活动")
public class HomePageDisplayActiveDto {
    @ApiModelProperty("活动表id")
    private Integer id;

    @ApiModelProperty("患者内容")
    private String content;

    @ApiModelProperty("活动封面")
    private ImageResource cover;
    @ApiModelProperty("阅读量")
    private Integer reading;

    @ApiModelProperty("关注度")
    private Integer attention;

    @ApiModelProperty("创建时间")
    private LocalDateTime createTime;

    @ApiModelProperty("封面")
    private String fileurl;

}
