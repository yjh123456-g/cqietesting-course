package com.example.weixin;

import lombok.Data;

/**
 * 微信返回值
 * @author WuJianQiang
 * @date : 2024/6/19
 */
@Data
public class WxCode2SessionResp {
    private String openid;//	string	用户唯一标识
    private String session_key;//	string	会话密钥
    private String unionid;//		string	用户在开放平台的唯一标识符，若当前小程序已绑定到微信开放平台帐号下会返回，详见 UnionID 机制说明。
    private String errcode;//		number	错误码
    private String errmsg;//		string	错误信息
}
