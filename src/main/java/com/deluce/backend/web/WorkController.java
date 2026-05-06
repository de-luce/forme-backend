package com.deluce.backend.web;

import com.deluce.backend.entity.ApiError;
import com.deluce.backend.entity.ApiSuccess;
import com.deluce.backend.service.WorkService;
import com.deluce.backend.utils.YearValidation;
import java.io.IOException;
import java.util.Map;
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

    private final WorkService workService;

    public WorkController(WorkService workService) {
        this.workService = workService;
    }

    @GetMapping("/{year}")
    public Map<String, Object> getYear(@PathVariable String year) throws IOException {
        if (!YearValidation.isValidYear(year)) {
            return Map.of();
        }
        return workService.getYear(year);
    }

    @PutMapping("/{year}")
    public ResponseEntity<?> putYear(@PathVariable String year, @RequestBody Map<String, Object> body)
            throws IOException {
        if (!YearValidation.isValidYear(year)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError("Invalid year"));
        }
        if (body == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError("Body required"));
        }
        workService.putYear(year, body);
        return ResponseEntity.ok(new ApiSuccess(true));
    }
}
