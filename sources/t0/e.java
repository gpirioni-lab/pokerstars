package t0;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

@RequiresApi
final class e implements Executor {

    /* renamed from: b  reason: collision with root package name */
    private static volatile Executor f14944b;

    /* renamed from: a  reason: collision with root package name */
    private final ExecutorService f14945a = Executors.newFixedThreadPool(2, new a());

    class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicInteger f14946a = new AtomicInteger(0);

        a() {
        }

        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-camerax_io_%d", new Object[]{Integer.valueOf(this.f14946a.getAndIncrement())}));
            return thread;
        }
    }

    e() {
    }

    static Executor a() {
        if (f14944b != null) {
            return f14944b;
        }
        synchronized (e.class) {
            if (f14944b == null) {
                f14944b = new e();
            }
        }
        return f14944b;
    }

    public void execute(@NonNull Runnable runnable) {
        this.f14945a.execute(runnable);
    }
}
