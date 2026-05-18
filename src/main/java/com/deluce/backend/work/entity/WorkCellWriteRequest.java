package com.deluce.backend.work.entity;

/** PUT 单日工时 JSON：<code>{"value":"8.30"}</code> */
public class WorkCellWriteRequest {

    private String value;

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
