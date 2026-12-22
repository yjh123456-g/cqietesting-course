package com.example.dto.RecordProblemDto;

import com.example.dto.recordOptionDto.BatchAddOrUpdateOptionsDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.math.BigDecimal;
import java.util.List;

/*
 * 2023/2/12 19:46
 */
@ApiModel("批量新增或者修改问题需要的参数")
@Data
public class AddOrUpdateProblemDto {

    @ApiModelProperty("随访记录问题表id")
    private Long id;

    @ApiModelProperty(value = "问题描述", required = true)
    @NotBlank(message = "问题描述不能为空")
    private String description;

    @ApiModelProperty(value = "问题类型，选择题008001，简答题008002，多选题008003", required = true)
    @NotBlank(message = "问题类型不能为空")
    private String questionType;

    @ApiModelProperty(value = "护士id", hidden = true)
    private Integer nurseId;

    @Valid
    @ApiModelProperty("新增或者修改选项需要的参数集合")
    private List<BatchAddOrUpdateOptionsDto> list;
}
