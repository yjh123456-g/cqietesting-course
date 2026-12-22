package com.example.dto.baseDependentDto;

import com.example.dto.base.RequestPageBase;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;

@ApiModel("管理员注册护士dto")
@Data
public class QueryDependentByPageDto extends RequestPageBase {
    @ApiModelProperty("家属表主键")
    private Integer id;

    @ApiModelProperty("手机号")
    @NotBlank(message = "手机号不能为空")
    @Length(max = 11,min = 11)
    private String phoneNumber;

    @ApiModelProperty("名字")
    @NotBlank(message = "名称不能为空")
    private String name;

    @ApiModelProperty(value = "与患者的关系",required = false)
    private String relation;

    @ApiModelProperty(value = "患者id",required = false)
    private Integer patientId;

    @ApiModelProperty(value = "患者姓名",required = false)
    private String patientName;

}
