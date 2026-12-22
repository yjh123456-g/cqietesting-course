package com.example.service.impl;

import cn.hutool.json.JSONUtil;
import com.example.service.WxService;
import com.example.weixin.WxCode2SessionResp;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;

/**
 * @author WuJianQiang
 * @date : 2024/6/19
 */
//@Service
public class WxServiceImpl implements WxService {
    @Value("${weiXin.appId:wxfd6f5b6cff960e94}")
    private String appid;
    @Value("${weiXin.secret:bb355621d74b381b2b938087970d41d2}")
    private String appsecret;
    @Resource
    private RestTemplate restTemplate;

    @Override
    public WxCode2SessionResp getOpenidByCode(String code) {
        String code2SessionRespStr = restTemplate.getForObject("https://api.weixin.qq.com/sns/jscode2session?appid={APPID}&secret={SECRET}&js_code={JSCODE}&grant_type=authorization_code",
                String.class,
                appid,
                appsecret,
                code);
        WxCode2SessionResp code2SessionResp =JSONUtil.toBean(code2SessionRespStr, WxCode2SessionResp.class);
        return code2SessionResp;
    }
}
