package com.deluce.backend.work.service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.deluce.backend.work.entity.WorkHoursCell;
import com.deluce.backend.work.mapper.WorkHoursCellMapper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** 工时数据：对应 <code>/api/work</code> */
@Service
public class WorkService {

    private static final Logger log = LogManager.getLogger(WorkService.class);

    private final WorkHoursCellMapper workHoursCellMapper;

    public WorkService(WorkHoursCellMapper workHoursCellMapper) {
        this.workHoursCellMapper = workHoursCellMapper;
    }

    public Map<String, Object> getYear(int year) {
        List<WorkHoursCell> rows =
                workHoursCellMapper.selectList(
                        Wrappers.<WorkHoursCell>lambdaQuery().eq(WorkHoursCell::getCalendarYear, year));
        Map<String, Object> out = new HashMap<>();
        for (WorkHoursCell c : rows) {
            String key = year + "-" + c.getMonthNum() + "-" + c.getDayNum();
            out.put(key, c.getHoursValue());
        }
        return out;
    }

    @Transactional
    public void putYear(int year, Map<String, Object> payload) {
        workHoursCellMapper.deleteByYear(year);
        if (payload == null || payload.isEmpty()) {
            log.debug("work mapper putYear cleared year={}", year);
            return;
        }
        int n = 0;
        for (Map.Entry<String, Object> e : payload.entrySet()) {
            String hours = toHoursString(e.getValue());
            if (hours == null || hours.isEmpty()) {
                continue;
            }
            int[] md = parseDayKey(e.getKey(), year);
            if (md == null) {
                continue;
            }
            WorkHoursCell cell = new WorkHoursCell();
            cell.setCalendarYear(year);
            cell.setMonthNum(md[0]);
            cell.setDayNum(md[1]);
            cell.setHoursValue(hours);
            workHoursCellMapper.insert(cell);
            n++;
        }
        log.debug("work mapper putYear year={} insertedCells={}", year, n);
    }

    /**
     * 单日写入或清空：value 为空则删库中该日记录。
     */
    @Transactional
    public void upsertDay(int year, int month, int day, String hoursValue) {
        WorkHoursCell existing =
                workHoursCellMapper.selectOne(
                        Wrappers.<WorkHoursCell>lambdaQuery()
                                .eq(WorkHoursCell::getCalendarYear, year)
                                .eq(WorkHoursCell::getMonthNum, month)
                                .eq(WorkHoursCell::getDayNum, day));

        if (hoursValue == null || hoursValue.isEmpty()) {
            if (existing != null) {
                workHoursCellMapper.deleteById(existing.getId());
                log.debug("work mapper cell cleared y={} {}-{}", year, month, day);
            }
            return;
        }
        if (existing != null) {
            existing.setHoursValue(hoursValue);
            workHoursCellMapper.updateById(existing);
        } else {
            WorkHoursCell c = new WorkHoursCell();
            c.setCalendarYear(year);
            c.setMonthNum(month);
            c.setDayNum(day);
            c.setHoursValue(hoursValue);
            workHoursCellMapper.insert(c);
        }
        log.debug("work mapper cell upsert y={} {}-{} len={}", year, month, day, hoursValue.length());
    }

    @Transactional
    public boolean deleteDay(int year, int month, int day) {
        int rows =
                workHoursCellMapper.delete(
                        Wrappers.<WorkHoursCell>lambdaQuery()
                                .eq(WorkHoursCell::getCalendarYear, year)
                                .eq(WorkHoursCell::getMonthNum, month)
                                .eq(WorkHoursCell::getDayNum, day));
        log.debug("work mapper deleteDay y={} {}-{} rows={}", year, month, day, rows);
        return rows > 0;
    }

    private static int[] parseDayKey(String key, int expectedYear) {
        if (key == null) {
            return null;
        }
        String[] p = key.split("-");
        if (p.length != 3) {
            return null;
        }
        try {
            int yy = Integer.parseInt(p[0]);
            if (yy != expectedYear) {
                return null;
            }
            int m = Integer.parseInt(p[1]);
            int d = Integer.parseInt(p[2]);
            return new int[] {m, d};
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private static String toHoursString(Object v) {
        if (v == null) {
            return "";
        }
        if (v instanceof String s) {
            return s;
        }
        if (v instanceof Number n) {
            return String.valueOf(n);
        }
        return String.valueOf(v);
    }
}
