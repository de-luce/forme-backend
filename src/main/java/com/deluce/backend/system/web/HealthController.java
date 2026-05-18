package com.deluce.backend.system.web;

import com.deluce.backend.common.api.HealthResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthController {

    private static final Logger log = LogManager.getLogger(HealthController.class);

    private final String jdbcUrl;

    public HealthController(@Value("${spring.datasource.url}") String jdbcUrl) {
        this.jdbcUrl = jdbcUrl;
    }

    @GetMapping("/health")
    public HealthResponse health() {
        String db = extractDatabaseName(jdbcUrl);
        log.debug("health ok database={}", db);
        return new HealthResponse(true, db);
    }

    /** 从 JDBC URL 中取出库名（如 <code>jdbc:mysql://host:3306/forme?...</code> → forme） */
    static String extractDatabaseName(String url) {
        if (url == null || url.isEmpty()) {
            return "";
        }
        int q = url.indexOf('?');
        String path = q > 0 ? url.substring(0, q) : url;
        int slash = path.lastIndexOf('/');
        if (slash < 0 || slash >= path.length() - 1) {
            return path;
        }
        return path.substring(slash + 1);
    }
}
