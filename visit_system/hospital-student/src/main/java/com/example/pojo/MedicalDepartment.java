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
 * 医院科室表
 * </p>
 *
 * @author cyl
 * @since 2023年03月15日
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("medical_department")
@ApiModel(value = "MedicalDepartment对象", description = "医院科室表")
public class MedicalDepartment implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("医院科室表id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("科室名称")
    @TableField("name")
    private String name;

    @ApiModelProperty("所属医院id")
    @TableField("hospital_id")
    private Integer hospitalId;

    @ApiModelProperty("护士长id")
    @TableField("nurse_id")
    private Integer nurseId;


}
