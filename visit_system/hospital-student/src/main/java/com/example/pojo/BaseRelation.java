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
 * 患者和家属的关联表
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("base_relation")
@ApiModel(value = "BaseRelation对象", description = "患者和家属的关联表")
public class BaseRelation implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("患者和家属的关联表id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("家属id")
    @TableField("dependents_id")
    private Integer dependentsId;

    @ApiModelProperty("患者id")
    @TableField("patient_id")
    private Integer patientId;

    @ApiModelProperty("创建时间")
    @TableField("create_time")
    private LocalDateTime createTime;

    @ApiModelProperty("修改时间")
    @TableField("update_time")
    private LocalDateTime updateTime;

    @ApiModelProperty("版本号")
    @TableField("version")
    private Integer version;


}
