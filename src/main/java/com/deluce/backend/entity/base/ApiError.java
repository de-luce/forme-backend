package com.deluce.backend.entity.base;

/** 通用错误体，例如 <code>{"error":"..."}</code> */
public record ApiError(String error) implements BaseApi {}
