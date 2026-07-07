package com.deluce.backend.work.entity;

import lombok.Data;

/** PUT 单日工时 JSON：<code>{"value":"8.30"}</code> */
@Data
public class WorkCellWriteRequest {

    private String value;
}
