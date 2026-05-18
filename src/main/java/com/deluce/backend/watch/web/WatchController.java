package com.deluce.backend.watch.web;

import com.deluce.backend.common.api.ApiError;
import com.deluce.backend.common.api.ApiSuccess;
import com.deluce.backend.watch.entity.WatchEntry;
import com.deluce.backend.watch.service.WatchService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class WatchController {

    private static final Logger log = LogManager.getLogger(WatchController.class);

    private final WatchService watchService;
    private final ObjectMapper objectMapper;

    public WatchController(WatchService watchService, ObjectMapper objectMapper) {
        this.watchService = watchService;
        this.objectMapper = objectMapper;
    }

    /** 列表查询 */
    @GetMapping("/watch")
    public List<WatchEntry> list() {
        List<WatchEntry> rows = watchService.list();
        log.debug("watch list -> {} rows", rows.size());
        return rows;
    }

    /** 单条查询 */
    @GetMapping("/watch/{id}")
    public ResponseEntity<WatchEntry> getOne(@PathVariable String id) {
        WatchEntry e = watchService.getById(id);
        if (e == null) {
            log.warn("watch get miss id={}", id);
            return ResponseEntity.notFound().build();
        }
        log.debug("watch get id={} title={}", id, e.getTitle());
        return ResponseEntity.ok(e);
    }

    /** 新增 */
    @PostMapping("/watch")
    public ResponseEntity<?> create(@RequestBody WatchEntry body) {
        if (body == null || body.getTitle() == null || body.getTitle().isBlank()) {
            log.warn("watch create rejected: missing title");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError("title required"));
        }
        WatchEntry created = watchService.create(body);
        log.info("watch create ok id={} title={}", created.getId(), created.getTitle());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /** 单条全量更新 */
    @PutMapping("/watch/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @RequestBody WatchEntry body) {
        WatchEntry updated = watchService.update(id, body);
        if (updated == null) {
            log.warn("watch update miss id={}", id);
            return ResponseEntity.notFound().build();
        }
        log.info("watch update ok id={}", id);
        return ResponseEntity.ok(updated);
    }

    /** 删除一条 */
    @DeleteMapping("/watch/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        if (!watchService.delete(id)) {
            log.warn("watch delete miss id={}", id);
            return ResponseEntity.notFound().build();
        }
        log.info("watch delete ok id={}", id);
        return ResponseEntity.ok(new ApiSuccess(true));
    }

    /** 全量替换（导入/批量同步） */
    @PutMapping("/watch")
    public ResponseEntity<?> replaceAll(@RequestBody JsonNode body) {
        if (body == null || !body.isArray()) {
            log.warn("watch replace rejected: body must be array");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError("Body must be a JSON array"));
        }
        List<WatchEntry> list = objectMapper.convertValue(body, new TypeReference<List<WatchEntry>>() {});
        watchService.replace(list);
        log.info("watch replace bulk ok count={}", list.size());
        return ResponseEntity.ok(new ApiSuccess(true));
    }
}
