package com.example.dto.hospitalDto;

import com.example.dto.base.RequestPageBase;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@ApiModel("分页+条件查看医院的基本信息")
public class MedicalAuthorizedHospitalPo extends RequestPageBase implements Serializable {
    @ApiModelProperty("名称")
    private String name;

    @ApiModelProperty("联系方式")
    private String phoneNumber;

    @ApiModelProperty("创建起始日期")
    private LocalDateTime createBeginTime;

    @ApiModelProperty("创建结束日期")
    private LocalDateTime createEndTime;
}
