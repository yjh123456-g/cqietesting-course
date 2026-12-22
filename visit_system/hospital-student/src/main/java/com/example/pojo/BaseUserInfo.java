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
 * @since 2023年02月01日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("base_user_info")
@ApiModel(value = "BaseUserInfo对象", description = "")
public class BaseUserInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("用户id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("微信id")
    @TableField("openid")
    private String openid;

    @ApiModelProperty("用户名")
    @TableField("user_name")
    private String userName;

    @ApiModelProperty("医院id")
    @TableField("hospital_id")
    private Integer hospitalId;

    @ApiModelProperty("手机号")
    @TableField("phone_number")
    private String phoneNumber;

    @ApiModelProperty("密码")
    @TableField("password")
    private String password;

    @ApiModelProperty("创建时间")
    @TableField("create_time")
    private LocalDateTime createTime;

    @ApiModelProperty("创建者id")
    @TableField("create_user_id")
    private Integer createUserId;

    @ApiModelProperty("更新人id")
    @TableField("last_update_user_id")
    private Integer lastUpdateUserId;

    @ApiModelProperty("更新时间")
    @TableField("last_update_time")
    private LocalDateTime lastUpdateTime;

    @ApiModelProperty("角色：005888为超级管理员，005000为用户,005111家属，005222为护士")
    @TableField("role")
    private String role;

    @ApiModelProperty("状态：1为禁用 ，0为启用")
    @TableField("status")
    private Integer status;

    @ApiModelProperty("版本号")
    @TableField("version")
    private Integer version;

    @ApiModelProperty("留白1")
    @TableField("remark1")
    private String remark1;

    @ApiModelProperty("留白2")
    @TableField("remark2")
    private String remark2;

    @ApiModelProperty("留白3")
    @TableField("remark3")
    private String remark3;


}
