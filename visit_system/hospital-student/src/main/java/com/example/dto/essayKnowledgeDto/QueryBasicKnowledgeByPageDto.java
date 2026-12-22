package com.example.dto.essayKnowledgeDto;

import com.example.dto.base.RequestPageBase;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/*
 * 2023/2/7 0:06
 */
@Data
@ApiModel("分页+条件查询文章基本信息需要参数")
public class QueryBasicKnowledgeByPageDto extends RequestPageBase {

    @ApiModelProperty("发布者id")
    private Integer publisherId;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("阅读量,数组")
    private Integer[] reading;

    @ApiModelProperty("关注度，数组")
    private Integer[] attention;

    @ApiModelProperty("发布状态：000001审核中,000002审核通过,000003审核失败")
    private String status;
}
