package com.deluce.backend.entity.base;

import java.io.Serializable;

/**
 * 标记前后端 HTTP 载荷（成功体、错误体、健康检查等），便于在 {@code entity/base} 包内统一管理。
 */
public sealed interface BaseApi extends Serializable permits ApiSuccess, ApiError, HealthResponse {}
