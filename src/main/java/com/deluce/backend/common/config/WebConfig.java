package com.deluce.backend.common.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
@EnableConfigurationProperties(ForMeProperties.class)
public class WebConfig {

    @Bean
    public CorsFilter corsFilter(ForMeProperties props) {
        CorsConfiguration config = new CorsConfiguration();
        String origins = props.getCorsOrigins();
        if ("*".equals(origins)) {
            config.addAllowedOriginPattern("*");
        } else {
            for (String o : origins.split(",")) {
                String t = o.trim();
                if (!t.isEmpty()) {
                    config.addAllowedOrigin(t);
                }
            }
        }
        config.addAllowedHeader("*");
        config.addAllowedMethod("GET");
        config.addAllowedMethod("POST");
        config.addAllowedMethod("PUT");
        config.addAllowedMethod("DELETE");
        config.addAllowedMethod("OPTIONS");
        config.setAllowCredentials(false);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/api/**", config);
        return new CorsFilter(source);
    }
}
