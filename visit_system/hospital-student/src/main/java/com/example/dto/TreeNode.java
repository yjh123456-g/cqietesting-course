package com.example.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@ApiModel("属性节点")
@Data
public class TreeNode {
    @ApiModelProperty("ID")
    private Long id;
    @ApiModelProperty("节点值")
    private String value;
    @ApiModelProperty("节点名")
    private String label;
    @ApiModelProperty("子节点")
    private List<TreeNode> children;
}
