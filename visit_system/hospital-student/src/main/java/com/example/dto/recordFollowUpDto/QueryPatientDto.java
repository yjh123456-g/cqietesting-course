package com.example.dto.recordFollowUpDto;

import com.example.dto.base.RequestPageBase;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/*
 * 2023/2/6 12:49
 */
@ApiModel("根据当前登录用户+随访状态查询患者信息")
@Data
public class QueryPatientDto extends RequestPageBase {

    @ApiModelProperty("随访记录标志：pending:待随访，all:全部")
    @NotBlank(message = "查询随访记录的标志不能为空")
    private String target;

    @ApiModelProperty(value = "当前登录护士id", hidden = true)
    private Integer nurseId;

}
