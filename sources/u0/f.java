package u0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import u0.g;

@RequiresApi
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private static final j0.a<?, ?> f15360a = new b();

    class a implements a<I, O> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j0.a f15361a;

        a(j0.a aVar) {
            this.f15361a = aVar;
        }

        @NonNull
        public ListenableFuture<O> apply(I i10) {
            return f.h(this.f15361a.apply(i10));
        }
    }

    class b implements j0.a<Object, Object> {
        b() {
        }

        public Object apply(Object obj) {
            return obj;
        }
    }

    class c implements c<I> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a f15362a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ j0.a f15363b;

        c(c.a aVar, j0.a aVar2) {
            this.f15362a = aVar;
            this.f15363b = aVar2;
        }

        public void onFailure(@NonNull Throwable th2) {
            this.f15362a.f(th2);
        }

        public void onSuccess(@Nullable I i10) {
            try {
                this.f15362a.c(this.f15363b.apply(i10));
            } catch (Throwable th2) {
                this.f15362a.f(th2);
            }
        }
    }

    class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ListenableFuture f15364a;

        d(ListenableFuture listenableFuture) {
            this.f15364a = listenableFuture;
        }

        public void run() {
            this.f15364a.cancel(true);
        }
    }

    private static final class e<V> implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final Future<V> f15365a;

        /* renamed from: b  reason: collision with root package name */
        final c<? super V> f15366b;

        e(Future<V> future, c<? super V> cVar) {
            this.f15365a = future;
            this.f15366b = cVar;
        }

        public void run() {
            try {
                this.f15366b.onSuccess(f.d(this.f15365a));
            } catch (ExecutionException e10) {
                Throwable cause = e10.getCause();
                if (cause == null) {
                    this.f15366b.onFailure(e10);
                } else {
                    this.f15366b.onFailure(cause);
                }
            } catch (Error | RuntimeException e11) {
                this.f15366b.onFailure(e11);
            }
        }

        public String toString() {
            return e.class.getSimpleName() + "," + this.f15366b;
        }
    }

    public static <V> void b(@NonNull ListenableFuture<V> listenableFuture, @NonNull c<? super V> cVar, @NonNull Executor executor) {
        i.g(cVar);
        listenableFuture.addListener(new e(listenableFuture, cVar), executor);
    }

    @NonNull
    public static <V> ListenableFuture<List<V>> c(@NonNull Collection<? extends ListenableFuture<? extends V>> collection) {
        return new h(new ArrayList(collection), true, t0.a.a());
    }

    @Nullable
    public static <V> V d(@NonNull Future<V> future) throws ExecutionException {
        boolean isDone = future.isDone();
        i.j(isDone, "Future was expected to be done, " + future);
        return e(future);
    }

    @Nullable
    public static <V> V e(@NonNull Future<V> future) throws ExecutionException {
        V v10;
        boolean z10 = false;
        while (true) {
            try {
                v10 = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return v10;
    }

    @NonNull
    public static <V> ListenableFuture<V> f(@NonNull Throwable th2) {
        return new g.a(th2);
    }

    @NonNull
    public static <V> ScheduledFuture<V> g(@NonNull Throwable th2) {
        return new g.b(th2);
    }

    @NonNull
    public static <V> ListenableFuture<V> h(@Nullable V v10) {
        if (v10 == null) {
            return g.a();
        }
        return new g.c(v10);
    }

    @NonNull
    public static <V> ListenableFuture<V> j(@NonNull ListenableFuture<V> listenableFuture) {
        i.g(listenableFuture);
        if (listenableFuture.isDone()) {
            return listenableFuture;
        }
        return androidx.concurrent.futures.c.a(new e(listenableFuture));
    }

    public static <V> void k(@NonNull ListenableFuture<V> listenableFuture, @NonNull c.a<V> aVar) {
        l(listenableFuture, f15360a, aVar, t0.a.a());
    }

    public static <I, O> void l(@NonNull ListenableFuture<I> listenableFuture, @NonNull j0.a<? super I, ? extends O> aVar, @NonNull c.a<O> aVar2, @NonNull Executor executor) {
        m(true, listenableFuture, aVar, aVar2, executor);
    }

    /* access modifiers changed from: private */
    public static <I, O> void m(boolean z10, @NonNull ListenableFuture<I> listenableFuture, @NonNull j0.a<? super I, ? extends O> aVar, @NonNull c.a<O> aVar2, @NonNull Executor executor) {
        i.g(listenableFuture);
        i.g(aVar);
        i.g(aVar2);
        i.g(executor);
        b(listenableFuture, new c(aVar2, aVar), executor);
        if (z10) {
            aVar2.a(new d(listenableFuture), t0.a.a());
        }
    }

    @NonNull
    public static <V> ListenableFuture<List<V>> n(@NonNull Collection<? extends ListenableFuture<? extends V>> collection) {
        return new h(new ArrayList(collection), false, t0.a.a());
    }

    @NonNull
    public static <I, O> ListenableFuture<O> o(@NonNull ListenableFuture<I> listenableFuture, @NonNull j0.a<? super I, ? extends O> aVar, @NonNull Executor executor) {
        i.g(aVar);
        return p(listenableFuture, new a(aVar), executor);
    }

    @NonNull
    public static <I, O> ListenableFuture<O> p(@NonNull ListenableFuture<I> listenableFuture, @NonNull a<? super I, ? extends O> aVar, @NonNull Executor executor) {
        b bVar = new b(aVar, listenableFuture);
        listenableFuture.addListener(bVar, executor);
        return bVar;
    }
}
