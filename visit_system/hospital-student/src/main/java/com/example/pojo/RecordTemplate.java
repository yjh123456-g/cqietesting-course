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
 * 随访记录和问题关联表
 * </p>
 *
 * @author cyl
 * @since 2023年02月13日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("record_template")
@ApiModel(value = "RecordTemplate对象", description = "随访记录和问题关联表")
public class RecordTemplate implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("随访记录模板表id")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    @ApiModelProperty("问卷标题")
    @TableField("title")
    private String title;

    @ApiModelProperty("问卷描述")
    @TableField("`desc`")
    private String desc;

    @ApiModelProperty("问卷状态，1启用，0停用")
    @TableField("status")
    private Boolean status;

    @ApiModelProperty("问卷类型：默认型，临时型")
    @TableField("type")
    private String type;

    @ApiModelProperty("创建者")
    @TableField("create_user_id")
    private Integer createUserId;

    @ApiModelProperty("创建时间")
    @TableField("create_time")
    private LocalDateTime createTime;

    @ApiModelProperty("修改者")
    @TableField("update_user_id")
    private Integer updateUserId;

    @ApiModelProperty("修改时间")
    @TableField("update_time")
    private LocalDateTime updateTime;

    @ApiModelProperty("版本号")
    @TableField("version")
    private Integer version;

}
