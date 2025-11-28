package com.integration.provadormagico.infra.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class StaticResourceConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String outputPath = "C:/Users/emanu/OneDrive/Documentos/microservice nanoBanana/images/output/";

        System.out.println("📁 Pasta configurada: " + outputPath);

        registry.addResourceHandler("/static/**")
                .addResourceLocations("file:" + outputPath)
                .setCachePeriod(0);
    }
}