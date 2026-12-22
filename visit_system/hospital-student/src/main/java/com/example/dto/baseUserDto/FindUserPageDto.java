package com.example.dto.baseUserDto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.extension.plugins.pagination.PageDTO;
import com.example.dto.base.RequestPageBase;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDateTime;

@Data
@ApiModel
public class FindUserPageDto {

    @ApiModelProperty("id")
    private Integer id;

    @ApiModelProperty("用户名")
    private String userName;

    @ApiModelProperty("医院名称")
    private String hospitalName;

    @ApiModelProperty("手机号")
    private String phoneNumber;
    @ApiModelProperty("创建时间")
    private LocalDateTime createTime;

    @ApiModelProperty("角色：005888为超级管理员，005000为用户,005111家属，005222为护士")
    private String role;

    @ApiModelProperty("状态：1为禁用 ，0为启用")
    private Integer status;
}
