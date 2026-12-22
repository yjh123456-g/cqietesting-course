package com.example.dto.medicalInfoDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.Date;

@Setter
@Getter
@ToString
@ApiModel("手术信息")
public class OperationInfo {

    @ApiModelProperty("患者id")
    @NotNull(message = "患者id不能为空")
    private Integer patientId;

    @ApiModelProperty("诊断类型")
    @NotBlank(message = "诊断类型不能为空")
    private String diagnosticType;

    @ApiModelProperty("手术类型")
    @NotBlank(message = "手术类型不能为空")
    private String operationType;

    @ApiModelProperty("造口类型")
    @NotBlank(message = "造口类型不能为空")
    private String ostomyType;

    @ApiModelProperty("手术时间")
    @NotNull(message = "手术时间不能为空")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date operationTime;

    @ApiModelProperty("出院时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date leaveTime;

    @ApiModelProperty("入院时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date intoTime;

    @ApiModelProperty("手术名称")
    private String operationName;

    @ApiModelProperty("主治医生")
    private String attendingDoctor;


}
