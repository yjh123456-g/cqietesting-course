package com.example.dto.hospitalDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.models.auth.In;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * @Author caishan
 * @Data 2023/4/2 17:59
 * @Description 新增授权医院需要参数
 */
@ApiModel("授权医院需要参数")
@Data
public class HospitalBaseDto {
    @ApiModelProperty("ID")
    private Integer id;

    @ApiModelProperty("父节点ID")
    @NotBlank(message = "父节点ID不能为空")
    private Integer parentId;

    @ApiModelProperty("排序值")
    private Integer sort;

    @ApiModelProperty("层级编号")
    @NotBlank(message = "医院层级编号不能为空")
    private String code;

    @ApiModelProperty("医院名称")
    @NotBlank(message = "医院名称不能为空")
    private String name;

    @ApiModelProperty("医院logo")
    private String logoUrl;

    @ApiModelProperty("联系方式")
    @NotBlank(message = "联系方式不能为空")
    private String phoneNumber;

    @ApiModelProperty("地址")
    @NotBlank(message = "联系方式不能为空")
    private String address;

    @ApiModelProperty(value = "权限", hidden = true)
    private Integer authorized;

    @ApiModelProperty("挂号预约链接")
    private String link;

    @ApiModelProperty("授权起始日期")
    //@NotNull(message = "授权起始日期不能为空")
    private LocalDateTime authorizedBeginTime;

    @ApiModelProperty("授权结束日期")
    //@NotNull(message = "授权结束日期不能为空")
    private LocalDateTime authorizedEndTime;

    @ApiModelProperty("授权人")
    //@NotNull(message = "授权人不能为空")
    private String authorizedPerson;

    @ApiModelProperty(value = "授权状态：1启用，0禁用", hidden = true)
    private Boolean status;
}
