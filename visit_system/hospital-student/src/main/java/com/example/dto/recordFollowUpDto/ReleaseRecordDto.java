package com.example.dto.recordFollowUpDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.List;

/*
 * 2023/2/5 23:24
 */
@ApiModel("发布随访记录需要的条件")
@Data
public class ReleaseRecordDto {


    @ApiModelProperty(value = "问卷模板id", required = true)
    @NotNull(message = "问卷模板id不能为空")
    private Long templateId;

    @ApiModelProperty("患者id集合")
    @Size(min = 1, message = "请至少选择一条数据")
    @NotNull(message = "选择的患者不能为空")
    private List<Integer> patientIds;

    @ApiModelProperty("该记录开始填写时间")
    @NotNull(message = "开始时间不能为空")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime releaseTime;

    @ApiModelProperty("该记录的截止时间")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime deadline;
}
