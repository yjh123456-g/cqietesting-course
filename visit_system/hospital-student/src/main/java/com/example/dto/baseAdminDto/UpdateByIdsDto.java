package com.example.dto.baseAdminDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.util.List;

import javax.validation.constraints.NotNull;
import java.util.HashMap;

@ApiModel("修改状态")
@Data
public class UpdateByIdsDto {
    @NotNull
    @ApiModelProperty("id和状态map")
    private List<Integer> ids;
}
