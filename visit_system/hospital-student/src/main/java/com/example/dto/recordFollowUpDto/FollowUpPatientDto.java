package com.example.dto.recordFollowUpDto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @Author caishan
 * @Data 2023/4/13 20:59
 * @Description 随访记录需要的患者信息
 */
@ApiModel("随访记录需要的患者信息")
@Data
public class FollowUpPatientDto {

    @ApiModelProperty("患者id")
    private Integer patientId;

    @ApiModelProperty("患者姓名")
    private String name;

    @ApiModelProperty("手术类型")
    private Boolean type;

    @ApiModelProperty("电话号码")
    private String phone;

    @ApiModelProperty("入组时间（患者创建时间）")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date createTime;

    @ApiModelProperty("患者头像")
    private String headUrl;

    @ApiModelProperty("是否宣教完成")
    private Boolean isEducation;

    @ApiModelProperty("是否录入手术信息")
    private Boolean isOperation = false;


}
