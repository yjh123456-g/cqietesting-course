package com.example.dto.recordFollowUpDto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * @Author caishan
 * @Data 2023/4/13 20:16
 * @Description
 */

@ApiModel("根据患者id分页查询随访记录基本信息返回结果")
@Data
public class QueryFollowUpResultDto {

    @ApiModelProperty("随访记录id")
    private Integer id;

    @ApiModelProperty("问卷标题")
    private String title;

    @ApiModelProperty("发布时间（创建时间）")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime createDate;

    @ApiModelProperty("随访记录状态002001:带随访，002002已完成，002003失访")
    private String status;

    @ApiModelProperty("开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime beginDate;

}
