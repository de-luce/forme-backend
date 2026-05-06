package com.deluce.backend.service;

import java.io.IOException;
import java.util.Map;
import org.springframework.stereotype.Service;

/** 工时数据：对应 <code>/api/work/{year}</code> */
@Service
public class WorkService {

    private final JsonFileStorageService storage;

    public WorkService(JsonFileStorageService storage) {
        this.storage = storage;
    }

    public Map<String, Object> getYear(String year) throws IOException {
        return storage.readWorkYear(year);
    }

    public void putYear(String year, Map<String, Object> payload) throws IOException {
        storage.writeWorkYear(year, payload);
    }
}
