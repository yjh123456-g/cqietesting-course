package com.example.enmu;

import org.apache.commons.lang.StringUtils;

public enum RoleEnum {
    ADMIN("005888", "管理员"),
    DEPENDENTS("005111", "家属"),
    NURSE("005222", "护士"),
    PATIENT("005000", "患者");

    private String code;
    private String message;

    RoleEnum(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public static RoleEnum getByCode(String code) {
        for (RoleEnum item : RoleEnum.values()) {
            if (item.getCode().equalsIgnoreCase(code)) {
                return item;
            }
        }
        return null;
    }

    public static RoleEnum getByNum(String num) {
        for (RoleEnum item : RoleEnum.values()) {
            String code = "005"+ StringUtils.repeat(num, 3);
            if (item.getCode().equalsIgnoreCase(code)) {
                return item;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "RoleEnum{" +
                "code=" + code +
                ", message='" + message + '\'' +
                '}';
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
