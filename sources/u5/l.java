package u5;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.f;
import com.bumptech.glide.request.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import n6.j;
import o6.a;
import u5.h;
import u5.p;

class l<R> implements h.b<R>, a.f {

    /* renamed from: y  reason: collision with root package name */
    private static final c f15512y = new c();

    /* renamed from: a  reason: collision with root package name */
    final e f15513a;

    /* renamed from: b  reason: collision with root package name */
    private final o6.c f15514b;

    /* renamed from: c  reason: collision with root package name */
    private final p.a f15515c;

    /* renamed from: d  reason: collision with root package name */
    private final f<l<?>> f15516d;

    /* renamed from: e  reason: collision with root package name */
    private final c f15517e;

    /* renamed from: f  reason: collision with root package name */
    private final m f15518f;

    /* renamed from: g  reason: collision with root package name */
    private final x5.a f15519g;

    /* renamed from: h  reason: collision with root package name */
    private final x5.a f15520h;

    /* renamed from: i  reason: collision with root package name */
    private final x5.a f15521i;

    /* renamed from: j  reason: collision with root package name */
    private final x5.a f15522j;

    /* renamed from: k  reason: collision with root package name */
    private final AtomicInteger f15523k;

    /* renamed from: l  reason: collision with root package name */
    private r5.f f15524l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f15525m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f15526n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f15527o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f15528p;

    /* renamed from: q  reason: collision with root package name */
    private v<?> f15529q;

    /* renamed from: r  reason: collision with root package name */
    r5.a f15530r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f15531s;

    /* renamed from: t  reason: collision with root package name */
    q f15532t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f15533u;

    /* renamed from: v  reason: collision with root package name */
    p<?> f15534v;

    /* renamed from: w  reason: collision with root package name */
    private h<R> f15535w;

    /* renamed from: x  reason: collision with root package name */
    private volatile boolean f15536x;

    private class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final g f15537a;

        a(g gVar) {
            this.f15537a = gVar;
        }

        public void run() {
            synchronized (this.f15537a.e()) {
                synchronized (l.this) {
                    if (l.this.f15513a.c(this.f15537a)) {
                        l.this.f(this.f15537a);
                    }
                    l.this.i();
                }
            }
        }
    }

    private class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final g f15539a;

        b(g gVar) {
            this.f15539a = gVar;
        }

        public void run() {
            synchronized (this.f15539a.e()) {
                synchronized (l.this) {
                    if (l.this.f15513a.c(this.f15539a)) {
                        l.this.f15534v.c();
                        l.this.g(this.f15539a);
                        l.this.r(this.f15539a);
                    }
                    l.this.i();
                }
            }
        }
    }

    @VisibleForTesting
    static class c {
        c() {
        }

        public <R> p<R> a(v<R> vVar, boolean z10, r5.f fVar, p.a aVar) {
            return new p(vVar, z10, true, fVar, aVar);
        }
    }

    static final class d {

        /* renamed from: a  reason: collision with root package name */
        final g f15541a;

        /* renamed from: b  reason: collision with root package name */
        final Executor f15542b;

        d(g gVar, Executor executor) {
            this.f15541a = gVar;
            this.f15542b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f15541a.equals(((d) obj).f15541a);
            }
            return false;
        }

        public int hashCode() {
            return this.f15541a.hashCode();
        }
    }

    static final class e implements Iterable<d> {

        /* renamed from: a  reason: collision with root package name */
        private final List<d> f15543a;

        e() {
            this(new ArrayList(2));
        }

        private static d e(g gVar) {
            return new d(gVar, n6.e.a());
        }

        /* access modifiers changed from: package-private */
        public void b(g gVar, Executor executor) {
            this.f15543a.add(new d(gVar, executor));
        }

        /* access modifiers changed from: package-private */
        public boolean c(g gVar) {
            return this.f15543a.contains(e(gVar));
        }

        /* access modifiers changed from: package-private */
        public void clear() {
            this.f15543a.clear();
        }

        /* access modifiers changed from: package-private */
        public e d() {
            return new e(new ArrayList(this.f15543a));
        }

        /* access modifiers changed from: package-private */
        public void f(g gVar) {
            this.f15543a.remove(e(gVar));
        }

        /* access modifiers changed from: package-private */
        public boolean isEmpty() {
            return this.f15543a.isEmpty();
        }

        @NonNull
        public Iterator<d> iterator() {
            return this.f15543a.iterator();
        }

        /* access modifiers changed from: package-private */
        public int size() {
            return this.f15543a.size();
        }

        e(List<d> list) {
            this.f15543a = list;
        }
    }

    l(x5.a aVar, x5.a aVar2, x5.a aVar3, x5.a aVar4, m mVar, p.a aVar5, f<l<?>> fVar) {
        this(aVar, aVar2, aVar3, aVar4, mVar, aVar5, fVar, f15512y);
    }

    private x5.a j() {
        if (this.f15526n) {
            return this.f15521i;
        }
        if (this.f15527o) {
            return this.f15522j;
        }
        return this.f15520h;
    }

    private boolean m() {
        return this.f15533u || this.f15531s || this.f15536x;
    }

    private synchronized void q() {
        if (this.f15524l != null) {
            this.f15513a.clear();
            this.f15524l = null;
            this.f15534v = null;
            this.f15529q = null;
            this.f15533u = false;
            this.f15536x = false;
            this.f15531s = false;
            this.f15535w.D(false);
            this.f15535w = null;
            this.f15532t = null;
            this.f15530r = null;
            this.f15516d.a(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    public void a(v<R> vVar, r5.a aVar) {
        synchronized (this) {
            this.f15529q = vVar;
            this.f15530r = aVar;
        }
        o();
    }

    public void b(q qVar) {
        synchronized (this) {
            this.f15532t = qVar;
        }
        n();
    }

    @NonNull
    public o6.c c() {
        return this.f15514b;
    }

    public void d(h<?> hVar) {
        j().execute(hVar);
    }

    /* access modifiers changed from: package-private */
    public synchronized void e(g gVar, Executor executor) {
        this.f15514b.c();
        this.f15513a.b(gVar, executor);
        boolean z10 = true;
        if (this.f15531s) {
            k(1);
            executor.execute(new b(gVar));
        } else if (this.f15533u) {
            k(1);
            executor.execute(new a(gVar));
        } else {
            if (this.f15536x) {
                z10 = false;
            }
            j.a(z10, "Cannot add callbacks to a cancelled EngineJob");
        }
    }

    /* access modifiers changed from: package-private */
    public void f(g gVar) {
        try {
            gVar.b(this.f15532t);
        } catch (Throwable th2) {
            throw new b(th2);
        }
    }

    /* access modifiers changed from: package-private */
    public void g(g gVar) {
        try {
            gVar.a(this.f15534v, this.f15530r);
        } catch (Throwable th2) {
            throw new b(th2);
        }
    }

    /* access modifiers changed from: package-private */
    public void h() {
        if (!m()) {
            this.f15536x = true;
            this.f15535w.l();
            this.f15518f.a(this, this.f15524l);
        }
    }

    /* access modifiers changed from: package-private */
    public void i() {
        boolean z10;
        p<?> pVar;
        synchronized (this) {
            this.f15514b.c();
            j.a(m(), "Not yet complete!");
            int decrementAndGet = this.f15523k.decrementAndGet();
            if (decrementAndGet >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            j.a(z10, "Can't decrement below 0");
            if (decrementAndGet == 0) {
                pVar = this.f15534v;
                q();
            } else {
                pVar = null;
            }
        }
        if (pVar != null) {
            pVar.f();
        }
    }

    /* access modifiers changed from: package-private */
    public synchronized void k(int i10) {
        p<?> pVar;
        j.a(m(), "Not yet complete!");
        if (this.f15523k.getAndAdd(i10) == 0 && (pVar = this.f15534v) != null) {
            pVar.c();
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public synchronized l<R> l(r5.f fVar, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f15524l = fVar;
        this.f15525m = z10;
        this.f15526n = z11;
        this.f15527o = z12;
        this.f15528p = z13;
        return this;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002f, code lost:
        r4.f15518f.c(r4, r1, (u5.p<?>) null);
        r0 = r2.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x003d, code lost:
        if (r0.hasNext() == false) goto L_0x0052;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003f, code lost:
        r1 = r0.next();
        r1.f15542b.execute(new u5.l.a(r4, r1.f15541a));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0052, code lost:
        i();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0055, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void n() {
        /*
            r4 = this;
            monitor-enter(r4)
            o6.c r0 = r4.f15514b     // Catch:{ all -> 0x0066 }
            r0.c()     // Catch:{ all -> 0x0066 }
            boolean r0 = r4.f15536x     // Catch:{ all -> 0x0066 }
            if (r0 == 0) goto L_0x000f
            r4.q()     // Catch:{ all -> 0x0066 }
            monitor-exit(r4)     // Catch:{ all -> 0x0066 }
            return
        L_0x000f:
            u5.l$e r0 = r4.f15513a     // Catch:{ all -> 0x0066 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0066 }
            if (r0 != 0) goto L_0x005e
            boolean r0 = r4.f15533u     // Catch:{ all -> 0x0066 }
            if (r0 != 0) goto L_0x0056
            r0 = 1
            r4.f15533u = r0     // Catch:{ all -> 0x0066 }
            r5.f r1 = r4.f15524l     // Catch:{ all -> 0x0066 }
            u5.l$e r2 = r4.f15513a     // Catch:{ all -> 0x0066 }
            u5.l$e r2 = r2.d()     // Catch:{ all -> 0x0066 }
            int r3 = r2.size()     // Catch:{ all -> 0x0066 }
            int r3 = r3 + r0
            r4.k(r3)     // Catch:{ all -> 0x0066 }
            monitor-exit(r4)     // Catch:{ all -> 0x0066 }
            u5.m r0 = r4.f15518f
            r3 = 0
            r0.c(r4, r1, r3)
            java.util.Iterator r0 = r2.iterator()
        L_0x0039:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0052
            java.lang.Object r1 = r0.next()
            u5.l$d r1 = (u5.l.d) r1
            java.util.concurrent.Executor r2 = r1.f15542b
            u5.l$a r3 = new u5.l$a
            com.bumptech.glide.request.g r1 = r1.f15541a
            r3.<init>(r1)
            r2.execute(r3)
            goto L_0x0039
        L_0x0052:
            r4.i()
            return
        L_0x0056:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0066 }
            java.lang.String r1 = "Already failed once"
            r0.<init>(r1)     // Catch:{ all -> 0x0066 }
            throw r0     // Catch:{ all -> 0x0066 }
        L_0x005e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0066 }
            java.lang.String r1 = "Received an exception without any callbacks to notify"
            r0.<init>(r1)     // Catch:{ all -> 0x0066 }
            throw r0     // Catch:{ all -> 0x0066 }
        L_0x0066:
            r0 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x0066 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: u5.l.n():void");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0046, code lost:
        r5.f15518f.c(r5, r0, r2);
        r0 = r1.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0053, code lost:
        if (r0.hasNext() == false) goto L_0x0068;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0055, code lost:
        r1 = r0.next();
        r1.f15542b.execute(new u5.l.b(r5, r1.f15541a));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0068, code lost:
        i();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x006b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void o() {
        /*
            r5 = this;
            monitor-enter(r5)
            o6.c r0 = r5.f15514b     // Catch:{ all -> 0x007c }
            r0.c()     // Catch:{ all -> 0x007c }
            boolean r0 = r5.f15536x     // Catch:{ all -> 0x007c }
            if (r0 == 0) goto L_0x0014
            u5.v<?> r0 = r5.f15529q     // Catch:{ all -> 0x007c }
            r0.a()     // Catch:{ all -> 0x007c }
            r5.q()     // Catch:{ all -> 0x007c }
            monitor-exit(r5)     // Catch:{ all -> 0x007c }
            return
        L_0x0014:
            u5.l$e r0 = r5.f15513a     // Catch:{ all -> 0x007c }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x007c }
            if (r0 != 0) goto L_0x0074
            boolean r0 = r5.f15531s     // Catch:{ all -> 0x007c }
            if (r0 != 0) goto L_0x006c
            u5.l$c r0 = r5.f15517e     // Catch:{ all -> 0x007c }
            u5.v<?> r1 = r5.f15529q     // Catch:{ all -> 0x007c }
            boolean r2 = r5.f15525m     // Catch:{ all -> 0x007c }
            r5.f r3 = r5.f15524l     // Catch:{ all -> 0x007c }
            u5.p$a r4 = r5.f15515c     // Catch:{ all -> 0x007c }
            u5.p r0 = r0.a(r1, r2, r3, r4)     // Catch:{ all -> 0x007c }
            r5.f15534v = r0     // Catch:{ all -> 0x007c }
            r0 = 1
            r5.f15531s = r0     // Catch:{ all -> 0x007c }
            u5.l$e r1 = r5.f15513a     // Catch:{ all -> 0x007c }
            u5.l$e r1 = r1.d()     // Catch:{ all -> 0x007c }
            int r2 = r1.size()     // Catch:{ all -> 0x007c }
            int r2 = r2 + r0
            r5.k(r2)     // Catch:{ all -> 0x007c }
            r5.f r0 = r5.f15524l     // Catch:{ all -> 0x007c }
            u5.p<?> r2 = r5.f15534v     // Catch:{ all -> 0x007c }
            monitor-exit(r5)     // Catch:{ all -> 0x007c }
            u5.m r3 = r5.f15518f
            r3.c(r5, r0, r2)
            java.util.Iterator r0 = r1.iterator()
        L_0x004f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0068
            java.lang.Object r1 = r0.next()
            u5.l$d r1 = (u5.l.d) r1
            java.util.concurrent.Executor r2 = r1.f15542b
            u5.l$b r3 = new u5.l$b
            com.bumptech.glide.request.g r1 = r1.f15541a
            r3.<init>(r1)
            r2.execute(r3)
            goto L_0x004f
        L_0x0068:
            r5.i()
            return
        L_0x006c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x007c }
            java.lang.String r1 = "Already have resource"
            r0.<init>(r1)     // Catch:{ all -> 0x007c }
            throw r0     // Catch:{ all -> 0x007c }
        L_0x0074:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x007c }
            java.lang.String r1 = "Received a resource without any callbacks to notify"
            r0.<init>(r1)     // Catch:{ all -> 0x007c }
            throw r0     // Catch:{ all -> 0x007c }
        L_0x007c:
            r0 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x007c }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: u5.l.o():void");
    }

    /* access modifiers changed from: package-private */
    public boolean p() {
        return this.f15528p;
    }

    /* access modifiers changed from: package-private */
    public synchronized void r(g gVar) {
        boolean z10;
        this.f15514b.c();
        this.f15513a.f(gVar);
        if (this.f15513a.isEmpty()) {
            h();
            if (!this.f15531s) {
                if (!this.f15533u) {
                    z10 = false;
                    if (z10 && this.f15523k.get() == 0) {
                        q();
                    }
                }
            }
            z10 = true;
            q();
        }
    }

    public synchronized void s(h<R> hVar) {
        x5.a aVar;
        this.f15535w = hVar;
        if (hVar.J()) {
            aVar = this.f15519g;
        } else {
            aVar = j();
        }
        aVar.execute(hVar);
    }

    @VisibleForTesting
    l(x5.a aVar, x5.a aVar2, x5.a aVar3, x5.a aVar4, m mVar, p.a aVar5, f<l<?>> fVar, c cVar) {
        this.f15513a = new e();
        this.f15514b = o6.c.a();
        this.f15523k = new AtomicInteger();
        this.f15519g = aVar;
        this.f15520h = aVar2;
        this.f15521i = aVar3;
        this.f15522j = aVar4;
        this.f15518f = mVar;
        this.f15515c = aVar5;
        this.f15516d = fVar;
        this.f15517e = cVar;
    }
}
