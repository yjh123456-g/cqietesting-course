package com.example.dto.recordTemplateDto;

import com.example.dto.base.RequestPageBase;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author caishan
 * @Data 2023/4/26 11:00
 * @Description
 */

@Data
@ApiModel("分页查看问卷基本信息")
public class QueryTemplateByPageDto extends RequestPageBase {

    @ApiModelProperty(value = "护士id", hidden = true)
    private Integer nurseId;

    @ApiModelProperty("问卷标题")
    private String title;

    @ApiModelProperty("问卷类型，003001：默认型，003002：临时型")
    private String type;
}
