package com.deluce.backend.common.api;

/** 通用成功体，例如 <code>{"ok":true}</code> */
public record ApiSuccess(boolean ok) implements BaseApi {}
