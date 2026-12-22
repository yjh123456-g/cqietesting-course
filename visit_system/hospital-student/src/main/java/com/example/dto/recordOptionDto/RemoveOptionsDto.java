package com.example.dto.recordOptionDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.List;

/**
 * @Author caishan
 * @Data 2023/3/21 23:05
 * @Description 删除选项集合
 */
@ApiModel("删除选项集合")
@Data
public class RemoveOptionsDto {

    @NotNull(message = "数据集合不能为空")
    @Size(min = 1, message = "至少选择一条集合数据")
    @ApiModelProperty("删除选项集合")
    private List<Integer> optionsIds;

    @ApiModelProperty(value = "当前登录护士id", hidden = true)
    private Integer nurseId;

}
