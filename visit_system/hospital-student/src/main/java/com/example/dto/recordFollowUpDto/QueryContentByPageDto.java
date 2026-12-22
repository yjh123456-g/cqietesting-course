package com.example.dto.recordFollowUpDto;

import com.example.dto.base.RequestPageBase;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/*
 * 2023/2/6 12:49
 */
@ApiModel("分页查询随访记录（基础信息）需要的条件")
@Data
public class QueryContentByPageDto extends RequestPageBase {

    @ApiModelProperty("随访记录状态：002001:未完成，002002:已完成,002003:失效")
    private String status;

    @ApiModelProperty("护士名称")
    private String nurseName;

    @ApiModelProperty("患者名称")
    private String patientName;
}
