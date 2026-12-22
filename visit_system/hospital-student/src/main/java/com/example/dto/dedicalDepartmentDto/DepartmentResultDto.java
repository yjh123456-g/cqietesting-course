package com.example.dto.dedicalDepartmentDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @Author caishan
 * @Data 2023/4/2 16:08
 * @Description 科室信息返回结果
 */
@Data
@ApiModel("科室信息返回结果")
public class DepartmentResultDto {

    @ApiModelProperty("医院科室表id")
    private Integer id;

    @ApiModelProperty("科室名称")
    private String name;

    @ApiModelProperty(value = "所属医院id")
    private Integer hospitalId;

    @ApiModelProperty(value = "所属医院名称")
    private String hospitalName;

    @ApiModelProperty("护士长id")
    private Integer nurseId;

    @ApiModelProperty(value = "护士长姓名")
    private String nurseName;

}
