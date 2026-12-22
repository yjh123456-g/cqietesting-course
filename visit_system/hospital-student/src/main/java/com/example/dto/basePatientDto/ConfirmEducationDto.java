package com.example.dto.basePatientDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @author WuJianQiang
 * @date : 2024/5/12
 */
@Data
@ApiModel("确认宣教提交数据")
public class ConfirmEducationDto {
    @ApiModelProperty("患者id")
    private Integer patientId;
    @ApiModelProperty("第一次宣教开始时间")
    private String startDate;
}
