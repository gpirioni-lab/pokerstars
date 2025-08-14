package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.g0;
import androidx.core.util.i;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@RequiresApi
class q implements Executor {

    /* renamed from: c  reason: collision with root package name */
    private static final ThreadFactory f2683c = new a();

    /* renamed from: a  reason: collision with root package name */
    private final Object f2684a = new Object();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private ThreadPoolExecutor f2685b = b();

    class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicInteger f2686a = new AtomicInteger(0);

        a() {
        }

        public Thread newThread(@NonNull Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-core_camera_%d", new Object[]{Integer.valueOf(this.f2686a.getAndIncrement())}));
            return thread;
        }
    }

    q() {
    }

    private static ThreadPoolExecutor b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), f2683c);
        threadPoolExecutor.setRejectedExecutionHandler(new p());
        return threadPoolExecutor;
    }

    /* access modifiers changed from: package-private */
    public void c(@NonNull g0 g0Var) {
        ThreadPoolExecutor threadPoolExecutor;
        i.g(g0Var);
        synchronized (this.f2684a) {
            if (this.f2685b.isShutdown()) {
                this.f2685b = b();
            }
            threadPoolExecutor = this.f2685b;
        }
        int max = Math.max(1, g0Var.b().size());
        threadPoolExecutor.setMaximumPoolSize(max);
        threadPoolExecutor.setCorePoolSize(max);
    }

    public void execute(@NonNull Runnable runnable) {
        i.g(runnable);
        synchronized (this.f2684a) {
            this.f2685b.execute(runnable);
        }
    }
}
