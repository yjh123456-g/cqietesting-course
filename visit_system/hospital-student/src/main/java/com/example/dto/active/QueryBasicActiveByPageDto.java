package com.example.dto.active;

import com.baomidou.mybatisplus.annotation.TableField;
import com.example.dto.base.RequestPageBase;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/*
 * 2023/2/7 0:06
 */
@Data
@ApiModel("分页+条件活动文章基本信息需要参数")
public class QueryBasicActiveByPageDto extends RequestPageBase {

    @ApiModelProperty("发布者姓名")
    private Integer publisherName;

    @ApiModelProperty("发布状态：000001审核中,000002审核通过,000003审核失败")
    private String status;

    @ApiModelProperty(value = "医院id,不需要穿",hidden = true)
    private Integer hospitalId;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date beginTime;

    @ApiModelProperty("结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endTime;
}
