package u0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@RequiresApi
public class d<V> implements ListenableFuture<V> {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ListenableFuture<V> f15356a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    c.a<V> f15357b;

    class a implements c.C0032c<V> {
        a() {
        }

        public Object a(@NonNull c.a<V> aVar) {
            boolean z10;
            if (d.this.f15357b == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            i.j(z10, "The result can only set once!");
            d.this.f15357b = aVar;
            return "FutureChain[" + d.this + "]";
        }
    }

    d(@NonNull ListenableFuture<V> listenableFuture) {
        this.f15356a = (ListenableFuture) i.g(listenableFuture);
    }

    @NonNull
    public static <V> d<V> a(@NonNull ListenableFuture<V> listenableFuture) {
        if (listenableFuture instanceof d) {
            return (d) listenableFuture;
        }
        return new d<>(listenableFuture);
    }

    public void addListener(@NonNull Runnable runnable, @NonNull Executor executor) {
        this.f15356a.addListener(runnable, executor);
    }

    /* access modifiers changed from: package-private */
    public boolean b(@Nullable V v10) {
        c.a<V> aVar = this.f15357b;
        if (aVar != null) {
            return aVar.c(v10);
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean c(@NonNull Throwable th2) {
        c.a<V> aVar = this.f15357b;
        if (aVar != null) {
            return aVar.f(th2);
        }
        return false;
    }

    public boolean cancel(boolean z10) {
        return this.f15356a.cancel(z10);
    }

    @NonNull
    public final <T> d<T> d(@NonNull j0.a<? super V, T> aVar, @NonNull Executor executor) {
        return (d) f.o(this, aVar, executor);
    }

    @NonNull
    public final <T> d<T> e(@NonNull a<? super V, T> aVar, @NonNull Executor executor) {
        return (d) f.p(this, aVar, executor);
    }

    @Nullable
    public V get() throws InterruptedException, ExecutionException {
        return this.f15356a.get();
    }

    public boolean isCancelled() {
        return this.f15356a.isCancelled();
    }

    public boolean isDone() {
        return this.f15356a.isDone();
    }

    @Nullable
    public V get(long j10, @NonNull TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return this.f15356a.get(j10, timeUnit);
    }

    d() {
        this.f15356a = c.a(new a());
    }
}
