package com.deluce.backend.system.web;

import com.deluce.backend.common.api.HealthResponse;
import java.sql.Connection;
import java.sql.SQLException;
import javax.sql.DataSource;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthController {

    private static final Logger log = LogManager.getLogger(HealthController.class);

    private final DataSource dataSource;
    private final String jdbcUrl;

    public HealthController(DataSource dataSource, @Value("${spring.datasource.url}") String jdbcUrl) {
        this.dataSource = dataSource;
        this.jdbcUrl = jdbcUrl;
    }

    @GetMapping("/health")
    public ResponseEntity<HealthResponse> health() {
        String db = extractDatabaseName(jdbcUrl);
        try {
            pingDatabase();
            log.debug("health ok database={}", db);
            return ResponseEntity.ok(new HealthResponse(true, db, true, null));
        } catch (SQLException e) {
            String detail = shorten(e);
            log.warn("health db unreachable database={} reason={}", db, detail);
            HealthResponse body = new HealthResponse(false, db, false, detail);
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(body);
        }
    }

    private void pingDatabase() throws SQLException {
        try (Connection conn = dataSource.getConnection();
                var st = conn.createStatement()) {
            st.execute("SELECT 1");
        }
    }

    private static String shorten(SQLException e) {
        String msg = e.getMessage();
        if (msg == null || msg.isBlank()) {
            return e.getClass().getSimpleName();
        }
        int nl = msg.indexOf('\n');
        return nl > 0 ? msg.substring(0, nl).trim() : msg.trim();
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
