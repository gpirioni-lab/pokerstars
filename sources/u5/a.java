package u5;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import n6.j;
import r5.f;
import u5.p;

final class a {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f15394a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f15395b;
    @VisibleForTesting

    /* renamed from: c  reason: collision with root package name */
    final Map<f, d> f15396c;

    /* renamed from: d  reason: collision with root package name */
    private final ReferenceQueue<p<?>> f15397d;

    /* renamed from: e  reason: collision with root package name */
    private p.a f15398e;

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f15399f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private volatile c f15400g;

    /* renamed from: u5.a$a  reason: collision with other inner class name */
    class C0203a implements ThreadFactory {

        /* renamed from: u5.a$a$a  reason: collision with other inner class name */
        class C0204a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Runnable f15401a;

            C0204a(Runnable runnable) {
                this.f15401a = runnable;
            }

            public void run() {
                Process.setThreadPriority(10);
                this.f15401a.run();
            }
        }

        C0203a() {
        }

        public Thread newThread(@NonNull Runnable runnable) {
            return new Thread(new C0204a(runnable), "glide-active-resources");
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            a.this.b();
        }
    }

    @VisibleForTesting
    interface c {
        void a();
    }

    @VisibleForTesting
    static final class d extends WeakReference<p<?>> {

        /* renamed from: a  reason: collision with root package name */
        final f f15404a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f15405b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        v<?> f15406c;

        d(@NonNull f fVar, @NonNull p<?> pVar, @NonNull ReferenceQueue<? super p<?>> referenceQueue, boolean z10) {
            super(pVar, referenceQueue);
            v<?> vVar;
            this.f15404a = (f) j.d(fVar);
            if (!pVar.e() || !z10) {
                vVar = null;
            } else {
                vVar = (v) j.d(pVar.d());
            }
            this.f15406c = vVar;
            this.f15405b = pVar.e();
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f15406c = null;
            clear();
        }
    }

    a(boolean z10) {
        this(z10, Executors.newSingleThreadExecutor(new C0203a()));
    }

    /* access modifiers changed from: package-private */
    public synchronized void a(f fVar, p<?> pVar) {
        d put = this.f15396c.put(fVar, new d(fVar, pVar, this.f15397d, this.f15394a));
        if (put != null) {
            put.a();
        }
    }

    /* access modifiers changed from: package-private */
    public void b() {
        while (!this.f15399f) {
            try {
                c((d) this.f15397d.remove());
                c cVar = this.f15400g;
                if (cVar != null) {
                    cVar.a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void c(@NonNull d dVar) {
        synchronized (this) {
            this.f15396c.remove(dVar.f15404a);
            if (dVar.f15405b) {
                v<?> vVar = dVar.f15406c;
                if (vVar != null) {
                    this.f15398e.b(dVar.f15404a, new p(vVar, true, false, dVar.f15404a, this.f15398e));
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public synchronized void d(f fVar) {
        d remove = this.f15396c.remove(fVar);
        if (remove != null) {
            remove.a();
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001a, code lost:
        return r0;
     */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized u5.p<?> e(r5.f r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            java.util.Map<r5.f, u5.a$d> r0 = r1.f15396c     // Catch:{ all -> 0x001b }
            java.lang.Object r2 = r0.get(r2)     // Catch:{ all -> 0x001b }
            u5.a$d r2 = (u5.a.d) r2     // Catch:{ all -> 0x001b }
            if (r2 != 0) goto L_0x000e
            r2 = 0
            monitor-exit(r1)
            return r2
        L_0x000e:
            java.lang.Object r0 = r2.get()     // Catch:{ all -> 0x001b }
            u5.p r0 = (u5.p) r0     // Catch:{ all -> 0x001b }
            if (r0 != 0) goto L_0x0019
            r1.c(r2)     // Catch:{ all -> 0x001b }
        L_0x0019:
            monitor-exit(r1)
            return r0
        L_0x001b:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: u5.a.e(r5.f):u5.p");
    }

    /* access modifiers changed from: package-private */
    public void f(p.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f15398e = aVar;
            }
        }
    }

    @VisibleForTesting
    a(boolean z10, Executor executor) {
        this.f15396c = new HashMap();
        this.f15397d = new ReferenceQueue<>();
        this.f15394a = z10;
        this.f15395b = executor;
        executor.execute(new b());
    }
}
