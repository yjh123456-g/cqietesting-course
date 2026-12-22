package com.example.dto.basePatientDto;

import com.example.dto.base.RequestPageBase;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * @Author caishan
 * @Data 2023/4/26 11:21
 * @Description
 */

@Data
@ApiModel("按照当前登录用户分页查看关联患者基本信息")
public class QueryByPageDto extends RequestPageBase {

    @ApiModelProperty(value = "护士id", hidden = true)
    private Integer nurseId;

    @ApiModelProperty(value = "患者名称")
    private String name;

    @ApiModelProperty(value = "入组时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
}
