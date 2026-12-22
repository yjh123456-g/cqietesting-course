package com.example.dto.baseUserDto;


import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel("Token存储信息")
public class TokenDto {

    //患者id
    private Integer id;
    //userid
    private Integer userId;
}
