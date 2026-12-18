package com.harishkannarao.ai.mcp.ticket.config;

import com.harishkannarao.ai.mcp.ticket.filter.ContentCachingLoggingFilter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;

import java.util.List;

@Configuration
public class FilterConfig {
    @Bean
    public FilterRegistrationBean<ContentCachingLoggingFilter> mcpReqResLoggingFilter(
            @Value("${spring.ai.mcp.server.modern.mcp-endpoint}")
            String mcpEndpoint) {
        FilterRegistrationBean<ContentCachingLoggingFilter> registration = new FilterRegistrationBean<>();
        registration.setFilter(new ContentCachingLoggingFilter());
        registration.setUrlPatterns(List.of(mcpEndpoint));
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE + 10);
        registration.setEnabled(true);
        return registration;
    }
}
