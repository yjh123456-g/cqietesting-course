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
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 随访记录问题表
 * </p>
 *
 * @author cyl
 * @since 2023年02月12日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("record_problem")
@ApiModel(value = "RecordProblem对象", description = "随访记录问题表")
public class RecordProblem implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("随访记录问题表")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    @ApiModelProperty("问题描述")
    @TableField("description")
    private String description;

    @ApiModelProperty("问题类型，选择题008001，简答题008002，多选题008003")
    @TableField("question_type")
    private String questionType;

    @ApiModelProperty("创建者【护士id】")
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
