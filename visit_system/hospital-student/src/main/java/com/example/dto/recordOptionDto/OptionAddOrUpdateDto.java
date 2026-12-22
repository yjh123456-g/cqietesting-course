package com.example.dto.recordOptionDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.List;

/**
 * @Author caishan
 * @Data 2023/3/21 22:47
 * @Description 新增或者修改选项需要的参数集合
 */
@ApiModel("新增或者修改选项需要的参数集合")
@Data
public class OptionAddOrUpdateDto {

    @NotNull(message = "数据集合不能为空")
    @Size(min = 1, message = "至少选择一条集合数据")
    @Valid
    @ApiModelProperty("新增或者修改选项需要的参数集合")
    private List<BatchAddOrUpdateOptionsDto> list;

    @ApiModelProperty(value = "当前登录护士id", hidden = true)
    private Integer nurseId;

}
