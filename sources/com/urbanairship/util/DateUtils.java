package com.urbanairship.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class DateUtils {

    /* renamed from: a  reason: collision with root package name */
    private static final SimpleDateFormat f38017a;

    /* renamed from: b  reason: collision with root package name */
    private static final SimpleDateFormat f38018b;

    /* renamed from: c  reason: collision with root package name */
    private static final Object f38019c = new Object();

    static {
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", locale);
        f38017a = simpleDateFormat;
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        f38018b = simpleDateFormat2;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    private DateUtils() {
    }

    @NonNull
    public static String createIso8601TimeStamp(long j10) {
        String format;
        synchronized (f38019c) {
            format = f38017a.format(new Date(j10));
        }
        return format;
    }

    public static long parseIso8601(@Nullable String str) throws ParseException {
        long time;
        if (str != null) {
            try {
                synchronized (f38019c) {
                    try {
                        time = f38017a.parse(str).getTime();
                    } catch (ParseException unused) {
                        return f38018b.parse(str).getTime();
                    }
                }
                return time;
            } catch (Exception e10) {
                throw new ParseException("Unexpected issue when attempting to parse " + str + " - " + e10.getMessage(), -1);
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            throw new ParseException("Unable to parse null timestamp", -1);
        }
    }

    public static long parseIso8601(@NonNull String str, long j10) {
        try {
            return parseIso8601(str);
        } catch (ParseException unused) {
            return j10;
        }
    }
}
