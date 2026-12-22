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
 * 授权医院
 * </p>
 *
 * @author cyl
 * @since 2023年03月15日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("medical_authorized_hospital")
@ApiModel(value = "MedicalAuthorizedHospital对象", description = "授权医院")
public class MedicalAuthorizedHospital implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("授权医院表id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty("父医院id")
    @TableField("parent_id")
    private Long parentId;

    @ApiModelProperty("医院层级标识")
    @TableField("code")
    private String code;

    @ApiModelProperty("名称")
    @TableField("name")
    private String name;

    @ApiModelProperty("医院logo")
    @TableField("logo_url")
    private String logoUrl;

    @ApiModelProperty("联系方式")
    @TableField("phone_number")
    private String phoneNumber;

    @ApiModelProperty("排序值")
    @TableField("sort")
    private Integer sort;

    @ApiModelProperty("地址")
    @TableField("address")
    private String address;

    @ApiModelProperty("权限")
    @TableField("authorized")
    private Integer authorized;

    @ApiModelProperty("预约链接")
    @TableField("link")
    private String link;

    @ApiModelProperty("授权状态：1启用，0禁用")
    @TableField("status")
    private Boolean status;

    @ApiModelProperty("授权起始日期")
    @TableField("authorized_begin_time")
    private LocalDateTime authorizedBeginTime;

    @ApiModelProperty("授权结束日期")
    @TableField("authorized_end_time")
    private LocalDateTime authorizedEndTime;

    @ApiModelProperty("授权人")
    @TableField("authorized_person")
    private String authorizedPerson;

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
