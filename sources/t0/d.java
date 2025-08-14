package t0;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

@RequiresApi
final class d implements Executor {

    /* renamed from: b  reason: collision with root package name */
    private static volatile Executor f14941b;

    /* renamed from: a  reason: collision with root package name */
    private final ExecutorService f14942a = Executors.newSingleThreadExecutor(new a());

    class a implements ThreadFactory {
        a() {
        }

        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setPriority(10);
            thread.setName("CameraX-camerax_high_priority");
            return thread;
        }
    }

    d() {
    }

    static Executor a() {
        if (f14941b != null) {
            return f14941b;
        }
        synchronized (d.class) {
            if (f14941b == null) {
                f14941b = new d();
            }
        }
        return f14941b;
    }

    public void execute(@NonNull Runnable runnable) {
        this.f14942a.execute(runnable);
    }
}
