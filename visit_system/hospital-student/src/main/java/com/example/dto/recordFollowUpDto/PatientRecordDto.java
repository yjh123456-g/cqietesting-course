package com.example.dto.recordFollowUpDto;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author caishan
 * @Data 2023/4/12 22:40
 * @Description 随访记录的患者信息
 */
@ApiModel("随访记录的患者信息")
@Data
public class PatientRecordDto {

    @ApiModelProperty("随访记录id")
    private Integer id;

    @ApiModelProperty("失效时间")
    private Integer deadlineTime;

    @ApiModelProperty("下一次随访记录时间")
    private String nextTime;

    @ApiModelProperty("失效问卷数")
    private Integer invalid;

    @ApiModelProperty("患者姓名")
    private String name;

    @ApiModelProperty("手术类型")
    private String type;

    @ApiModelProperty("联系电话")
    private String phone;

    @ApiModelProperty("入组时间（患者创建时间）")
    private String createTime;

    @ApiModelProperty("患者头像")
    private String headUrl;

    @ApiModelProperty("患者id")
    private Integer patientId;

    @ApiModelProperty("随访记录状态：002001:未完成，002002:已完成")
    private String status;
}
