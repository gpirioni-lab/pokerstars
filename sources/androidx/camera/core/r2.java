package androidx.camera.core;

import android.media.ImageReader;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.n;
import androidx.camera.core.impl.p0;
import androidx.camera.core.impl.p1;
import androidx.camera.core.impl.r0;
import androidx.camera.core.impl.s0;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

@RequiresApi
class r2 implements p1 {

    /* renamed from: a  reason: collision with root package name */
    final Object f2706a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private p1.a f2707b = new a();

    /* renamed from: c  reason: collision with root package name */
    private p1.a f2708c = new b();

    /* renamed from: d  reason: collision with root package name */
    private u0.c<List<v1>> f2709d = new c();

    /* renamed from: e  reason: collision with root package name */
    boolean f2710e = false;

    /* renamed from: f  reason: collision with root package name */
    boolean f2711f = false;

    /* renamed from: g  reason: collision with root package name */
    final p1 f2712g;

    /* renamed from: h  reason: collision with root package name */
    final p1 f2713h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    p1.a f2714i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    Executor f2715j;

    /* renamed from: k  reason: collision with root package name */
    c.a<Void> f2716k;

    /* renamed from: l  reason: collision with root package name */
    private ListenableFuture<Void> f2717l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    final Executor f2718m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    final r0 f2719n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    private final ListenableFuture<Void> f2720o;

    /* renamed from: p  reason: collision with root package name */
    private String f2721p = new String();
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    c3 f2722q = new c3(Collections.emptyList(), this.f2721p);

    /* renamed from: r  reason: collision with root package name */
    private final List<Integer> f2723r = new ArrayList();

    /* renamed from: s  reason: collision with root package name */
    private ListenableFuture<List<v1>> f2724s = u0.f.h(new ArrayList());

    /* renamed from: t  reason: collision with root package name */
    f f2725t;

    /* renamed from: u  reason: collision with root package name */
    Executor f2726u;

    class a implements p1.a {
        a() {
        }

        public void a(@NonNull p1 p1Var) {
            r2.this.o(p1Var);
        }
    }

    class b implements p1.a {
        b() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void c(p1.a aVar) {
            aVar.a(r2.this);
        }

        public void a(@NonNull p1 p1Var) {
            p1.a aVar;
            Executor executor;
            synchronized (r2.this.f2706a) {
                r2 r2Var = r2.this;
                aVar = r2Var.f2714i;
                executor = r2Var.f2715j;
                r2Var.f2722q.e();
                r2.this.u();
            }
            if (aVar == null) {
                return;
            }
            if (executor != null) {
                executor.execute(new s2(this, aVar));
            } else {
                aVar.a(r2.this);
            }
        }
    }

    class c implements u0.c<List<v1>> {
        c() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:?, code lost:
            r0.f2719n.d(r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:11:0x001d, code lost:
            r5 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0022, code lost:
            monitor-enter(r4.f2729a.f2706a);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
            r4.f2729a.f2722q.e();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x002e, code lost:
            r3.execute(new androidx.camera.core.t2(r2, r5));
         */
        /* renamed from: c */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onSuccess(@androidx.annotation.Nullable java.util.List<androidx.camera.core.v1> r5) {
            /*
                r4 = this;
                androidx.camera.core.r2 r5 = androidx.camera.core.r2.this
                java.lang.Object r5 = r5.f2706a
                monitor-enter(r5)
                androidx.camera.core.r2 r0 = androidx.camera.core.r2.this     // Catch:{ all -> 0x004c }
                boolean r1 = r0.f2710e     // Catch:{ all -> 0x004c }
                if (r1 == 0) goto L_0x000d
                monitor-exit(r5)     // Catch:{ all -> 0x004c }
                return
            L_0x000d:
                r1 = 1
                r0.f2711f = r1     // Catch:{ all -> 0x004c }
                androidx.camera.core.c3 r1 = r0.f2722q     // Catch:{ all -> 0x004c }
                androidx.camera.core.r2$f r2 = r0.f2725t     // Catch:{ all -> 0x004c }
                java.util.concurrent.Executor r3 = r0.f2726u     // Catch:{ all -> 0x004c }
                monitor-exit(r5)     // Catch:{ all -> 0x004c }
                androidx.camera.core.impl.r0 r5 = r0.f2719n     // Catch:{ Exception -> 0x001d }
                r5.d(r1)     // Catch:{ Exception -> 0x001d }
                goto L_0x0037
            L_0x001d:
                r5 = move-exception
                androidx.camera.core.r2 r0 = androidx.camera.core.r2.this
                java.lang.Object r0 = r0.f2706a
                monitor-enter(r0)
                androidx.camera.core.r2 r1 = androidx.camera.core.r2.this     // Catch:{ all -> 0x0049 }
                androidx.camera.core.c3 r1 = r1.f2722q     // Catch:{ all -> 0x0049 }
                r1.e()     // Catch:{ all -> 0x0049 }
                if (r2 == 0) goto L_0x0036
                if (r3 == 0) goto L_0x0036
                androidx.camera.core.t2 r1 = new androidx.camera.core.t2     // Catch:{ all -> 0x0049 }
                r1.<init>(r2, r5)     // Catch:{ all -> 0x0049 }
                r3.execute(r1)     // Catch:{ all -> 0x0049 }
            L_0x0036:
                monitor-exit(r0)     // Catch:{ all -> 0x0049 }
            L_0x0037:
                androidx.camera.core.r2 r5 = androidx.camera.core.r2.this
                java.lang.Object r5 = r5.f2706a
                monitor-enter(r5)
                androidx.camera.core.r2 r0 = androidx.camera.core.r2.this     // Catch:{ all -> 0x0046 }
                r1 = 0
                r0.f2711f = r1     // Catch:{ all -> 0x0046 }
                monitor-exit(r5)     // Catch:{ all -> 0x0046 }
                r0.k()
                return
            L_0x0046:
                r0 = move-exception
                monitor-exit(r5)     // Catch:{ all -> 0x0046 }
                throw r0
            L_0x0049:
                r5 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x0049 }
                throw r5
            L_0x004c:
                r0 = move-exception
                monitor-exit(r5)     // Catch:{ all -> 0x004c }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.r2.c.onSuccess(java.util.List):void");
        }

        public void onFailure(@NonNull Throwable th2) {
        }
    }

    class d extends n {
        d() {
        }
    }

    interface f {
        void a(@Nullable String str, @Nullable Throwable th2);
    }

    r2(@NonNull e eVar) {
        if (eVar.f2731a.e() >= eVar.f2732b.a().size()) {
            p1 p1Var = eVar.f2731a;
            this.f2712g = p1Var;
            int width = p1Var.getWidth();
            int height = p1Var.getHeight();
            int i10 = eVar.f2734d;
            if (i10 == 256) {
                width = ((int) (((float) (width * height)) * 1.5f)) + 64000;
                height = 1;
            }
            d dVar = new d(ImageReader.newInstance(width, height, i10, p1Var.e()));
            this.f2713h = dVar;
            this.f2718m = eVar.f2735e;
            r0 r0Var = eVar.f2733c;
            this.f2719n = r0Var;
            r0Var.a(dVar.getSurface(), eVar.f2734d);
            r0Var.c(new Size(p1Var.getWidth(), p1Var.getHeight()));
            this.f2720o = r0Var.b();
            s(eVar.f2732b);
            return;
        }
        throw new IllegalArgumentException("MetadataImageReader is smaller than CaptureBundle.");
    }

    private void j() {
        synchronized (this.f2706a) {
            if (!this.f2724s.isDone()) {
                this.f2724s.cancel(true);
            }
            this.f2722q.e();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(c.a aVar) {
        j();
        if (aVar != null) {
            aVar.c(null);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Void q(Void voidR) {
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object r(c.a aVar) throws Exception {
        synchronized (this.f2706a) {
            this.f2716k = aVar;
        }
        return "ProcessingImageReader-close";
    }

    @Nullable
    public v1 b() {
        v1 b10;
        synchronized (this.f2706a) {
            b10 = this.f2713h.b();
        }
        return b10;
    }

    public int c() {
        int c10;
        synchronized (this.f2706a) {
            c10 = this.f2713h.c();
        }
        return c10;
    }

    public void close() {
        synchronized (this.f2706a) {
            if (!this.f2710e) {
                this.f2712g.d();
                this.f2713h.d();
                this.f2710e = true;
                this.f2719n.close();
                k();
            }
        }
    }

    public void d() {
        synchronized (this.f2706a) {
            this.f2714i = null;
            this.f2715j = null;
            this.f2712g.d();
            this.f2713h.d();
            if (!this.f2711f) {
                this.f2722q.d();
            }
        }
    }

    public int e() {
        int e10;
        synchronized (this.f2706a) {
            e10 = this.f2712g.e();
        }
        return e10;
    }

    public void f(@NonNull p1.a aVar, @NonNull Executor executor) {
        synchronized (this.f2706a) {
            this.f2714i = (p1.a) i.g(aVar);
            this.f2715j = (Executor) i.g(executor);
            this.f2712g.f(this.f2707b, executor);
            this.f2713h.f(this.f2708c, executor);
        }
    }

    @Nullable
    public v1 g() {
        v1 g10;
        synchronized (this.f2706a) {
            g10 = this.f2713h.g();
        }
        return g10;
    }

    public int getHeight() {
        int height;
        synchronized (this.f2706a) {
            height = this.f2712g.getHeight();
        }
        return height;
    }

    @Nullable
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f2706a) {
            surface = this.f2712g.getSurface();
        }
        return surface;
    }

    public int getWidth() {
        int width;
        synchronized (this.f2706a) {
            width = this.f2712g.getWidth();
        }
        return width;
    }

    /* access modifiers changed from: package-private */
    public void k() {
        boolean z10;
        boolean z11;
        c.a<Void> aVar;
        synchronized (this.f2706a) {
            z10 = this.f2710e;
            z11 = this.f2711f;
            aVar = this.f2716k;
            if (z10 && !z11) {
                this.f2712g.close();
                this.f2722q.d();
                this.f2713h.close();
            }
        }
        if (z10 && !z11) {
            this.f2720o.addListener(new q2(this, aVar), t0.a.a());
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public n l() {
        synchronized (this.f2706a) {
            p1 p1Var = this.f2712g;
            if (p1Var instanceof h2) {
                n m10 = ((h2) p1Var).m();
                return m10;
            }
            d dVar = new d();
            return dVar;
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public ListenableFuture<Void> m() {
        ListenableFuture<Void> listenableFuture;
        synchronized (this.f2706a) {
            if (!this.f2710e || this.f2711f) {
                if (this.f2717l == null) {
                    this.f2717l = androidx.concurrent.futures.c.a(new p2(this));
                }
                listenableFuture = u0.f.j(this.f2717l);
            } else {
                listenableFuture = u0.f.o(this.f2720o, new o2(), t0.a.a());
            }
        }
        return listenableFuture;
    }

    @NonNull
    public String n() {
        return this.f2721p;
    }

    /* access modifiers changed from: package-private */
    public void o(p1 p1Var) {
        synchronized (this.f2706a) {
            if (!this.f2710e) {
                try {
                    v1 g10 = p1Var.g();
                    if (g10 != null) {
                        Integer num = (Integer) g10.G0().b().c(this.f2721p);
                        if (!this.f2723r.contains(num)) {
                            e2.l("ProcessingImageReader", "ImageProxyBundle does not contain this id: " + num);
                            g10.close();
                        } else {
                            this.f2722q.c(g10);
                        }
                    }
                } catch (IllegalStateException e10) {
                    e2.d("ProcessingImageReader", "Failed to acquire latest image.", e10);
                }
                return;
            }
            return;
        }
    }

    public void s(@NonNull p0 p0Var) {
        synchronized (this.f2706a) {
            if (!this.f2710e) {
                j();
                if (p0Var.a() != null) {
                    if (this.f2712g.e() >= p0Var.a().size()) {
                        this.f2723r.clear();
                        for (s0 next : p0Var.a()) {
                            if (next != null) {
                                this.f2723r.add(Integer.valueOf(next.getId()));
                            }
                        }
                    } else {
                        throw new IllegalArgumentException("CaptureBundle is larger than InputImageReader.");
                    }
                }
                String num = Integer.toString(p0Var.hashCode());
                this.f2721p = num;
                this.f2722q = new c3(this.f2723r, num);
                u();
            }
        }
    }

    public void t(@NonNull Executor executor, @NonNull f fVar) {
        synchronized (this.f2706a) {
            this.f2726u = executor;
            this.f2725t = fVar;
        }
    }

    /* access modifiers changed from: package-private */
    public void u() {
        ArrayList arrayList = new ArrayList();
        for (Integer intValue : this.f2723r) {
            arrayList.add(this.f2722q.b(intValue.intValue()));
        }
        this.f2724s = u0.f.c(arrayList);
        u0.f.b(u0.f.c(arrayList), this.f2709d, this.f2718m);
    }

    static final class e {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        protected final p1 f2731a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        protected final p0 f2732b;
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        protected final r0 f2733c;

        /* renamed from: d  reason: collision with root package name */
        protected int f2734d;
        @NonNull

        /* renamed from: e  reason: collision with root package name */
        protected Executor f2735e;

        e(@NonNull p1 p1Var, @NonNull p0 p0Var, @NonNull r0 r0Var) {
            this.f2735e = Executors.newSingleThreadExecutor();
            this.f2731a = p1Var;
            this.f2732b = p0Var;
            this.f2733c = r0Var;
            this.f2734d = p1Var.c();
        }

        /* access modifiers changed from: package-private */
        public r2 a() {
            return new r2(this);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public e b(int i10) {
            this.f2734d = i10;
            return this;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public e c(@NonNull Executor executor) {
            this.f2735e = executor;
            return this;
        }

        e(int i10, int i11, int i12, int i13, @NonNull p0 p0Var, @NonNull r0 r0Var) {
            this(new h2(i10, i11, i12, i13), p0Var, r0Var);
        }
    }
}
