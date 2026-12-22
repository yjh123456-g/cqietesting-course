package com.example.common;

/*
 * 2023/2/7 17:48
 */
public enum DataDictionaryTypeEnum {

    ARTICLE_PUBLISHING_STATUS("000", "ARTICLE_PUBLISHING_STATUS", "推送文章状态"),
    RECORD_COMMUNICATION_STATUS("001", "RECORD_COMMUNICATION_STATUS", "随访记录沟通状态"),
    RECORD_STATUS("002","RECORD_STATUS","随访记录状态"),
    RECORD_TEMPLATE_TYPE("003","QUESTIONNAIRE_TEMPLATE_TYPE","随访记录模板类型"),
    RECORD_TEMPLATE_STATUS("004","RECORD_TEMPLATE_STATUS","随访记录模板状态"),
    BASE_USER_INFO_ROLE("005","BASE_USER_INFO_ROLE","用户表身份状态"),
    MISSION_TEMPLATE_TYPE("006","MISSION_TEMPLATE_TYPE","宣教表模板类型"),
    MISSION_TEMPLATE_STATUS("007","MISSION_TEMPLATE_STATUS","宣教模板状态"),
    PROBLEM_TYPE("008","PROBLEM_TYPE","随访记录问题类型"),
    NURSE_POSITION("009","NURSE_POSITION","护士职称类型"),
    LOGIN_TYPE("010","LOGIN_TYPE","登录类型"),

    POSTOPERATIVE_DIAGNOSIS("011","POSTOPERATIVE_DIAGNOSIS","术后诊断"),//诊断类型
    SURGICAL_PROCEDURE("012","SURGICAL_PROCEDURE","手术术式"),
    TYPE_OF_STOMA("013","TYPE_OF_STOMA","造口类型"),
    TYPE_OF_ETHNIC("014","TYPE_OF_ETHNIC","民族类型"),
    TYPE_OF_CARE_LEVEL("015","TYPE_OF_CARE_LEVEL","病患自理能力"),
    TYPE_OF_INSURANCE("016","TYPE_OF_INSURANCE","病患医保类型"),
    TYPE_OF_ANNUAL_INCOME("017","TYPE_OF_ANNUAL_INCOME","家庭收入情况"),
    TYPE_OF_DIAGNOSTIC("018","TYPE_OF_DIAGNOSTIC","诊断类型"),
    TYPE_OF_RECORD_FOLLOW_UP("019","TYPE_OF_RECORD_FOLLOW_UP","随访表生成间隔日期");

    @Override
    public String toString() {
        return "DataDictionaryTypeEnum{" +
                "code='" + code + '\'' +
                ", enumName='" + enumName + '\'' +
                ", message='" + message + '\'' +
                '}';
    }

    private final String code;
    private final String enumName;
    private final String message;


    private DataDictionaryTypeEnum(String code, String enumName, String message) {
        this.code = code;
        this.enumName = enumName;
        this.message = message;
    }

    public String getCode() {
        return this.code;
    }

    public String getEnumName() {
        return this.enumName;
    }

    public String getMessage() {
        return this.message;
    }

    public String code() {
        return this.code;
    }

    public String enumName() {
        return this.enumName;
    }

    public String message() {
        return this.message;
    }

}
