package com.example.dto.medicalInfoDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * @Author caishan
 * @Data 2023/4/20 0:07
 * @Description
 */
@Setter
@Getter
@ToString
@ApiModel("手术信息")
public class OperationInfoResultDto {

    @ApiModelProperty("手术Id")
    private Integer id;

    @ApiModelProperty("患者id")
    private Integer patientId;

    @ApiModelProperty("患者名称")
    private String patientName;

    @ApiModelProperty("护士名称")
    private String nurseName;

    @ApiModelProperty("诊断类型")
    private String diagnosticType;

    @ApiModelProperty("诊断类型值")
    private String diagnosticTypeValue;

    @ApiModelProperty("手术类型")
    private String operationType;

    @ApiModelProperty("手术类型值")
    private String operationTypeValue;

    @ApiModelProperty("造口类型")
    private String ostomyType;

    @ApiModelProperty("造口类型值")
    private String ostomyTypeValue;

    @ApiModelProperty("手术时间")
    private Date operationTime;

    public String getOperationTime(){
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return simpleDateFormat.format(operationTime);
    }

    @ApiModelProperty("出院时间")
    private Date leaveTime;

    public String getLeaveTime(){
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return simpleDateFormat.format(leaveTime);
    }

    @ApiModelProperty("入院时间")
    private Date intoTime;

    public String getIntoTime(){
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return simpleDateFormat.format(intoTime);
    }

    @ApiModelProperty("手术名称")
    private String operationName;

    @ApiModelProperty("主治医生")
    private String attendingDoctor;
}
