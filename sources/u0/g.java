package u0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

@RequiresApi
abstract class g<V> implements ListenableFuture<V> {

    static class a<V> extends g<V> {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final Throwable f15367a;

        a(@NonNull Throwable th2) {
            this.f15367a = th2;
        }

        @Nullable
        public V get() throws ExecutionException {
            throw new ExecutionException(this.f15367a);
        }

        @NonNull
        public String toString() {
            return super.toString() + "[status=FAILURE, cause=[" + this.f15367a + "]]";
        }
    }

    static final class b<V> extends a<V> implements ScheduledFuture<V> {
        b(@NonNull Throwable th2) {
            super(th2);
        }

        /* renamed from: c */
        public int compareTo(@NonNull Delayed delayed) {
            return -1;
        }

        public long getDelay(@NonNull TimeUnit timeUnit) {
            return 0;
        }
    }

    static final class c<V> extends g<V> {

        /* renamed from: b  reason: collision with root package name */
        static final g<Object> f15368b = new c((Object) null);
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final V f15369a;

        c(@Nullable V v10) {
            this.f15369a = v10;
        }

        @Nullable
        public V get() {
            return this.f15369a;
        }

        public String toString() {
            return super.toString() + "[status=SUCCESS, result=[" + this.f15369a + "]]";
        }
    }

    g() {
    }

    public static <V> ListenableFuture<V> a() {
        return c.f15368b;
    }

    public void addListener(@NonNull Runnable runnable, @NonNull Executor executor) {
        i.g(runnable);
        i.g(executor);
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            e2.d("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e10);
        }
    }

    public boolean cancel(boolean z10) {
        return false;
    }

    @Nullable
    public abstract V get() throws ExecutionException;

    @Nullable
    public V get(long j10, @NonNull TimeUnit timeUnit) throws ExecutionException {
        i.g(timeUnit);
        return get();
    }

    public boolean isCancelled() {
        return false;
    }

    public boolean isDone() {
        return true;
    }
}
