package com.deluce.backend.web;

import com.deluce.backend.storage.JsonFileStorageService;
import java.io.IOException;
import java.util.Map;
import java.util.regex.Pattern;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/work")
public class WorkController {

    private static final Pattern YEAR = Pattern.compile("^\\d{4}$");

    private final JsonFileStorageService storage;

    public WorkController(JsonFileStorageService storage) {
        this.storage = storage;
    }

    @GetMapping("/{year}")
    public Map<String, Object> getYear(@PathVariable String year) throws IOException {
        if (!YEAR.matcher(year).matches()) {
            return Map.of();
        }
        return storage.readWorkYear(year);
    }

    @PutMapping("/{year}")
    public ResponseEntity<?> putYear(@PathVariable String year, @RequestBody Map<String, Object> body)
            throws IOException {
        if (!YEAR.matcher(year).matches()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "Invalid year"));
        }
        if (body == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "Body required"));
        }
        storage.writeWorkYear(year, body);
        return ResponseEntity.ok(Map.of("ok", true));
    }
}
