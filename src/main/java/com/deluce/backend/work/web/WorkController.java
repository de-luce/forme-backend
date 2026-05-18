package com.deluce.backend.work.web;

import com.deluce.backend.common.api.ApiError;
import com.deluce.backend.common.api.ApiSuccess;
import com.deluce.backend.work.entity.WorkCellWriteRequest;
import com.deluce.backend.work.service.WorkService;
import com.deluce.backend.work.util.MonthDayValidation;
import com.deluce.backend.work.util.YearValidation;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/work")
public class WorkController {

    private static final Logger log = LogManager.getLogger(WorkController.class);

    private final WorkService workService;

    public WorkController(WorkService workService) {
        this.workService = workService;
    }

    /** 按年查询全部单元格 */
    @GetMapping("/{year}")
    public Map<String, Object> getYear(@PathVariable String year) {
        if (!YearValidation.isValidYear(year)) {
            log.warn("work getYear invalid year param={}", year);
            return Map.of();
        }
        Map<String, Object> map = workService.getYear(Integer.parseInt(year));
        log.debug("work getYear year={} cells={}", year, map.size());
        return map;
    }

    /** 按年全量覆盖（Excel 导入等） */
    @PutMapping("/{year}")
    public ResponseEntity<?> putYear(@PathVariable String year, @RequestBody Map<String, Object> body) {
        if (!YearValidation.isValidYear(year)) {
            log.warn("work putYear invalid year={}", year);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError("Invalid year"));
        }
        if (body == null) {
            log.warn("work putYear year={} rejected: empty body", year);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError("Body required"));
        }
        int y = Integer.parseInt(year);
        workService.putYear(y, body);
        log.info("work putYear bulk ok year={} payloadKeys={}", year, body.size());
        return ResponseEntity.ok(new ApiSuccess(true));
    }

    /** 单日写入：body <code>{"value":"8.30"}</code>；空字符串表示删除该日 */
    @PutMapping("/{year}/day/{month}/{day}")
    public ResponseEntity<?> putDay(
            @PathVariable String year,
            @PathVariable int month,
            @PathVariable int day,
            @RequestBody(required = false) WorkCellWriteRequest req) {
        if (!YearValidation.isValidYear(year)) {
            log.warn("work putDay invalid year={}", year);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError("Invalid year"));
        }
        int y = Integer.parseInt(year);
        if (!MonthDayValidation.isValidYmd(y, month, day)) {
            log.warn("work putDay invalid date y={} {}-{}", y, month, day);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError("Invalid month/day"));
        }
        String val = req != null ? req.getValue() : null;
        String trimmed = val == null ? "" : val.trim();
        workService.upsertDay(y, month, day, trimmed);
        log.debug(
                "work putDay ok y={} {}-{} clear={} len={}",
                y,
                month,
                day,
                trimmed.isEmpty(),
                trimmed.length());
        return ResponseEntity.ok(new ApiSuccess(true));
    }

    /** 删除某日工时 */
    @DeleteMapping("/{year}/day/{month}/{day}")
    public ResponseEntity<?> deleteDay(@PathVariable String year, @PathVariable int month, @PathVariable int day) {
        if (!YearValidation.isValidYear(year)) {
            log.warn("work deleteDay invalid year={}", year);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError("Invalid year"));
        }
        int y = Integer.parseInt(year);
        if (!MonthDayValidation.isValidYmd(y, month, day)) {
            log.warn("work deleteDay invalid date y={} {}-{}", y, month, day);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError("Invalid month/day"));
        }
        workService.deleteDay(y, month, day);
        log.debug("work deleteDay api y={} {}-{}", y, month, day);
        return ResponseEntity.ok(new ApiSuccess(true));
    }
}
