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
 * 
 * </p>
 *
 * @author cyl
 * @since 2023年02月07日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("mission_template_content")
@ApiModel(value = "MissionTemplateContent对象", description = "")
public class MissionTemplateContent implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("宣教标题")
    @TableField("title")
    private String title;

    @ApiModelProperty("宣教类型 006001系统自带，006002护士创建")
    @TableField("type")
    private String type;

    @ApiModelProperty("模板状态 007000位未启用，007001启用")
    private String status;

    @ApiModelProperty("宣教内容")
    @TableField("content")
    private String content;

    @ApiModelProperty("创建人id")
    @TableField("create_user_id")
    private Integer createUserId;

    @ApiModelProperty("创建时间")
    @TableField("create_time")
    private LocalDateTime createTime;

    @ApiModelProperty("更新人id")
    @TableField("update_user_id")
    private Integer updateUserId;

    @ApiModelProperty("修改时间")
    @TableField("update_time")
    private LocalDateTime updateTime;

    @ApiModelProperty("版本号")
    @TableField("version")
    private Integer version;

    @TableField("remark1")
    private String remark1;

    @TableField("remark2")
    private String remark2;

    @TableField("remark3")
    private String remark3;

    @TableField("remark4")
    private String remark4;

    @TableField("remark5")
    private String remark5;


}
