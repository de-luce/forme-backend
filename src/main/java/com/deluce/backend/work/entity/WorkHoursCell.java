package com.deluce.backend.work.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("work_hours_cell")
public class WorkHoursCell {

    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("calendar_year")
    private Integer calendarYear;

    @TableField("month_num")
    private Integer monthNum;

    @TableField("day_num")
    private Integer dayNum;

    @TableField("hours_value")
    private String hoursValue;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getCalendarYear() {
        return calendarYear;
    }

    public void setCalendarYear(Integer calendarYear) {
        this.calendarYear = calendarYear;
    }

    public Integer getMonthNum() {
        return monthNum;
    }

    public void setMonthNum(Integer monthNum) {
        this.monthNum = monthNum;
    }

    public Integer getDayNum() {
        return dayNum;
    }

    public void setDayNum(Integer dayNum) {
        this.dayNum = dayNum;
    }

    public String getHoursValue() {
        return hoursValue;
    }

    public void setHoursValue(String hoursValue) {
        this.hoursValue = hoursValue;
    }
}
