package com.deluce.backend.watch.service;

import com.deluce.backend.watch.entity.WatchEntry;
import com.deluce.backend.watch.mapper.WatchEntryMapper;
import com.mybatisflex.core.query.QueryWrapper;
import java.util.List;
import java.util.UUID;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static com.deluce.backend.watch.entity.table.WatchEntryTableDef.WATCH_ENTRY;

/** 追番列表：对应 <code>/api/watch</code> */
@Service
public class WatchService {

    private static final Logger log = LogManager.getLogger(WatchService.class);

    private final WatchEntryMapper watchEntryMapper;

    public WatchService(WatchEntryMapper watchEntryMapper) {
        this.watchEntryMapper = watchEntryMapper;
    }

    public List<WatchEntry> list() {
        return watchEntryMapper.selectListByQuery(QueryWrapper.create()
                .from(WATCH_ENTRY)
                .orderBy(WATCH_ENTRY.SORT_ORDER.asc(), WATCH_ENTRY.UPDATED_AT.desc()));
    }

    public WatchEntry getById(String id) {
        return id == null ? null : watchEntryMapper.selectOneById(id);
    }

    @Transactional
    public WatchEntry create(WatchEntry entry) {
        if (entry.getId() == null || entry.getId().isBlank()) {
            entry.setId(UUID.randomUUID().toString());
        }
        if (entry.getSortOrder() == null) {
            entry.setSortOrder(0);
        }
        watchEntryMapper.insert(entry);
        log.debug("watch mapper insert id={}", entry.getId());
        return entry;
    }

    @Transactional
    public WatchEntry update(String id, WatchEntry incoming) {
        if (watchEntryMapper.selectOneById(id) == null) {
            log.warn("watch update miss id={}", id);
            return null;
        }
        incoming.setId(id);
        watchEntryMapper.update(incoming);
        log.debug("watch mapper update id={}", id);
        return watchEntryMapper.selectOneById(id);
    }

    @Transactional
    public boolean delete(String id) {
        int n = watchEntryMapper.deleteById(id);
        log.debug("watch mapper delete id={} rows={}", id, n);
        return n > 0;
    }

    @Transactional
    public void replace(List<WatchEntry> entries) {
        watchEntryMapper.deleteAll();
        if (entries == null || entries.isEmpty()) {
            log.debug("watch mapper replace truncate only");
            return;
        }
        for (WatchEntry e : entries) {
            watchEntryMapper.insert(e);
        }
        log.debug("watch mapper replace inserted={}", entries.size());
    }
}
