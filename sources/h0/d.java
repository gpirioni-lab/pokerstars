package h0;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class d extends f {

    /* renamed from: a  reason: collision with root package name */
    private final Object f11552a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final ExecutorService f11553b = Executors.newFixedThreadPool(4, new a());
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private volatile Handler f11554c;

    class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicInteger f11555a = new AtomicInteger(0);

        a() {
        }

        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("arch_disk_io_" + this.f11555a.getAndIncrement());
            return thread;
        }
    }

    @RequiresApi
    private static class b {
        @NonNull
        public static Handler a(@NonNull Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    @NonNull
    private static Handler d(@NonNull Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return b.a(looper);
        }
        Class<Handler> cls = Handler.class;
        try {
            return cls.getDeclaredConstructor(new Class[]{Looper.class, Handler.Callback.class, Boolean.TYPE}).newInstance(new Object[]{looper, null, Boolean.TRUE});
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }

    public void a(@NonNull Runnable runnable) {
        this.f11553b.execute(runnable);
    }

    public boolean b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public void c(@NonNull Runnable runnable) {
        if (this.f11554c == null) {
            synchronized (this.f11552a) {
                if (this.f11554c == null) {
                    this.f11554c = d(Looper.getMainLooper());
                }
            }
        }
        this.f11554c.post(runnable);
    }
}
