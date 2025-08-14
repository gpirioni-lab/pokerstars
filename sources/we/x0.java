package we;

import android.app.ActivityManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class x0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final x0 f28810a = new x0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final m f28811b = o.a(a.f28812l);

    static final class a extends t implements Function0<Long> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f28812l = new a();

        a() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final Long invoke() {
            long j10;
            ActivityManager activityManager = (ActivityManager) f0.y0().getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                j10 = memoryInfo.totalMem / ((long) 1048576);
            } else {
                j10 = 512;
            }
            return Long.valueOf(j10);
        }
    }

    private x0() {
    }

    public static final long a() {
        return ((Number) f28811b.getValue()).longValue();
    }
}
