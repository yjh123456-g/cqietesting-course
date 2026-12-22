package com.example.dto.basePatientDto;

import com.example.pojo.ImageResource;
import com.example.service.ImageResourceService;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
@ApiModel("患者基本信息dto")
public class  PatientInfoDto {
    @ApiModelProperty(value = "id",required = true)
    private Integer id;

    @ApiModelProperty(value = "电话号码",required = true)
    private String phoneNumber;

    @ApiModelProperty("患者姓名")
    private String patientName;

    @ApiModelProperty(value = "医院名",required = true)
    private String hospitalName;

    @ApiModelProperty(value = "地址",required = true)
    private String address;

    @ApiModelProperty(value = "头像地址")
    private ImageResource headUrl;

    @ApiModelProperty(value = "user表id",required = true)
    private Integer userId;

    @ApiModelProperty(value = "护士id",required = true)
    private Integer nurseId;

    @ApiModelProperty(value = "护士名称",required = true)
    private String nurseName;

    @ApiModelProperty(value = "护士电话",required = true)
    private String nursePhone;

    @ApiModelProperty(value = "随访状态",required = true)
    private boolean recordStatus;

    @ApiModelProperty(value = "家属列表（姓名 和 电话）",required = false)
    private List<dependentsDto> dependents;
    @Setter
    @Getter
    @ToString
    public static class dependentsDto{
        @ApiModelProperty(value = "家属id",required = true)
        private Integer id;

        @ApiModelProperty(value = "家属姓名",required = true)
        private String name;

        @ApiModelProperty(value = "家属电话",required = true)
        private String phoneNumber;
    }

}
