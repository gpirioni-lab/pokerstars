package ik;

import androidx.camera.view.h;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import rj.m;
import yj.d;

public final class b extends m {

    /* renamed from: d  reason: collision with root package name */
    static final C0671b f38773d;

    /* renamed from: e  reason: collision with root package name */
    static final g f38774e;

    /* renamed from: f  reason: collision with root package name */
    static final int f38775f = e(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx2.computation-threads", 0).intValue());

    /* renamed from: g  reason: collision with root package name */
    static final c f38776g;

    /* renamed from: b  reason: collision with root package name */
    final ThreadFactory f38777b;

    /* renamed from: c  reason: collision with root package name */
    final AtomicReference<C0671b> f38778c;

    static final class a extends m.c {

        /* renamed from: a  reason: collision with root package name */
        private final d f38779a;

        /* renamed from: b  reason: collision with root package name */
        private final uj.a f38780b;

        /* renamed from: c  reason: collision with root package name */
        private final d f38781c;

        /* renamed from: d  reason: collision with root package name */
        private final c f38782d;

        /* renamed from: e  reason: collision with root package name */
        volatile boolean f38783e;

        a(c cVar) {
            this.f38782d = cVar;
            d dVar = new d();
            this.f38779a = dVar;
            uj.a aVar = new uj.a();
            this.f38780b = aVar;
            d dVar2 = new d();
            this.f38781c = dVar2;
            dVar2.b(dVar);
            dVar2.b(aVar);
        }

        public uj.b b(Runnable runnable) {
            if (this.f38783e) {
                return yj.c.INSTANCE;
            }
            return this.f38782d.e(runnable, 0, TimeUnit.MILLISECONDS, this.f38779a);
        }

        public uj.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (this.f38783e) {
                return yj.c.INSTANCE;
            }
            return this.f38782d.e(runnable, j10, timeUnit, this.f38780b);
        }

        public void dispose() {
            if (!this.f38783e) {
                this.f38783e = true;
                this.f38781c.dispose();
            }
        }

        public boolean isDisposed() {
            return this.f38783e;
        }
    }

    /* renamed from: ik.b$b  reason: collision with other inner class name */
    static final class C0671b {

        /* renamed from: a  reason: collision with root package name */
        final int f38784a;

        /* renamed from: b  reason: collision with root package name */
        final c[] f38785b;

        /* renamed from: c  reason: collision with root package name */
        long f38786c;

        C0671b(int i10, ThreadFactory threadFactory) {
            this.f38784a = i10;
            this.f38785b = new c[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                this.f38785b[i11] = new c(threadFactory);
            }
        }

        public c a() {
            int i10 = this.f38784a;
            if (i10 == 0) {
                return b.f38776g;
            }
            c[] cVarArr = this.f38785b;
            long j10 = this.f38786c;
            this.f38786c = 1 + j10;
            return cVarArr[(int) (j10 % ((long) i10))];
        }

        public void b() {
            for (c dispose : this.f38785b) {
                dispose.dispose();
            }
        }
    }

    static final class c extends f {
        c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        c cVar = new c(new g("RxComputationShutdown"));
        f38776g = cVar;
        cVar.dispose();
        g gVar = new g("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        f38774e = gVar;
        C0671b bVar = new C0671b(0, gVar);
        f38773d = bVar;
        bVar.b();
    }

    public b() {
        this(f38774e);
    }

    static int e(int i10, int i11) {
        return (i11 <= 0 || i11 > i10) ? i10 : i11;
    }

    public m.c a() {
        return new a(this.f38778c.get().a());
    }

    public uj.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        return this.f38778c.get().a().f(runnable, j10, timeUnit);
    }

    public uj.b d(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        return this.f38778c.get().a().g(runnable, j10, j11, timeUnit);
    }

    public void f() {
        C0671b bVar = new C0671b(f38775f, this.f38777b);
        if (!h.a(this.f38778c, f38773d, bVar)) {
            bVar.b();
        }
    }

    public b(ThreadFactory threadFactory) {
        this.f38777b = threadFactory;
        this.f38778c = new AtomicReference<>(f38773d);
        f();
    }
}
