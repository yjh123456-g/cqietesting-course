package com.example.dto.recordContentDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.List;


/**
 * @Author caishan
 * @Data 2023/3/26 21:29
 * @Description
 */
@ApiModel("患者填写情况需要参数")
@Data
public class AddUpdateContentDto {

    @ApiModelProperty("绑定的随访记录id")
    @NotNull(message = "绑定的随访记录id不能为空")
    private Integer bindRecord;

    @Valid
    @NotNull(message = "您还未进行填写或修改")
    @Size(min = 1, message = "您还未进行填写或修改")
    private List<BatchAddOrUpdateContentDto> batchList;
}
