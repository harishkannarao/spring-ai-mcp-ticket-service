package com.harishkannarao.ai.mcp.ticket.config;

import com.harishkannarao.ai.mcp.ticket.filter.ContentCachingLoggingFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.env.Environment;

import java.util.List;

@Configuration
public class FilterConfig {
    @Bean
    public FilterRegistrationBean<ContentCachingLoggingFilter> mcpReqResLoggingFilter(
            Environment environment) {
        FilterRegistrationBean<ContentCachingLoggingFilter> registration = new FilterRegistrationBean<>();
        registration.setFilter(new ContentCachingLoggingFilter());
        registration.setUrlPatterns(List.of(environment.getRequiredProperty("spring.ai.mcp.server.modern.mcp-endpoint")));
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE + 10);
        registration.setEnabled(true);
        return registration;
    }
}
