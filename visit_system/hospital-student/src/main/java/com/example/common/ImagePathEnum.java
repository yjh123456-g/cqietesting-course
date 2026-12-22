package com.example.common;

import lombok.Getter;

/**
 * @Author caishan
 * @Data 2023/4/21 9:36
 * @Description
 */

@Getter
public enum ImagePathEnum {

    head("head", "用户头像"),
    qrCodeNurse("qrCodeNurse", "护士二维码"),
    activity("activity", "活动封面"),
    activityContent("activityContent", "活动内容"),
    knowledge("knowledge", "护理知识封面"),
    knowledgeContent("knowledgeContent", "护理知识内容"),
    qrCodePatient("qrCodePatient", "患者二维码"),
    hplogo("hplogo", "医院LOGO");
    private final String code;
    private final String name;

    private ImagePathEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }

    @Override
    public String toString() {
        return code;
    }
}
