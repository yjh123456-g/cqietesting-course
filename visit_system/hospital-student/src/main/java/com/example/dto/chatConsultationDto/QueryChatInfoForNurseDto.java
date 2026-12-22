package com.example.dto.chatConsultationDto;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.text.SimpleDateFormat;
import java.util.Date;

@Data
@ApiModel
public class QueryChatInfoForNurseDto {
    @ApiModelProperty("id")
    private Integer id;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("患者id")
    private Integer patientId;

    public String getCreateTime() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return simpleDateFormat.format(createTime);
    }

    @ApiModelProperty("患者问诊内容")
    private String content;
    @ApiModelProperty("护士问诊内容")
    private String nurseContent;

    @ApiModelProperty("消息状态:1:已恢复,0未回复,")
    private Boolean status;

    @ApiModelProperty("患者评级")
    private Integer grade;

    @ApiModelProperty("护士姓名")
    private String nurseName;

}
