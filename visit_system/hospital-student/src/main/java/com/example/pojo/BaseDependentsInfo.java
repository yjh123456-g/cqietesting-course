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
 * 家属表
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("base_dependents_info")
@ApiModel(value = "BaseDependentsInfo对象", description = "家属表")
public class BaseDependentsInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("家属表主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("患者id")
    @TableField(value = "patient_id")
    private Integer patientId;
    
    @ApiModelProperty("手机号")
    @TableField("phone_number")
    private String phoneNumber;

    @ApiModelProperty("名字")
    @TableField("name")
    private String name;

    @ApiModelProperty("与患者的关系")
    @TableField("relation")
    private String relation;

    @ApiModelProperty("创建人id")
    @TableField("create_user_id")
    private Integer createUserId;

    @ApiModelProperty("创建时间")
    @TableField("create_time")
    private LocalDateTime createTime;

    @ApiModelProperty("修改人id")
    @TableField("update_user_id")
    private Integer updateUserId;

    @ApiModelProperty("修改时间")
    @TableField("update_time")
    private LocalDateTime updateTime;

    @ApiModelProperty("版本号")
    @TableField("version")
    private Integer version;

    @ApiModelProperty("留白")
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
