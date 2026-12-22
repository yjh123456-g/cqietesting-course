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
 * 记录选择题选项表
 * </p>
 *
 * @author cyl
 * @since 2023年02月12日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("record_option")
@ApiModel(value = "RecordOption对象", description = "记录选择题选项表")
public class RecordOption implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("问卷选择题选项id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("选项描述")
    @TableField("description")
    private String description;

    @ApiModelProperty("关联问题的id")
    @TableField("bind_problem")
    private Long bindProblem;

    @ApiModelProperty("该选项分数")
    @TableField("score")
    private Integer score;

    @ApiModelProperty("选项位置")
    @TableField("option_order")
    private Integer optionOrder;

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
