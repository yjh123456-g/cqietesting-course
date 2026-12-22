package com.example.dto.RecordProblemDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * @Author caishan
 * @Data 2023/3/26 19:20
 * @Description 新增随访记录时选择的问题需要的参数
 */
@Data
@ApiModel("新增随访记录时选择的问题需要的参数")
public class SelectedProblemDto {

    @ApiModelProperty("id")
    @NotNull(message = "问题id不能为空")
    private Long id;

    @ApiModelProperty("问题位置")
    @NotNull(message = "问题位置不能为空")
    private Integer seat;

    @ApiModelProperty("问题分数")
    @NotNull(message = "问题分数不能为空")
    private Integer score;
}
