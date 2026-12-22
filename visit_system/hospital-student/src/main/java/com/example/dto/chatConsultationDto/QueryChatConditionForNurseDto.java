package com.example.dto.chatConsultationDto;

import com.example.dto.base.RequestPageBase;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class QueryChatConditionForNurseDto extends RequestPageBase {
    @ApiModelProperty("患者id")
    private Integer patientId;
}
