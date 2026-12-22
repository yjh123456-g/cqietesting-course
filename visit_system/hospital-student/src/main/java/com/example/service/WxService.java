package com.example.service;

import com.example.weixin.WxCode2SessionResp;

/**
 * 微信服务
 * @author WuJianQiang
 * @date : 2024/6/19
 */
public interface WxService {
    /**
     * 使用code换取openid
     * @param code
     * @return
     */
    WxCode2SessionResp getOpenidByCode(String code);
}
