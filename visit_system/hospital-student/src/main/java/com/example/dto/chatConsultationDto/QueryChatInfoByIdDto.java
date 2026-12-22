package com.example.dto.chatConsultationDto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.example.pojo.ImageResource;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Setter
@Getter
@ToString
@ApiModel("单条聊天记录信息")
public class QueryChatInfoByIdDto {

    @ApiModelProperty("问诊记录表id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("问诊患者id")
    @TableField("patient_id")
    private Integer patientId;

    @ApiModelProperty("患者姓名")
    private String patientName;
    @ApiModelProperty("处理护士id")
    @TableField("nurse_id")
    private Integer nurseId;

    @ApiModelProperty("护士姓名")
    private String nurseName;
    @ApiModelProperty("患者问诊内容")
    @TableField("content")
    private String content;

    @ApiModelProperty("患者图片集合")
    private List<ImageResource> imagePatientRescourceList;

    @ApiModelProperty("护士图片集合")
    private List<ImageResource> imageNurseRescourceList;
    @ApiModelProperty("护士问诊内容")
    @TableField("nurse_content")
    private String nurseContent;

    @ApiModelProperty("消息状态:1:已恢复,0未回复,")
    @TableField("status")
    private Boolean status;

    @ApiModelProperty("是否查看")
    @TableField("is_view")
    private Boolean isView;

    @ApiModelProperty("创建时间")
    @TableField("create_time")
    private Date createTime;

    @ApiModelProperty("护士回复时间")
    private Date updateTime;

    public String getCreateTime() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return simpleDateFormat.format(createTime);
    }

    public String getUpdateTime() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return simpleDateFormat.format(updateTime);
    }
}
