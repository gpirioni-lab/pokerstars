package t0;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RequiresApi;
import java.util.concurrent.ScheduledExecutorService;

@RequiresApi
final class f {

    /* renamed from: a  reason: collision with root package name */
    private static volatile ScheduledExecutorService f14948a;

    private f() {
    }

    static ScheduledExecutorService a() {
        if (f14948a != null) {
            return f14948a;
        }
        synchronized (f.class) {
            if (f14948a == null) {
                f14948a = new c(new Handler(Looper.getMainLooper()));
            }
        }
        return f14948a;
    }
}
