package com.example.dto.dedicalDepartmentDto;

import com.example.dto.base.RequestPageBase;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.data.domain.jaxb.SpringDataJaxb;

/**
 * @Author caishan
 * @Data 2023/4/2 16:10
 * @Description 分页查询需要参数
 */
@Data
@ApiModel("分页查询需要参数")
public class DepartmentPageDto extends RequestPageBase {

    @ApiModelProperty("科室名称")
    private String name;

    @ApiModelProperty(value = "所属医院ID",hidden = true)
    private Integer hospitalId;

    @ApiModelProperty(value = "所属医院名称",hidden = true)
    private String hospitalName;

    @ApiModelProperty("护士长ID")
    private Integer nurseId;

    @ApiModelProperty("护士长")
    private String nurseName;
}
