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
 * 患者填写内容表
 * </p>
 *
 * @author cyl
 * @since 2023年02月12日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("record_write_content")
@ApiModel(value = "RecordWriteContent对象", description = "患者填写内容表")
public class RecordWriteContent implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("患者填写内容表id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("绑定的随访记录模板id")
    @TableField("bind_template")
    private Long bindTemplate;

    @ApiModelProperty("绑定的问题id")
    @TableField("bind_problem")
    private Long bindProblem;

    @ApiModelProperty("选择题选项id")
    @TableField("bind_option")
    private String bindOption;

    @ApiModelProperty("绑定的随访记录id")
    @TableField("bind_record")
    private Integer bindRecord;

    @ApiModelProperty("简答题填写内容")
    @TableField("content")
    private String content;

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
