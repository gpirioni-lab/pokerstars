package com.urbanairship.util;

import android.net.TrafficStats;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class AirshipThreadFactory implements ThreadFactory {
    public static final AirshipThreadFactory DEFAULT_THREAD_FACTORY = new AirshipThreadFactory("UrbanAirship");
    public static final int THREAD_STATS_TAG = 11797;

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicInteger f37996b = new AtomicInteger(1);

    /* renamed from: a  reason: collision with root package name */
    private final String f37997a;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f37998a;

        a(Runnable runnable) {
            this.f37998a = runnable;
        }

        public void run() {
            TrafficStats.setThreadStatsTag(AirshipThreadFactory.THREAD_STATS_TAG);
            Runnable runnable = this.f37998a;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public AirshipThreadFactory(@NonNull String str) {
        this.f37997a = str;
    }

    @NonNull
    public Thread newThread(@Nullable Runnable runnable) {
        a aVar = new a(runnable);
        Thread thread = new Thread(aVar, this.f37997a + StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX + f37996b.getAndIncrement());
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        return thread;
    }
}
