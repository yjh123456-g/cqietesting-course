package com.example;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

/**
 * 2023/1/30 21:21
 */
@SpringBootApplication
@EnableSwagger2
@MapperScan("com.example.mapper")
@EnableTransactionManagement
@EnableScheduling
public class ostomyApplication {
    public static void main(String[] args) {
        SpringApplication.run(ostomyApplication.class,args);
    }
}
