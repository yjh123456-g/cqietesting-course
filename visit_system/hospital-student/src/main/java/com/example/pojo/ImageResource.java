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
 * 图片资源表
 * </p>
 *
 * @author cyl
 * @since 2023年03月15日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("image_resource")
@ApiModel(value = "ImageResource对象", description = "图片资源表")
public class ImageResource implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("图片访问路径")
    @TableField("file_url")
    private String fileUrl;

    @ApiModelProperty("源id")
    @TableField("source_id")
    private Integer sourceId;

    @ApiModelProperty("图片id")
    @TableField("file_id")
    private Long fileId;

    @ApiModelProperty("图片类型")
    @TableField("image_type")
    private String imageType;

    @ApiModelProperty("创建时间")
    @TableField("create_time")
    private LocalDateTime createTime;

    @ApiModelProperty("创建时间")
    @TableField("update_time")
    private LocalDateTime updateTime;
}
