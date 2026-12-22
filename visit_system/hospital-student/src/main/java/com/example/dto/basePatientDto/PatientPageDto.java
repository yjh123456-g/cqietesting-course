package com.example.dto.basePatientDto;


import com.example.dto.base.RequestPageBase;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@ApiModel("按照当前登录用户分页查看关联患者基本信息")
public class PatientPageDto extends RequestPageBase {

    @ApiModelProperty(value = "护士名", hidden = true)
    private String nurseName;

    @ApiModelProperty(value = "患者名")
    private String patientName;

    @ApiModelProperty(value = "入院时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
}