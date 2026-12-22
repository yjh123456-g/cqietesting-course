package com.example.dto.chatConsultationDto;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.sun.org.apache.xpath.internal.operations.Bool;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.util.Calendar;
import java.util.Date;

@Setter
@Getter
@ToString
@ApiModel("护士聊天历史聊天信息")
public class NurseHistoryChatDto {

    @ApiModelProperty("id")
    private Integer id;

    @ApiModelProperty("患者姓名")
    private String name;

    @ApiModelProperty("患者id")
    private Integer patientId;

    @ApiModelProperty("性别")
    private boolean sex;
    @ApiModelProperty(hidden = true)
    private Date age;

    @ApiModelProperty("年龄")
    public Integer getBirth(){
        return (int)DateUtil.betweenYear(age, new Date(), true);
    }

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("状态")
    private Boolean status;

    @ApiModelProperty("图片地址")
    private String url;

    public String getCreateTime() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return simpleDateFormat.format(createTime);
    }
}

