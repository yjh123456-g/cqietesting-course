package com.example.dto.RecordProblemDto;

import com.example.dto.base.RequestPageBase;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author caishan
 * @Data 2023/3/21 22:16
 * @Description 分页+条件查看问题的基本信息
 */
@Data
@ApiModel("分页+条件查看问题的基本信息")
public class QueryBaseProblemByPageDto extends RequestPageBase {

    @ApiModelProperty(value = "问题描述")
    private String description;

    @ApiModelProperty(value = "问题类型，选择题008001，简答题008002，多选题008003")
    private String questionType;

}
