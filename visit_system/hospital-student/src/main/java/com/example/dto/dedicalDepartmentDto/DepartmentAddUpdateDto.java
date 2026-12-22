package com.example.dto.dedicalDepartmentDto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @Author caishan
 * @Data 2023/4/2 15:11
 * @Description 新增或者修改科室需要的参数
 */
@Data
@ApiModel("新增/修改科室需要参数")
public class DepartmentAddUpdateDto {

    @ApiModelProperty("医院科室表id")
    private Integer id;

    @ApiModelProperty("科室名称")
    @NotBlank(message = "科室名称不能为空")
    private String name;

    @ApiModelProperty(value = "所属医院id", hidden = true)
    private Integer hospitalId;

    @ApiModelProperty("护士长id")
    @NotNull(message = "护士长不能为空")
    private Integer nurseId;

}
