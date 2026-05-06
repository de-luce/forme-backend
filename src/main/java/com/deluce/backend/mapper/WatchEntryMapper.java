package com.deluce.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.deluce.backend.entity.WatchEntry;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface WatchEntryMapper extends BaseMapper<WatchEntry> {

    @Delete("DELETE FROM watch_entry")
    void deleteAll();
}
