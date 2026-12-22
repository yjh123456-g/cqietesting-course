package com.example.service.common;

import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadUserDto;
import lombok.Data;

@Data
public class UserCheckUtil {

    public static boolean isAdminOrNurse(String role) {
        return role.equals("005222") || role.equals("005888");
    }

    /**
     * 校验当前登录用户权限
     *
     * @return
     */
    public static ThreadUserDto isAdminOrNurse(ThreadUserDto userDto) {
        BizAssertUtils.notNull(userDto, "当前登录用户不存在");
        BizAssertUtils.isTrue("005222".equals(userDto.getRole()) || "005888".equals(userDto.getRole()), "当前用户无权限");
        return userDto;
    }
}
