package t0;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import u0.f;

@RequiresApi
final class c extends AbstractExecutorService implements ScheduledExecutorService {

    /* renamed from: b  reason: collision with root package name */
    private static ThreadLocal<ScheduledExecutorService> f14929b = new a();

    /* renamed from: a  reason: collision with root package name */
    private final Handler f14930a;

    class a extends ThreadLocal<ScheduledExecutorService> {
        a() {
        }

        /* renamed from: a */
        public ScheduledExecutorService initialValue() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return a.d();
            }
            if (Looper.myLooper() != null) {
                return new c(new Handler(Looper.myLooper()));
            }
            return null;
        }
    }

    class b implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f14931a;

        b(Runnable runnable) {
            this.f14931a = runnable;
        }

        /* renamed from: a */
        public Void call() {
            this.f14931a.run();
            return null;
        }
    }

    /* renamed from: t0.c$c  reason: collision with other inner class name */
    private static class C0200c<V> implements RunnableScheduledFuture<V> {

        /* renamed from: a  reason: collision with root package name */
        final AtomicReference<c.a<V>> f14933a = new AtomicReference<>((Object) null);

        /* renamed from: b  reason: collision with root package name */
        private final long f14934b;

        /* renamed from: c  reason: collision with root package name */
        private final Callable<V> f14935c;

        /* renamed from: d  reason: collision with root package name */
        private final ListenableFuture<V> f14936d;

        /* renamed from: t0.c$c$a */
        class a implements c.C0032c<V> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Handler f14937a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Callable f14938b;

            /* renamed from: t0.c$c$a$a  reason: collision with other inner class name */
            class C0201a implements Runnable {
                C0201a() {
                }

                public void run() {
                    if (C0200c.this.f14933a.getAndSet((Object) null) != null) {
                        a aVar = a.this;
                        aVar.f14937a.removeCallbacks(C0200c.this);
                    }
                }
            }

            a(Handler handler, Callable callable) {
                this.f14937a = handler;
                this.f14938b = callable;
            }

            public Object a(@NonNull c.a<V> aVar) throws RejectedExecutionException {
                aVar.a(new C0201a(), a.a());
                C0200c.this.f14933a.set(aVar);
                return "HandlerScheduledFuture-" + this.f14938b.toString();
            }
        }

        C0200c(Handler handler, long j10, Callable<V> callable) {
            this.f14934b = j10;
            this.f14935c = callable;
            this.f14936d = androidx.concurrent.futures.c.a(new a(handler, callable));
        }

        /* renamed from: a */
        public int compareTo(Delayed delayed) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
        }

        public boolean cancel(boolean z10) {
            return this.f14936d.cancel(z10);
        }

        public V get() throws ExecutionException, InterruptedException {
            return this.f14936d.get();
        }

        public long getDelay(TimeUnit timeUnit) {
            return timeUnit.convert(this.f14934b - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        public boolean isCancelled() {
            return this.f14936d.isCancelled();
        }

        public boolean isDone() {
            return this.f14936d.isDone();
        }

        public boolean isPeriodic() {
            return false;
        }

        public void run() {
            c.a andSet = this.f14933a.getAndSet((Object) null);
            if (andSet != null) {
                try {
                    andSet.c(this.f14935c.call());
                } catch (Exception e10) {
                    andSet.f(e10);
                }
            }
        }

        public V get(long j10, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f14936d.get(j10, timeUnit);
        }
    }

    c(@NonNull Handler handler) {
        this.f14930a = handler;
    }

    private RejectedExecutionException a() {
        return new RejectedExecutionException(this.f14930a + " is shutting down");
    }

    public boolean awaitTermination(long j10, @NonNull TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    public void execute(@NonNull Runnable runnable) {
        if (!this.f14930a.post(runnable)) {
            throw a();
        }
    }

    public boolean isShutdown() {
        return false;
    }

    public boolean isTerminated() {
        return false;
    }

    public ScheduledFuture<?> schedule(@NonNull Runnable runnable, long j10, @NonNull TimeUnit timeUnit) {
        return schedule(new b(runnable), j10, timeUnit);
    }

    @NonNull
    public ScheduledFuture<?> scheduleAtFixedRate(@NonNull Runnable runnable, long j10, long j11, @NonNull TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " does not yet support fixed-rate scheduling.");
    }

    @NonNull
    public ScheduledFuture<?> scheduleWithFixedDelay(@NonNull Runnable runnable, long j10, long j11, @NonNull TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " does not yet support fixed-delay scheduling.");
    }

    public void shutdown() {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @NonNull
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @NonNull
    public <V> ScheduledFuture<V> schedule(@NonNull Callable<V> callable, long j10, @NonNull TimeUnit timeUnit) {
        long uptimeMillis = SystemClock.uptimeMillis() + TimeUnit.MILLISECONDS.convert(j10, timeUnit);
        C0200c cVar = new C0200c(this.f14930a, uptimeMillis, callable);
        if (this.f14930a.postAtTime(cVar, uptimeMillis)) {
            return cVar;
        }
        return f.g(a());
    }
}
