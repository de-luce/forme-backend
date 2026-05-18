package com.deluce.backend.watch.service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.deluce.backend.watch.entity.WatchEntry;
import com.deluce.backend.watch.mapper.WatchEntryMapper;
import java.util.List;
import java.util.UUID;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** 追番列表：对应 <code>/api/watch</code> */
@Service
public class WatchService {

    private static final Logger log = LogManager.getLogger(WatchService.class);

    private final WatchEntryMapper watchEntryMapper;

    public WatchService(WatchEntryMapper watchEntryMapper) {
        this.watchEntryMapper = watchEntryMapper;
    }

    public List<WatchEntry> list() {
        return watchEntryMapper.selectList(Wrappers.<WatchEntry>lambdaQuery().orderByDesc(WatchEntry::getUpdatedAt));
    }

    public WatchEntry getById(String id) {
        return id == null ? null : watchEntryMapper.selectById(id);
    }

    @Transactional
    public WatchEntry create(WatchEntry entry) {
        if (entry.getId() == null || entry.getId().isBlank()) {
            entry.setId(UUID.randomUUID().toString());
        }
        watchEntryMapper.insert(entry);
        log.debug("watch mapper insert id={}", entry.getId());
        return entry;
    }

    @Transactional
    public WatchEntry update(String id, WatchEntry incoming) {
        if (watchEntryMapper.selectById(id) == null) {
            log.warn("watch update miss id={}", id);
            return null;
        }
        incoming.setId(id);
        watchEntryMapper.updateById(incoming);
        log.debug("watch mapper update id={}", id);
        return watchEntryMapper.selectById(id);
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
