package com.example.dto.recordContentDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/*
 * 2023/2/12 20:52
 */
@ApiModel("批量新增或者修改患者填写内容需要的参数")
@Data
public class BatchAddOrUpdateContentDto {

//    @ApiModelProperty("id")
//    private Integer id;

    @ApiModelProperty("填写的问题id")
    @NotNull(message = "填写的问题id不能为空")
    private Long bindProblem;

    @ApiModelProperty("问题类型")
    @NotBlank(message = "问题类型")
    private String problemType;

    @ApiModelProperty("选择题选项id")
    private List<Integer> bindOption;

    @ApiModelProperty("简答题填写内容")
    private String content;
}
