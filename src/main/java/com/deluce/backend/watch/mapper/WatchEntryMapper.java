package com.deluce.backend.watch.mapper;

import com.deluce.backend.watch.entity.WatchEntry;
import com.mybatisflex.core.BaseMapper;
import com.mybatisflex.core.query.QueryWrapper;
import org.apache.ibatis.annotations.Mapper;

import static com.deluce.backend.watch.entity.table.WatchEntryTableDef.WATCH_ENTRY;

@Mapper
public interface WatchEntryMapper extends BaseMapper<WatchEntry> {

    default void deleteAll() {
        deleteByQuery(QueryWrapper.create().from(WATCH_ENTRY));
    }
}
