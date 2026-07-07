package com.deluce.backend.work.mapper;

import com.deluce.backend.work.entity.WorkHoursCell;
import com.mybatisflex.core.BaseMapper;
import com.mybatisflex.core.query.QueryWrapper;
import org.apache.ibatis.annotations.Mapper;

import static com.deluce.backend.work.entity.table.WorkHoursCellTableDef.WORK_HOURS_CELL;

@Mapper
public interface WorkHoursCellMapper extends BaseMapper<WorkHoursCell> {

    default void deleteByYear(int year) {
        deleteByQuery(QueryWrapper.create()
                .from(WORK_HOURS_CELL)
                .where(WORK_HOURS_CELL.CALENDAR_YEAR.eq(year)));
    }
}
