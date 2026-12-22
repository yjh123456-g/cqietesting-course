package com.example.dto.chatConsultationDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("聊天信息更改Dto")
public class ChatStatusDto {

    @ApiModelProperty("发送类型：0为患者 ， 1为护士")
    private Boolean senderTtpe;

    @ApiModelProperty("发送人id")
    private Integer id;
}
