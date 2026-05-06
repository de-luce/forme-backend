package com.deluce.backend.web;

import com.deluce.backend.entity.ApiError;
import com.deluce.backend.entity.ApiSuccess;
import com.deluce.backend.service.WatchService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import java.io.IOException;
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

    private final WatchService watchService;

    public WatchController(WatchService watchService) {
        this.watchService = watchService;
    }

    @GetMapping("/watch")
    public ArrayNode getWatch() throws IOException {
        return watchService.list();
    }

    @PutMapping("/watch")
    public ResponseEntity<?> putWatch(@RequestBody JsonNode body) throws IOException {
        if (body == null || !body.isArray()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError("Body must be a JSON array"));
        }
        watchService.replace((ArrayNode) body);
        return ResponseEntity.ok(new ApiSuccess(true));
    }
}
