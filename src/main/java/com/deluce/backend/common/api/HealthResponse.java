package com.deluce.backend.common.api;

/**
 * <code>GET /api/health</code>：应用与数据库连通性。
 *
 * @param ok 整体是否健康（当前等同 {@code dbConnected}）
 * @param database JDBC URL 中的库名
 * @param dbConnected 是否成功执行 {@code SELECT 1}
 * @param detail 连接失败时的简要原因，成功时为 {@code null}
 */
public record HealthResponse(boolean ok, String database, boolean dbConnected, String detail) implements BaseApi {}
