package u0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

@RequiresApi
class h<V> implements ListenableFuture<List<V>> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    List<? extends ListenableFuture<? extends V>> f15370a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    List<V> f15371b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f15372c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final AtomicInteger f15373d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final ListenableFuture<List<V>> f15374e = androidx.concurrent.futures.c.a(new a());

    /* renamed from: f  reason: collision with root package name */
    c.a<List<V>> f15375f;

    class a implements c.C0032c<List<V>> {
        a() {
        }

        public Object a(@NonNull c.a<List<V>> aVar) {
            boolean z10;
            if (h.this.f15375f == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            i.j(z10, "The result can only set once!");
            h.this.f15375f = aVar;
            return "ListFuture[" + this + "]";
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            h hVar = h.this;
            hVar.f15371b = null;
            hVar.f15370a = null;
        }
    }

    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f15378a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ListenableFuture f15379b;

        c(int i10, ListenableFuture listenableFuture) {
            this.f15378a = i10;
            this.f15379b = listenableFuture;
        }

        public void run() {
            h.this.e(this.f15378a, this.f15379b);
        }
    }

    h(@NonNull List<? extends ListenableFuture<? extends V>> list, boolean z10, @NonNull Executor executor) {
        this.f15370a = (List) i.g(list);
        this.f15371b = new ArrayList(list.size());
        this.f15372c = z10;
        this.f15373d = new AtomicInteger(list.size());
        d(executor);
    }

    private void a() throws InterruptedException {
        List<? extends ListenableFuture<? extends V>> list = this.f15370a;
        if (list != null && !isDone()) {
            for (ListenableFuture listenableFuture : list) {
                while (true) {
                    if (!listenableFuture.isDone()) {
                        try {
                            listenableFuture.get();
                        } catch (Error e10) {
                            throw e10;
                        } catch (InterruptedException e11) {
                            throw e11;
                        } catch (Throwable unused) {
                            if (this.f15372c) {
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    private void d(@NonNull Executor executor) {
        addListener(new b(), t0.a.a());
        if (this.f15370a.isEmpty()) {
            this.f15375f.c(new ArrayList(this.f15371b));
            return;
        }
        for (int i10 = 0; i10 < this.f15370a.size(); i10++) {
            this.f15371b.add((Object) null);
        }
        List<? extends ListenableFuture<? extends V>> list = this.f15370a;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ListenableFuture listenableFuture = (ListenableFuture) list.get(i11);
            listenableFuture.addListener(new c(i11, listenableFuture), executor);
        }
    }

    public void addListener(@NonNull Runnable runnable, @NonNull Executor executor) {
        this.f15374e.addListener(runnable, executor);
    }

    @Nullable
    /* renamed from: b */
    public List<V> get() throws InterruptedException, ExecutionException {
        a();
        return this.f15374e.get();
    }

    /* renamed from: c */
    public List<V> get(long j10, @NonNull TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return this.f15374e.get(j10, timeUnit);
    }

    public boolean cancel(boolean z10) {
        List<? extends ListenableFuture<? extends V>> list = this.f15370a;
        if (list != null) {
            for (ListenableFuture cancel : list) {
                cancel.cancel(z10);
            }
        }
        return this.f15374e.cancel(z10);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Missing exception handler attribute for start block: B:54:0x00ba */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(int r7, @androidx.annotation.NonNull java.util.concurrent.Future<? extends V> r8) {
        /*
            r6 = this;
            java.lang.String r0 = "Less than 0 remaining futures"
            java.util.List<V> r1 = r6.f15371b
            boolean r2 = r6.isDone()
            if (r2 != 0) goto L_0x0104
            if (r1 != 0) goto L_0x000e
            goto L_0x0104
        L_0x000e:
            r2 = 1
            r3 = 0
            boolean r4 = r8.isDone()     // Catch:{ CancellationException -> 0x00ba, ExecutionException -> 0x0091, RuntimeException -> 0x006c, Error -> 0x004b }
            java.lang.String r5 = "Tried to set value from future which is not done"
            androidx.core.util.i.j(r4, r5)     // Catch:{ CancellationException -> 0x00ba, ExecutionException -> 0x0091, RuntimeException -> 0x006c, Error -> 0x004b }
            java.lang.Object r8 = u0.f.e(r8)     // Catch:{ CancellationException -> 0x00ba, ExecutionException -> 0x0091, RuntimeException -> 0x006c, Error -> 0x004b }
            r1.set(r7, r8)     // Catch:{ CancellationException -> 0x00ba, ExecutionException -> 0x0091, RuntimeException -> 0x006c, Error -> 0x004b }
            java.util.concurrent.atomic.AtomicInteger r7 = r6.f15373d
            int r7 = r7.decrementAndGet()
            if (r7 < 0) goto L_0x0029
            goto L_0x002a
        L_0x0029:
            r2 = 0
        L_0x002a:
            androidx.core.util.i.j(r2, r0)
            if (r7 != 0) goto L_0x00dd
            java.util.List<V> r7 = r6.f15371b
            if (r7 == 0) goto L_0x003f
            androidx.concurrent.futures.c$a<java.util.List<V>> r8 = r6.f15375f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r7)
        L_0x003a:
            r8.c(r0)
            goto L_0x00dd
        L_0x003f:
            boolean r7 = r6.isDone()
            androidx.core.util.i.i(r7)
            goto L_0x00dd
        L_0x0048:
            r7 = move-exception
            goto L_0x00de
        L_0x004b:
            r7 = move-exception
            androidx.concurrent.futures.c$a<java.util.List<V>> r8 = r6.f15375f     // Catch:{ all -> 0x0048 }
            r8.f(r7)     // Catch:{ all -> 0x0048 }
            java.util.concurrent.atomic.AtomicInteger r7 = r6.f15373d
            int r7 = r7.decrementAndGet()
            if (r7 < 0) goto L_0x005a
            goto L_0x005b
        L_0x005a:
            r2 = 0
        L_0x005b:
            androidx.core.util.i.j(r2, r0)
            if (r7 != 0) goto L_0x00dd
            java.util.List<V> r7 = r6.f15371b
            if (r7 == 0) goto L_0x003f
            androidx.concurrent.futures.c$a<java.util.List<V>> r8 = r6.f15375f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r7)
            goto L_0x003a
        L_0x006c:
            r7 = move-exception
            boolean r8 = r6.f15372c     // Catch:{ all -> 0x0048 }
            if (r8 == 0) goto L_0x0076
            androidx.concurrent.futures.c$a<java.util.List<V>> r8 = r6.f15375f     // Catch:{ all -> 0x0048 }
            r8.f(r7)     // Catch:{ all -> 0x0048 }
        L_0x0076:
            java.util.concurrent.atomic.AtomicInteger r7 = r6.f15373d
            int r7 = r7.decrementAndGet()
            if (r7 < 0) goto L_0x007f
            goto L_0x0080
        L_0x007f:
            r2 = 0
        L_0x0080:
            androidx.core.util.i.j(r2, r0)
            if (r7 != 0) goto L_0x00dd
            java.util.List<V> r7 = r6.f15371b
            if (r7 == 0) goto L_0x003f
            androidx.concurrent.futures.c$a<java.util.List<V>> r8 = r6.f15375f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r7)
            goto L_0x003a
        L_0x0091:
            r7 = move-exception
            boolean r8 = r6.f15372c     // Catch:{ all -> 0x0048 }
            if (r8 == 0) goto L_0x009f
            androidx.concurrent.futures.c$a<java.util.List<V>> r8 = r6.f15375f     // Catch:{ all -> 0x0048 }
            java.lang.Throwable r7 = r7.getCause()     // Catch:{ all -> 0x0048 }
            r8.f(r7)     // Catch:{ all -> 0x0048 }
        L_0x009f:
            java.util.concurrent.atomic.AtomicInteger r7 = r6.f15373d
            int r7 = r7.decrementAndGet()
            if (r7 < 0) goto L_0x00a8
            goto L_0x00a9
        L_0x00a8:
            r2 = 0
        L_0x00a9:
            androidx.core.util.i.j(r2, r0)
            if (r7 != 0) goto L_0x00dd
            java.util.List<V> r7 = r6.f15371b
            if (r7 == 0) goto L_0x003f
            androidx.concurrent.futures.c$a<java.util.List<V>> r8 = r6.f15375f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r7)
            goto L_0x003a
        L_0x00ba:
            boolean r7 = r6.f15372c     // Catch:{ all -> 0x0048 }
            if (r7 == 0) goto L_0x00c1
            r6.cancel(r3)     // Catch:{ all -> 0x0048 }
        L_0x00c1:
            java.util.concurrent.atomic.AtomicInteger r7 = r6.f15373d
            int r7 = r7.decrementAndGet()
            if (r7 < 0) goto L_0x00ca
            goto L_0x00cb
        L_0x00ca:
            r2 = 0
        L_0x00cb:
            androidx.core.util.i.j(r2, r0)
            if (r7 != 0) goto L_0x00dd
            java.util.List<V> r7 = r6.f15371b
            if (r7 == 0) goto L_0x003f
            androidx.concurrent.futures.c$a<java.util.List<V>> r8 = r6.f15375f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r7)
            goto L_0x003a
        L_0x00dd:
            return
        L_0x00de:
            java.util.concurrent.atomic.AtomicInteger r8 = r6.f15373d
            int r8 = r8.decrementAndGet()
            if (r8 < 0) goto L_0x00e7
            goto L_0x00e8
        L_0x00e7:
            r2 = 0
        L_0x00e8:
            androidx.core.util.i.j(r2, r0)
            if (r8 != 0) goto L_0x0103
            java.util.List<V> r8 = r6.f15371b
            if (r8 == 0) goto L_0x00fc
            androidx.concurrent.futures.c$a<java.util.List<V>> r0 = r6.f15375f
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r8)
            r0.c(r1)
            goto L_0x0103
        L_0x00fc:
            boolean r8 = r6.isDone()
            androidx.core.util.i.i(r8)
        L_0x0103:
            throw r7
        L_0x0104:
            boolean r7 = r6.f15372c
            java.lang.String r8 = "Future was done before all dependencies completed"
            androidx.core.util.i.j(r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.h.e(int, java.util.concurrent.Future):void");
    }

    public boolean isCancelled() {
        return this.f15374e.isCancelled();
    }

    public boolean isDone() {
        return this.f15374e.isDone();
    }
}
