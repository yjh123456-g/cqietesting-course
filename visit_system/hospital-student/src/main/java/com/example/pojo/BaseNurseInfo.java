package com.example.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 护士表
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("base_nurse_info")
@ApiModel(value = "BaseNurseInfo对象", description = "护士表")
public class BaseNurseInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("护士表id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("用户表id")
    @TableField("user_id")
    private Integer userId;

    @ApiModelProperty("姓名")
    @TableField("nurse_name")
    private String nurseName;

    @ApiModelProperty("年龄")
    @TableField("age")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private LocalDate age;

    @ApiModelProperty("性别，1男，0女")
    @TableField("sex")
    private Boolean sex;

    @ApiModelProperty("职位")
    @TableField("position")
    private String  position;

    @ApiModelProperty("科室id")
    @TableField("department_id")
    private Integer departmentId;

    @ApiModelProperty("介绍")
    @TableField("introduce")
    private String introduce;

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

    @TableField("remark4")
    private String remark4;

    @TableField("remark5")
    private String remark5;


}
