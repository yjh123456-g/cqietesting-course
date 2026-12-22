package com.example.jwt;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * ClassName: ThreadUserDto
 * description: 本地线程 保存的用户信息
 *
 * @author wsy
 * @Date: 2022/12/13 11:36
 * @since JDK 1.8
 */
@Setter
@Getter
@ToString
public class ThreadUserDto {
    //用户id
    private Integer userId;
    //用户名称
    private String userName;
    //信息表id
    private Integer id;
    //权限
    private String role;

    //所在医院id
    private Integer hospitalId;
}
