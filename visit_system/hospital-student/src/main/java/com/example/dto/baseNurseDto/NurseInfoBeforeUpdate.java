package com.example.dto.baseNurseDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@ApiModel("护士修改前信息")
public class NurseInfoBeforeUpdate {
    @ApiModelProperty(value = "护士表id",required = true)
    private Integer id;

    @ApiModelProperty(value = "用户表id ",required = true)
    private Integer userId;

    @ApiModelProperty(value = "所属医院名称",required = true)
    private String hospitalName;

    @ApiModelProperty(value = "姓名",required = true)
    private String nurseName;

    @ApiModelProperty(value = "年龄",required = true)
    private Integer age;

    @ApiModelProperty(value = "性别，1男，0女",required = true)
    private Boolean sex;

    @ApiModelProperty(value = "联系方式",required = true)
    private String phoneNumber;

    @ApiModelProperty(value = "状态，1启用，0禁用",required = true)
    private Boolean status;

}
