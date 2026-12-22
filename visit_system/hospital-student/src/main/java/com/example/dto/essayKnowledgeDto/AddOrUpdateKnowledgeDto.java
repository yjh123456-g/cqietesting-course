package com.example.dto.essayKnowledgeDto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.example.dto.imageRescourceDto.ImageUploadResultDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/*
 * 2023/2/6 20:10
 */
@ApiModel("新增或者修改推送内容需要的参数")
@Data
public class AddOrUpdateKnowledgeDto {

    @ApiModelProperty("知识推送表id")
    private Integer id;

    @ApiModelProperty("封面图片")
//    @NotNull(message = "封面图片不能为空")
//    @Valid
    private ImageUploadResultDto imageDto;

    @ApiModelProperty("标题")
    @NotBlank(message = "标题不能为空")
    private String title;

    @ApiModelProperty("推送内容")
    @NotBlank(message = "推送的内容不能为空")
    private String content;

    @ApiModelProperty("封面")
    private String fileurl;

    @ApiModelProperty("阅读量")
    private Integer reading;

    @ApiModelProperty("关注度")
    private Integer attention;

    @ApiModelProperty("发布状态：000001审核中,000002审核通过,000003审核失败")
    private String status;

}
