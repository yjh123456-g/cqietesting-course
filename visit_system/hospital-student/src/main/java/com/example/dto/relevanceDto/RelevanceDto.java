package com.example.dto.relevanceDto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author caishan
 * @Data 2023/3/26 14:12
 * @Description 问卷和问题关联变返回数据
 */
@Data
public class RelevanceDto {

    @ApiModelProperty("id")
    private Integer id;

    @ApiModelProperty("问卷问题id")
    private Long problemId;

    @ApiModelProperty("问题位置")
    private Integer seat;

    @ApiModelProperty("问题分数")
    private Integer score;

}
