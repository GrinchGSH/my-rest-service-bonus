package com.example.myrestservice.util;

import java.text.SimpleDateFormat;

/**
 * Утилитный класс для получения формата даты/времени.
 */
public class DateTimeUtil {

    private DateTimeUtil() {
    }

    public static SimpleDateFormat getCustomFormat() {
        return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
    }
}
