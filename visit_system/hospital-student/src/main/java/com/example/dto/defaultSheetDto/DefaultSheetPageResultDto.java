package com.example.dto.defaultSheetDto;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author caishan
 * @Data 2023/4/21 8:51
 * @Description
 */

@Data
@ApiModel("查询关联关系")
public class DefaultSheetPageResultDto {

    @ApiModelProperty("患者创建完成后需要填写的问卷id")
    private Integer id;

    @ApiModelProperty("问卷名称")
    private String templateName;

    @ApiModelProperty("创建者【管理员】名称")
    private String userName;

    @ApiModelProperty("发放状态：1启用，0禁用")
    @TableField("status")
    private Boolean status;
}
