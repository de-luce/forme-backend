package com.deluce.backend.work.util;

import java.time.DateTimeException;
import java.time.LocalDate;

/** 校验路径中的月、日是否在该年有效 */
public final class MonthDayValidation {

    private MonthDayValidation() {}

    public static boolean isValidYmd(int year, int month, int day) {
        if (month < 1 || month > 12 || day < 1 || day > 31) {
            return false;
        }
        try {
            LocalDate.of(year, month, day);
            return true;
        } catch (DateTimeException e) {
            return false;
        }
    }
}
