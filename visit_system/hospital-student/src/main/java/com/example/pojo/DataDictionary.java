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
 * 
 * </p>
 *
 * @author cyl
 * @since 2023年02月07日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("data_dictionary")
@ApiModel(value = "DataDictionary对象", description = "")
public class DataDictionary implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("数据字典项表id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("字典类型code(三位)")
    @TableField("type_code")
    private String typeCode;

    @ApiModelProperty("字典项名称")
    @TableField("`desc`")
    private String desc;

    @ApiModelProperty("字典项code(6位)")
    @TableField("code")
    private String code;

    @ApiModelProperty("是否有效,1有效，0无效")
    @TableField("valid")
    private Boolean valid;

    @ApiModelProperty("父id")
    @TableField("parent_id")
    private Integer parentId;


}
