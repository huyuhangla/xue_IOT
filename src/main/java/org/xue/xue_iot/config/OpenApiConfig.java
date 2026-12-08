package org.xue.xue_iot.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
            // 文档信息
            Info info = new Info();
            info.setTitle("xue_IOT API");
            info.setVersion("1.0.0");
            info.setDescription("xue_IOT 博客系统接口文档");


            SecurityScheme scheme = new SecurityScheme();
            scheme.setType(SecurityScheme.Type.HTTP);
            scheme.setScheme("bearer");
            scheme.setBearerFormat("JWT");
            scheme.setIn(SecurityScheme.In.HEADER);
            scheme.setName("Authorization");

            Components components = new Components();
            components.addSecuritySchemes("Bearer Token", scheme);

            // 全局认证要求
            SecurityRequirement req = new SecurityRequirement();
            req.addList("Bearer Token");

            // 组装
            OpenAPI openAPI = new OpenAPI();
            openAPI.setInfo(info);
            openAPI.setComponents(components);
            openAPI.addSecurityItem(req);

            return openAPI;
        }
}