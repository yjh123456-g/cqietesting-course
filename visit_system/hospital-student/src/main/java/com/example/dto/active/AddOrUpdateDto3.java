package com.example.dto.active;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

/**
 * @author WuJianQiang
 * @date : 2024/7/9
 */
@Data
public class AddOrUpdateDto3 {
    @ApiModelProperty("知识推送表id")
    private Integer id;

    @ApiModelProperty("医院id")
    private Integer hospitalId;
    @ApiModelProperty("标题")
    private String title;


    @ApiModelProperty("推送内容")
    @NotBlank(message = "推送的内容不能为空")
    private String content;

    @ApiModelProperty("活动开始时间")
    @NotNull(message = "活动开始时间不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date beginTime;

    @ApiModelProperty("活动结束时间")
    @NotNull(message = "活动结束时间不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date endTime;

    @ApiModelProperty("活动最大人数")
    @NotNull(message = "活动最大人数不能为空")
    private Integer personNumber;

    @ApiModelProperty("封面")
    private String fileurl;

    @ApiModelProperty("阅读量")
    private Integer reading;

    @ApiModelProperty("关注度")
    private Integer attention;

    @ApiModelProperty("发布状态：000001审核中,000002审核通过,000003审核失败")
    private String status;

}
