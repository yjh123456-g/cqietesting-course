package com.example.dto.recordFollowUpDto;

import com.example.dto.recordTemplateDto.TemplateDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/*
 * 2023/2/13 21:31
 */
@Data
@ApiModel("一份随访记录问卷的完整信息")
public class RecordCompleteVo {

    @ApiModelProperty("随访记录id")
    private Integer id;

    @ApiModelProperty("开始时间")
    private LocalDateTime releaseTime;//问卷填写开始时间

    @ApiModelProperty("问卷结束时间")
    private LocalDateTime deadline;

    @ApiModelProperty("随访记录状态")
    private String status;

    @ApiModelProperty("一份问卷的所有数据")
    private TemplateDto templateDto;
}
