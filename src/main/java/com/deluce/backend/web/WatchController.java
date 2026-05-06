package com.deluce.backend.web;

import com.deluce.backend.storage.JsonFileStorageService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import java.io.IOException;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class WatchController {

    private final JsonFileStorageService storage;

    public WatchController(JsonFileStorageService storage) {
        this.storage = storage;
    }

    @GetMapping("/watch")
    public ArrayNode getWatch() throws IOException {
        return storage.readWatch();
    }

    @PutMapping("/watch")
    public ResponseEntity<?> putWatch(@RequestBody JsonNode body) throws IOException {
        if (body == null || !body.isArray()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "Body must be a JSON array"));
        }
        storage.writeWatch((ArrayNode) body);
        return ResponseEntity.ok(Map.of("ok", true));
    }
}
