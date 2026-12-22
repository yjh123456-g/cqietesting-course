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
 * 护士选中的自动生成的5条记录
 * </p>
 *
 * @author 作者
 * @since 2023年03月26日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("five_sheets")
@ApiModel(value = "FiveSheets对象", description = "护士选中的自动生成的5条记录")
public class FiveSheets implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("问卷模板id")
    @TableField("template_id")
    private Long templateId;

    @ApiModelProperty("护士id")
    @TableField("nurse_id")
    private Integer nurseId;

    @ApiModelProperty("发布顺序")
    @TableField("release_order")
    private Integer releaseOrder;
}
