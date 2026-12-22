package com.example.dto.recordFollowUpDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/*
 * 2023/2/5 23:22
 */
@ApiModel("传递给前端的数据对象")
@Data
public class RecordFollowUpDto {

    @ApiModelProperty("随访记录id")
    private Integer id;

    @ApiModelProperty("患者名称")
    private String patientName;

    @ApiModelProperty("护士名称")
    private String nurseName;

    @ApiModelProperty("绑定问卷名称")
    private String templateName;

    @ApiModelProperty("问卷描述")
    private String templateDesc;

    @ApiModelProperty("问卷类型")
    private String templateType;

    @ApiModelProperty("随访记录状态")
    private String recordStatus;

    @ApiModelProperty("发布时间")
    private LocalDateTime beginTime;

    @ApiModelProperty("截至时间")
    private LocalDateTime deadline;
}
