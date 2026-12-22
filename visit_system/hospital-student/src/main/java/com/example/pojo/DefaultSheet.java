package com.example.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

/**
 * <p>
 * 
 * </p>
 *
 * @author 作者
 * @since 2023年04月20日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("default_sheet")
@ApiModel(value = "DefaultSheet对象", description = "")
public class DefaultSheet implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("患者创建完成后需要填写的问卷id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("问卷id")
    @TableField("template_id")
    private Long templateId;

    @ApiModelProperty("创建者【管理员】id")
    @TableField("user_id")
    private Integer userId;

    @ApiModelProperty("发放状态：1启用，0禁用")
    @TableField("status")
    private Boolean status;


}
