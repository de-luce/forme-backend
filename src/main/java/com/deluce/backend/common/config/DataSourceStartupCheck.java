package com.deluce.backend.common.config;

import java.sql.Connection;
import java.sql.SQLException;
import javax.sql.DataSource;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/** 启动时探测数据库，便于尽早发现连接/白名单/账号问题。 */
@Component
public class DataSourceStartupCheck implements ApplicationRunner {

    private static final Logger log = LogManager.getLogger(DataSourceStartupCheck.class);

    private final DataSource dataSource;

    public DataSourceStartupCheck(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void run(ApplicationArguments args) {
        try (Connection conn = dataSource.getConnection();
                var st = conn.createStatement()) {
            st.execute("SELECT 1");
            log.info("Database connection check passed");
        } catch (SQLException e) {
            log.error(
                    "Database connection check FAILED: {}. API calls that need MySQL will return errors until this is fixed.",
                    e.getMessage());
        }
    }
}
