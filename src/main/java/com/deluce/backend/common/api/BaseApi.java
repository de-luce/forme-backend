package com.deluce.backend.common.api;

import java.io.Serializable;

/**
 * 标记通用 HTTP 载荷（成功体、错误体、健康检查等）。
 */
public sealed interface BaseApi extends Serializable permits ApiSuccess, ApiError, HealthResponse {}
