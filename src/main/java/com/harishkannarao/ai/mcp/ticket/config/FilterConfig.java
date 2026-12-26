package com.harishkannarao.ai.mcp.ticket.config;

import com.harishkannarao.ai.mcp.ticket.filter.AccessLoggingFilter;
import com.harishkannarao.ai.mcp.ticket.filter.RequestTracingFilter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;

import java.util.Collections;
import java.util.List;

@Configuration
public class FilterConfig {
    @Bean("requestTracingFilter")
    public FilterRegistrationBean<RequestTracingFilter> registerRequestTracingFilter() {
        FilterRegistrationBean<RequestTracingFilter> filterRegistrationBean = new FilterRegistrationBean<>(new RequestTracingFilter());
        filterRegistrationBean.setName(RequestTracingFilter.NAME);
        filterRegistrationBean.setOrder(Ordered.HIGHEST_PRECEDENCE);
        filterRegistrationBean.setUrlPatterns(Collections.singletonList(RequestTracingFilter.PATH));
        return filterRegistrationBean;
    }

    @Bean
    public FilterRegistrationBean<AccessLoggingFilter> mcpReqResLoggingFilter(
            @Value("${spring.ai.mcp.server.modern.mcp-endpoint}")
            String mcpEndpoint) {
        FilterRegistrationBean<AccessLoggingFilter> registration = new FilterRegistrationBean<>();
        registration.setFilter(new AccessLoggingFilter());
        registration.setUrlPatterns(List.of(mcpEndpoint));
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE + 1);
        registration.setEnabled(true);
        return registration;
    }
}
