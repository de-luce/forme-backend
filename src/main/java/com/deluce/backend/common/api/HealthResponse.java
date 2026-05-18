package com.deluce.backend.common.api;

/** <code>GET /api/health</code>：ok + 当前连接的数据库名（从 JDBC URL 解析） */
public record HealthResponse(boolean ok, String database) implements BaseApi {}
