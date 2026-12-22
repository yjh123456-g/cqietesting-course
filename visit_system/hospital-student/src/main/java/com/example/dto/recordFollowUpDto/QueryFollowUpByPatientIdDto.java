package com.example.dto.recordFollowUpDto;

import com.example.dto.base.RequestPageBase;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @Author caishan
 * @Data 2023/4/13 20:14
 * @Description
 */
@ApiModel("根据患者id分页查询随访记录基本信息")
@Data
public class QueryFollowUpByPatientIdDto extends RequestPageBase {

    @ApiModelProperty("患者id")
    @NotNull(message = "患者id不能为空")
    private Integer patientId;
}
