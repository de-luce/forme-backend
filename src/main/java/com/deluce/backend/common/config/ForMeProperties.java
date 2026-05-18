package com.deluce.backend.common.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "for-me")
public class ForMeProperties {

    /**
     * 逗号分隔的 Origin，或 * 表示任意
     */
    private String corsOrigins = "*";

    public String getCorsOrigins() {
        return corsOrigins;
    }

    public void setCorsOrigins(String corsOrigins) {
        this.corsOrigins = corsOrigins;
    }
}
