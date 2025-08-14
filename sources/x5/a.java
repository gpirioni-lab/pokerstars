package x5;

import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class a implements ExecutorService {

    /* renamed from: b  reason: collision with root package name */
    private static final long f16164b = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: c  reason: collision with root package name */
    private static volatile int f16165c;

    /* renamed from: a  reason: collision with root package name */
    private final ExecutorService f16166a;

    /* renamed from: x5.a$a  reason: collision with other inner class name */
    private static final class C0219a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private final String f16167a;

        /* renamed from: b  reason: collision with root package name */
        final b f16168b;

        /* renamed from: c  reason: collision with root package name */
        final boolean f16169c;

        /* renamed from: d  reason: collision with root package name */
        private int f16170d;

        /* renamed from: x5.a$a$a  reason: collision with other inner class name */
        class C0220a extends Thread {
            C0220a(Runnable runnable, String str) {
                super(runnable, str);
            }

            public void run() {
                Process.setThreadPriority(9);
                if (C0219a.this.f16169c) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    super.run();
                } catch (Throwable th2) {
                    C0219a.this.f16168b.a(th2);
                }
            }
        }

        C0219a(String str, b bVar, boolean z10) {
            this.f16167a = str;
            this.f16168b = bVar;
            this.f16169c = z10;
        }

        public synchronized Thread newThread(@NonNull Runnable runnable) {
            C0220a aVar;
            aVar = new C0220a(runnable, "glide-" + this.f16167a + "-thread-" + this.f16170d);
            this.f16170d = this.f16170d + 1;
            return aVar;
        }
    }

    public interface b {

        /* renamed from: a  reason: collision with root package name */
        public static final b f16172a = new C0221a();

        /* renamed from: b  reason: collision with root package name */
        public static final b f16173b;

        /* renamed from: c  reason: collision with root package name */
        public static final b f16174c = new c();

        /* renamed from: d  reason: collision with root package name */
        public static final b f16175d;

        /* renamed from: x5.a$b$a  reason: collision with other inner class name */
        class C0221a implements b {
            C0221a() {
            }

            public void a(Throwable th2) {
            }
        }

        /* renamed from: x5.a$b$b  reason: collision with other inner class name */
        class C0222b implements b {
            C0222b() {
            }

            public void a(Throwable th2) {
                if (th2 != null && Log.isLoggable("GlideExecutor", 6)) {
                    Log.e("GlideExecutor", "Request threw uncaught throwable", th2);
                }
            }
        }

        class c implements b {
            c() {
            }

            public void a(Throwable th2) {
                if (th2 != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th2);
                }
            }
        }

        static {
            C0222b bVar = new C0222b();
            f16173b = bVar;
            f16175d = bVar;
        }

        void a(Throwable th2);
    }

    @VisibleForTesting
    a(ExecutorService executorService) {
        this.f16166a = executorService;
    }

    public static int a() {
        if (f16165c == 0) {
            f16165c = Math.min(4, b.a());
        }
        return f16165c;
    }

    public static a b() {
        int i10;
        if (a() >= 4) {
            i10 = 2;
        } else {
            i10 = 1;
        }
        return c(i10, b.f16175d);
    }

    public static a c(int i10, b bVar) {
        return new a(new ThreadPoolExecutor(i10, i10, 0, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new C0219a("animation", bVar, true)));
    }

    public static a e() {
        return f(1, "disk-cache", b.f16175d);
    }

    public static a f(int i10, String str, b bVar) {
        return new a(new ThreadPoolExecutor(i10, i10, 0, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new C0219a(str, bVar, true)));
    }

    public static a g() {
        return h(a(), "source", b.f16175d);
    }

    public static a h(int i10, String str, b bVar) {
        return new a(new ThreadPoolExecutor(i10, i10, 0, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new C0219a(str, bVar, false)));
    }

    public static a i() {
        return new a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f16164b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new C0219a("source-unlimited", b.f16175d, false)));
    }

    public boolean awaitTermination(long j10, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f16166a.awaitTermination(j10, timeUnit);
    }

    public void execute(@NonNull Runnable runnable) {
        this.f16166a.execute(runnable);
    }

    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f16166a.invokeAll(collection);
    }

    @NonNull
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException, ExecutionException {
        return this.f16166a.invokeAny(collection);
    }

    public boolean isShutdown() {
        return this.f16166a.isShutdown();
    }

    public boolean isTerminated() {
        return this.f16166a.isTerminated();
    }

    public void shutdown() {
        this.f16166a.shutdown();
    }

    @NonNull
    public List<Runnable> shutdownNow() {
        return this.f16166a.shutdownNow();
    }

    @NonNull
    public Future<?> submit(@NonNull Runnable runnable) {
        return this.f16166a.submit(runnable);
    }

    public String toString() {
        return this.f16166a.toString();
    }

    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection, long j10, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f16166a.invokeAll(collection, j10, timeUnit);
    }

    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection, long j10, @NonNull TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return this.f16166a.invokeAny(collection, j10, timeUnit);
    }

    @NonNull
    public <T> Future<T> submit(@NonNull Runnable runnable, T t10) {
        return this.f16166a.submit(runnable, t10);
    }

    public <T> Future<T> submit(@NonNull Callable<T> callable) {
        return this.f16166a.submit(callable);
    }
}
