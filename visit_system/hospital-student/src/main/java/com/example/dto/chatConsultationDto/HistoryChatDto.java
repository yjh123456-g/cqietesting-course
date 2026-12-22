package com.example.dto.chatConsultationDto;


import com.baomidou.mybatisplus.annotation.TableField;
import com.example.pojo.ImageResource;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Setter
@Getter
@ToString
@ApiModel("历史聊天信息")
public class HistoryChatDto {

    @ApiModelProperty("主键id")
    private Integer id;
    @ApiModelProperty("患者发送内容")
    private String content;

    @ApiModelProperty("护士回复内容")
    private String nurseContent;

    @ApiModelProperty("护士回复图片")
    private List<ImageResource> imageNurseRescourceList;
    @ApiModelProperty("患者图片数组")
    private List<ImageResource> imagePatientRescourceList;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("问诊患者id")
    private Integer patientId;

    @ApiModelProperty("消息状态:1:已恢复,0未回复,")
    @TableField("status")
    private Boolean status;
    public String getCreateTime() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return simpleDateFormat.format(createTime);
    }

}
