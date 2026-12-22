package com.example.dto.chatConsultationDto;

import com.example.pojo.ImageResource;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.awt.*;
import java.util.List;

@ApiModel("存储聊天信息Dto")
@Setter
@Getter
@ToString
public class ChatInfoDto {

    @ApiModelProperty("护士回复信息时候需要id")
    private Integer id;
    @ApiModelProperty(required = true,value = "聊天内容")
    @NotNull(message = "留言信息不能为空")
    private String content;

    @ApiModelProperty("图片集合")
    @Valid
    private List<ImageResource> imageUrlList;

}
