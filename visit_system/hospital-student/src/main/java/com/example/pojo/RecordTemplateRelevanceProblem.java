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

/**
 * <p>
 * 问卷模板和问题关联表
 * </p>
 *
 * @author cyl
 * @since 2023年03月15日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("record_template_relevance_problem")
@ApiModel(value = "RecordTemplateRelevanceProblem对象", description = "问卷模板和问题关联表")
public class RecordTemplateRelevanceProblem implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("问卷模板id")
    @TableField("template_id")
    private Long templateId;

    @ApiModelProperty("问卷问题id")
    @TableField("problem_id")
    private Long problemId;

    @ApiModelProperty("创建者id【护士id】")
    @TableField("nurse_id")
    private Integer nurseId;

    @ApiModelProperty("问题位置")
    @TableField("seat")
    private Integer seat;

    @ApiModelProperty("问题分数")
    @TableField("score")
    private Integer score;


}
