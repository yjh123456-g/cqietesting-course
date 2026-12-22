package com.example.dto.chatConsultationDto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class HistoryQueryDto {

    @ApiModelProperty(value = "病人id",required = true)
    private Integer patientId;
    @ApiModelProperty(value = "护士id",required = true)
    private Integer nurseId;
    @ApiModelProperty("每页数量")
    private Integer pageSize = 10;
    @ApiModelProperty(value = "当前页数",required = true)
    private Integer currentPage;
    @ApiModelProperty(value = "查看人类型：1为护士，0 为患者",required = true)
    private Boolean type;
}
