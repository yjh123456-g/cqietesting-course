package com.example.dto.RecordProblemDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/*
 * 2023/2/24 12:58
 */
@Data
@ApiModel("批量修改问题位置接口")
public class BatchUpdatePositionDto {

    @ApiModelProperty(value = "问题id",required = true)
    @NotNull(message = "问题id不能为空")
    private Long id;

    @ApiModelProperty(value = "问题顺序", required = true)
    @NotNull(message = "问题顺序不能为空")
    private Integer questionOrder;
}
