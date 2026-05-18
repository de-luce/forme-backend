package com.deluce.backend.work.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.deluce.backend.work.entity.WorkHoursCell;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface WorkHoursCellMapper extends BaseMapper<WorkHoursCell> {

    @Delete("DELETE FROM work_hours_cell WHERE calendar_year = #{year}")
    void deleteByYear(@Param("year") int year);
}
