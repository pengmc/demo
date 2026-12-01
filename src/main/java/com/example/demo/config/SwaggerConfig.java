package com.example.demo.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        // 定义安全方案名称
        final String securitySchemeName = "BearerAuth";

        return new OpenAPI()
                .info(new Info()
                        .title("我的项目 API 文档")
                        .version("1.0")
                        .description("这是一个带 JWT 认证的接口文档"))
                // 1. 全局应用安全要求（让所有接口默认都带锁）
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                // 2. 配置安全组件
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName, new SecurityScheme()
                                .name(securitySchemeName)
                                .type(SecurityScheme.Type.HTTP) // 类型为 HTTP
                                .scheme("bearer")               // 方案为 bearer
                                .bearerFormat("JWT")            // 格式为 JWT
                        ));
    }
}