package com.example.dto.recordTemplateDto;

import com.example.dto.RecordProblemDto.SelectedProblemDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.util.List;

/*
 * 2023/2/22 22:41
 */
@Data
@ApiModel("创建或者修改模板需要的参数")
public class AddOrUpdateTemplateDto {

    @ApiModelProperty("模板id")
    private Long id;

    @ApiModelProperty("问卷标题")
    @NotBlank(message = "问卷标题不能为空")
    private String title;

    @ApiModelProperty("问卷描述")
    @NotBlank(message = "问卷描述不能为空")
    private String desc;

    @ApiModelProperty("问卷类型，003001：默认型[患者注册后要填写的类型]，003002：临时型[护士发布的临时问卷]")
    @NotBlank(message = "问卷类型不能为空")
    private String type;

    @ApiModelProperty("选择的问题集合")
    @Size(min = 1, message = "请选择至少一个问题")
    @Valid
    private List<SelectedProblemDto> problemList;

    @ApiModelProperty(value = "当前登录护士id", hidden = true)
    private Integer nurseId;
}
