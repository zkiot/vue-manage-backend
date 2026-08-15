package com.zk.myapp.shared.infrastructure.logging;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebLoggingConfig implements WebMvcConfigurer {
    private final ApiAccessLogInterceptor apiAccessLogInterceptor;

    public WebLoggingConfig(ApiAccessLogInterceptor apiAccessLogInterceptor) {
        this.apiAccessLogInterceptor = apiAccessLogInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(apiAccessLogInterceptor)
                .addPathPatterns("/api/**");
    }
}
