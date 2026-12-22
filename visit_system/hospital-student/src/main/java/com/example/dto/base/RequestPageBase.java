package com.example.dto.base;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * ClassName: RequestPageBase
 * description: 分页请求基类
 * @author wsy
 * @Date: 2022/11/22 18:50
 * @since JDK 1.8
 */
@Data
public class RequestPageBase {

    @ApiModelProperty(value = "当前页", required = true)
    @NotNull(message = "当前页不能为空")
    private Integer currentPage;

    @ApiModelProperty(value = "分页大小", required = true)
    @NotNull(message = "分页大小不能为空")
    private Integer pageSize;
}
