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
@TableName("essay_collection")
@ApiModel(value = "EssayCollection对象", description = "")
public class EssayCollection implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("收藏id")
    @TableField("type_id")
    private Integer typeId;

    @TableField("user_id")
    private Integer userId;

    @ApiModelProperty("状态： 0 为删除 ， 1为启用 ")
    @TableField("status")
    private Integer status;

    @TableField("logic_delete")
    private Integer logicDelete;

    @TableField("delete_time")
    private LocalDateTime deleteTime;

    @TableField("create_time")
    private LocalDateTime createTime;

    @TableField("update_time")
    private LocalDateTime updateTime;

    @TableField("remark")
    private String remark;

    @TableField("remark2")
    private String remark2;

    @TableField("remark3")
    private String remark3;


}
