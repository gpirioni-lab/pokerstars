package lg;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import qg.i;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private static ExecutorService f39263a = null;

    /* renamed from: b  reason: collision with root package name */
    private static int f39264b = 2;

    @FunctionalInterface
    public interface a {
        void a(@Nullable Throwable th2);
    }

    public static void c(@Nullable Runnable runnable, @Nullable a aVar) {
        try {
            g().execute(new g(runnable, aVar));
        } catch (Exception e10) {
            if (aVar != null) {
                aVar.a(e10);
            }
        }
    }

    public static void d(@Nullable String str, @Nullable Runnable runnable) {
        e(false, str, runnable);
    }

    public static void e(boolean z10, @Nullable String str, @Nullable Runnable runnable) {
        if (str == null) {
            str = "Source not provided";
        }
        c(runnable, new f(z10, str));
    }

    @NonNull
    public static Future<?> f(@NonNull Callable<?> callable) {
        return g().submit(callable);
    }

    private static synchronized ExecutorService g() {
        ExecutorService executorService;
        synchronized (h.class) {
            if (f39263a == null) {
                f39263a = Executors.newScheduledThreadPool(f39264b);
            }
            executorService = f39263a;
        }
        return executorService;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void h(boolean z10, String str, Throwable th2) {
        String localizedMessage = th2.getLocalizedMessage();
        if (localizedMessage == null) {
            localizedMessage = "No message provided.";
        }
        if (z10) {
            i.h(str, localizedMessage, th2);
            return;
        }
        i.b(str, localizedMessage, th2);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void i(Runnable runnable, a aVar) {
        if (runnable != null) {
            try {
                runnable.run();
            } catch (Throwable th2) {
                if (aVar != null) {
                    aVar.a(th2);
                }
            }
        }
    }

    public static void j(int i10) {
        if (i10 >= 2) {
            f39264b = i10;
        }
    }

    @Nullable
    public static ExecutorService k() {
        ExecutorService executorService = f39263a;
        if (executorService == null) {
            return null;
        }
        executorService.shutdown();
        ExecutorService executorService2 = f39263a;
        f39263a = null;
        return executorService2;
    }
}
