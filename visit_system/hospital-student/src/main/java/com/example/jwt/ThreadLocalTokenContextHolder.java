package com.example.jwt;


import lombok.ToString;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

/**
 * ClassName: ThreadLocalTokenContextHolder
 * description: token上下文管理
 *
 * @author wsy
 * @Date: 2022/12/8 9:42
 * @since JDK 1.8
 */
@ToString
public class ThreadLocalTokenContextHolder {
    //创建本地线程
    //private static final ThreadLocal<ThreadUserDto> contextHolder = new ThreadLocal<>();
    private static final Map<String, ThreadUserDto> contextHolder = new Hashtable<>();
    private static final String CURRENT_USER = "user";

    //获取本地线程的用户信息
    public static ThreadUserDto getUserDto() {
        //return contextHolder.get();
        return contextHolder.get(CURRENT_USER);
    }

    //设置本地线程的用户信息
    public static void setUserDto(Integer id,Integer userId,String userName,String role,Integer hospitalId ) {
        /*ThreadUserDto threadUserDto = new ThreadUserDto();
        threadUserDto.setUserId(userId);
        threadUserDto.setId(id);
        threadUserDto.setUserName(userName);
        threadUserDto.setRole(role);
        threadUserDto.setHospitalId(hospitalId);
        contextHolder.set(threadUserDto);*/
        ThreadUserDto threadUserDto = new ThreadUserDto();
        threadUserDto.setUserId(userId);
        threadUserDto.setId(id);
        threadUserDto.setUserName(userName);
        threadUserDto.setRole(role);
        threadUserDto.setHospitalId(hospitalId);
        contextHolder.put(CURRENT_USER, threadUserDto);
    }

    //清除本地线程中的内容
    public static void clearContext() {
        contextHolder.clear();
    }

}
