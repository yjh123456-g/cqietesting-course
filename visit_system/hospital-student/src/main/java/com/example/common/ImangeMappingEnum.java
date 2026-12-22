package com.example.common;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.EnumSet;

@Getter
public enum ImangeMappingEnum {
    USER_HEAD("009001","用户头像"),
    NURSE_QRCODE("009002","护士二维码"),
    ACTIVE_COVER("009003","活动封面"),
    ACTIVE_CONTENT("009004","活动内容"),
    ESSAY_COVER("009005","护理知识封面"),
    ESSAY_CONTENT("009006","护理知识内容"),
    PATIENT_QRCODE("009007","患者二维码")
        ;
    private final String code;
    private final String name;
    private ImangeMappingEnum(String code,String name){
        this.code = code;
        this.name = name;
    }
}
