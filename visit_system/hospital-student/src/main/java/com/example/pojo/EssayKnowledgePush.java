package com.example.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 知识推送
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("essay_knowledge_push")
@ApiModel(value = "EssayKnowledgePush对象", description = "知识推送")
public class EssayKnowledgePush implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("知识推送表id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("标题")
    @TableField("title")
    private String title;

    @ApiModelProperty("推送内容")
    @TableField("content")
    private String content;

    @ApiModelProperty("发布者id")
    @TableField("publisher_id")
    private Integer publisherId;

    @ApiModelProperty("阅读量")
    @TableField("reading")
    private Integer reading;

    @ApiModelProperty("关注度")
    @TableField("attention")
    private Integer attention;

    @ApiModelProperty("创建时间")
    @TableField("create_time")
    private LocalDateTime createTime;

    @ApiModelProperty("发布状态：000001审核中,000002审核通过,000003审核失败")
    @TableField("status")
    private String status;

    @ApiModelProperty("修改人id")
    @TableField("update_user_id")
    private Integer updateUserId;

    @ApiModelProperty("修改时间")
    @TableField("update_time")
    private LocalDateTime updateTime;

    @ApiModelProperty("版本号")
    @TableField("version")
    private Integer version;

    @ApiModelProperty("封面")
    @TableField("fileurl")
    private String fileurl;
}
