package com.zk.myapp.shared.infrastructure.logging;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class ApiAccessLogInterceptor implements HandlerInterceptor {
    private static final Logger log = LoggerFactory.getLogger(ApiAccessLogInterceptor.class);
    private static final String START_TIME_ATTR = "api_access_start_time";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        request.setAttribute(START_TIME_ATTR, System.currentTimeMillis());
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        Object start = request.getAttribute(START_TIME_ATTR);
        long durationMs = start instanceof Long ? System.currentTimeMillis() - (Long) start : -1L;
        String query = request.getQueryString();
        String uri = query == null || query.isBlank() ? request.getRequestURI() : request.getRequestURI() + "?" + query;
        if (ex == null) {
            log.info("API {} {} -> {} ({} ms)", request.getMethod(), uri, response.getStatus(), durationMs);
            return;
        }
        log.error("API {} {} -> {} ({} ms), error={}", request.getMethod(), uri, response.getStatus(), durationMs, ex.getMessage());
    }
}
