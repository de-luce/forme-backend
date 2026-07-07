package com.deluce.backend.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "for-me")
public class ForMeProperties {

    /**
     * 逗号分隔的 Origin，或 * 表示任意
     */
    private String corsOrigins = "*";
}
