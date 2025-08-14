package com.urbanairship.util;

import android.os.SystemClock;
import androidx.annotation.NonNull;

public class Clock {
    @NonNull
    public static final Clock DEFAULT_CLOCK = new Clock();

    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }
}
