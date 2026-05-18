package com.deluce.backend.work.util;

import java.util.regex.Pattern;

/** 路径参数年份等校验 */
public final class YearValidation {

    private static final Pattern YEAR = Pattern.compile("^\\d{4}$");

    private YearValidation() {}

    public static boolean isValidYear(String year) {
        return year != null && YEAR.matcher(year).matches();
    }
}
