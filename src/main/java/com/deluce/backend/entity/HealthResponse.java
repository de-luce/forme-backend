package com.deluce.backend.entity;

/**
 * <code>GET /api/health</code> 响应
 */
public record HealthResponse(boolean ok, String dataDir) {
}
