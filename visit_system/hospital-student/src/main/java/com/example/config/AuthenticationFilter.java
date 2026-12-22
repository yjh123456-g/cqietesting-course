package com.example.config;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.example.dto.baseUserDto.TokenDto;
import com.example.exception.CommonErrorCode;
import com.example.jwt.JwtUtil;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.pojo.BaseUserInfo;
import com.example.service.BaseUserInfoService;
import io.jsonwebtoken.Claims;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Stream;

/**
 * ClassName: AuthenticationFilter
 * description: 登录认证过滤
 * WebFilter和Filter是tomcat的，无法用spring的@ControllerAdvice拦截异常
 *
 * @author cyl
 * @Date: 2022/12/13 10:43
 * @since JDK 1.8
 */
@WebFilter(filterName = "authFilter", urlPatterns = "/**")
@Component
@Slf4j
public class AuthenticationFilter implements Filter {
    //记录登录在线得账号列表清单
    public static final Set<String> tokenOnlineList = new HashSet<>();

    @Autowired
    private BaseUserInfoService userInfoService;

    @Autowired
    private WebSocket webSocket;

    private static String[] STATIC_RESOURCE = {
            "/static",
            "/swagger",
            "/doc.html",
            "/webjars/",
            "/v2/api-docs",
            "/favicon.ico",
            "/download",
            "/login",
            "/pwd",
            "/upload",
            "/noauth",
            "enroll",
            "imageUpload",
            "index.html"
    };
    @SneakyThrows
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain filterChain) {
        HttpServletRequest req = (HttpServletRequest) request;
        // 获取uri
        String uri = req.getRequestURI();
        log.info("当前路径{}",uri);
        // 放行静态资源
        Boolean flag = Stream.of(STATIC_RESOURCE)
                .anyMatch(item-> uri.contains(item));
        if (flag || uri.equalsIgnoreCase("/")) {
            filterChain.doFilter(request,response);
            return;
        }
        //从header或者参数里获取token
        String token = req.getHeader("Authorization");
        if (StrUtil.isBlank(token)) {
            token = req.getParameter("token");
        }
        if (token != null) {
            //当前token已经退出 则提示不可用，需要登录
            if (token.equals("eyJhbGciOiJIUzI1NiJ9.eyJqdGkiOiIwMjFjZmNhYzJmZTg0MjVjOGJmMjYzY2Q3OTFhYmJjZCIsInN1YiI6IntcImlkXCI6MzIsXCJ1c2VySWRcIjo5NX0iLCJpc3MiOiJnY3h5IiwiaWF0IjoxNzE1NTIzMzcyLCJleHAiOjE3MTU1NjY1NzJ9.b6NDq5yX8B9dqRbdGA-8QE3n3hZ0f0pa3YnW8EHMBvE")){
                //测试用
                if (!tokenOnlineList.contains(token)){
                    tokenOnlineList.add(token);
                }
            }
            if (!tokenOnlineList.contains(token)) {
                loginResp(response, "token失效，请重新登录");
                return;
            }
            try {
                // 判断解析token
                Claims claims = JwtUtil.parseJWT(token);
                //获取账号主体--在登录的时候需要将登录账号放到token的信息载体里

                String content = claims.getSubject();

                if (content!=null) {
                    log.info("parse success");
                    TokenDto tokenDto = JSON.parseObject(content, TokenDto.class);
                    //设置上下文信息 可以是某一个值 也可以是某一个对象
                    BaseUserInfo user = userInfoService.getUserByUserId(tokenDto.getUserId());
                    if (user == null) {
                        loginResp(response, "用户不存在，请重新登录");
                    } else {
                        ThreadLocalTokenContextHolder.setUserDto(tokenDto.getId(),user.getId(),
                                                         user.getUserName(),user.getRole(),user.getHospitalId());
                        log.info(ThreadLocalTokenContextHolder.getUserDto().toString());
                        //正常 filter链继续
                        filterChain.doFilter(request, response);
                    }
                } else {
                    loginResp(response, "账号失效，重新登录");
                }
            } catch (Exception e) {
                log.error("token解析异常", e);
                loginResp(response, "token解析异常");
            }
        } else {
            loginResp(response, "token为空");
        }
    }

    //需要调到登录页的响应信息封装
    private void loginResp(ServletResponse response, String message) {
        String result = String.format("{\"success\":false, \"code\":\"%s\", \"message\":\"%s\"}",
                CommonErrorCode.LOGIN_ERROR.code(), message);
        try {
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            response.setCharacterEncoding("utf-8");
            response.getWriter().write(result);
        } catch (Exception e) {
            log.error("未知异常：", e);
        }
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }
}
