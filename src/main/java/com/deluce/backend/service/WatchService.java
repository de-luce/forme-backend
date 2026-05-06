package com.deluce.backend.service;

import com.fasterxml.jackson.databind.node.ArrayNode;
import java.io.IOException;
import org.springframework.stereotype.Service;

/** 追番列表：对应 <code>/api/watch</code> */
@Service
public class WatchService {

    private final JsonFileStorageService storage;

    public WatchService(JsonFileStorageService storage) {
        this.storage = storage;
    }

    public ArrayNode list() throws IOException {
        return storage.readWatch();
    }

    public void replace(ArrayNode body) throws IOException {
        storage.writeWatch(body);
    }
}
