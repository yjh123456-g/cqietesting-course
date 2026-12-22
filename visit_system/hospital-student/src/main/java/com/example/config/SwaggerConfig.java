package com.example.config;

import net.sf.jsqlparser.schema.Sequence;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.ParameterBuilder;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.schema.ModelRef;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.service.Parameter;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;

import java.util.ArrayList;
import java.util.List;

/**
 * 2023/1/30 21:23
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public Docket createDocket(){
        ParameterBuilder tokenPar = new ParameterBuilder();
        List<Parameter> pars = new ArrayList<>();
        tokenPar.name("Authorization").description("令牌").modelRef(new ModelRef("string")).parameterType("header").required(false).build();
        pars.add(tokenPar.build());

        return new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(apiInfo())
                .select()
                .apis(RequestHandlerSelectors.basePackage("com.example.controller"))
//                .build();
                .build().globalOperationParameters(pars);
    }
    private ApiInfo apiInfo(){
        // 作者信息
        Contact contact = new Contact(
                "aaa",
                "",
                "1974132847@qq.com"
        );

        return new ApiInfoBuilder()
                .title("造口手术项目接口文档")
                .description("swagger文档")
                .version("1.0")
                .contact(contact)
                .build();
    }
}
