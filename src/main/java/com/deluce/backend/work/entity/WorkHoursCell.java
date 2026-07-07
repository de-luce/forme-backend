package com.deluce.backend.work.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import lombok.Data;

@Data
@Table("work_hours_cell")
public class WorkHoursCell {

    @Id(keyType = KeyType.Auto)
    private Long id;
    @Column("calendar_year")
    private Integer calendarYear;
    @Column("month_num")
    private Integer monthNum;
    @Column("day_num")
    private Integer dayNum;
    @Column("hours_value")
    private String hoursValue;

}
