package com.urbanairship.util;

import android.net.TrafficStats;
import android.os.HandlerThread;
import androidx.annotation.NonNull;

public class AirshipHandlerThread extends HandlerThread {
    public AirshipHandlerThread(@NonNull String str) {
        super(str);
    }

    public void run() {
        TrafficStats.setThreadStatsTag(AirshipThreadFactory.THREAD_STATS_TAG);
        super.run();
    }
}
