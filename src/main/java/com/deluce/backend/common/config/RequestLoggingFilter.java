package com.deluce.backend.common.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * 记录每个 API 请求方法与耗时，便于排查前后端连接、CORS、代理问题。
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE + 10)
public class RequestLoggingFilter extends OncePerRequestFilter {

    private static final Logger log = LogManager.getLogger(RequestLoggingFilter.class);

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        long t0 = System.currentTimeMillis();
        try {
            filterChain.doFilter(request, response);
        } finally {
            long ms = System.currentTimeMillis() - t0;
            String uri = request.getRequestURI();
            int st = response.getStatus();
            if (st >= 500) {
                log.error("{} {} -> {} ({} ms)", request.getMethod(), uri, st, ms);
            } else if (st >= 400) {
                log.warn("{} {} -> {} ({} ms)", request.getMethod(), uri, st, ms);
            } else {
                log.info("{} {} -> {} ({} ms)", request.getMethod(), uri, st, ms);
            }
        }
    }
}
