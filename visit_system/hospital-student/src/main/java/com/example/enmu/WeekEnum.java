package com.example.enmu;

public enum WeekEnum {
    ZERO_WEEK(0, "零周，患者注册填写的"),
    ONE_WEEK(1, "一周"),
    THREE_WEEK(3, "三周"),
    SEVEN_WEEK(7, "七周"),
    ELEVEN_WEEK(11, "十一周"),
    TWENTY_THREE_WEEK(23, "二十三周");
    private Integer code;
    private String message;

    WeekEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    @Override
    public String toString() {
        return "WeekEnum{" +
                "code=" + code +
                ", message='" + message + '\'' +
                '}';
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
