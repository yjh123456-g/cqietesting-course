package com.example.dto.baseNurseDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("查询病人dto")
public class QueryPatientListDto {

    @ApiModelProperty("id")
    private Integer  id;

    @ApiModelProperty("名字")
    private String username;

    @ApiModelProperty("头像")
    private String headUrl;

    @ApiModelProperty("电话")
    private String phoneNumber;

    @ApiModelProperty("user表id")
    private Integer userId;
}
