package com.deluce.backend.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "for-me")
public class ForMeProperties {

    /**
     * JSON 文件所在目录，例如 /home/Code 或 ./data
     */
    private String dataDir = "/home/Code";

    /**
     * 为空则不校验；否则须携带相同密钥
     */
    private String apiKey = "";

    /**
     * 逗号分隔的 Origin，或 * 表示任意
     */
    private String corsOrigins = "*";

    public String getDataDir() {
        return dataDir;
    }

    public void setDataDir(String dataDir) {
        this.dataDir = dataDir;
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public String getCorsOrigins() {
        return corsOrigins;
    }

    public void setCorsOrigins(String corsOrigins) {
        this.corsOrigins = corsOrigins;
    }
}
