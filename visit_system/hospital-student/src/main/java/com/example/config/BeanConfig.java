package com.example.config;

import com.example.common.SnowflakeUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Author caishan
 * @Data 2023/4/2 13:02
 */
@Configuration
public class BeanConfig {

    @Bean
    public SnowflakeUtils snowflakeUtils() {
        return new SnowflakeUtils();
    }
}
