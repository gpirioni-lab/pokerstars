package ln;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import ln.v0;
import org.jetbrains.annotations.NotNull;
import qn.n0;
import qn.o0;
import qn.u;

public abstract class j1 extends k1 implements v0 {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f43795e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f43796f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f43797g;
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    private final class a extends c {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final o<Unit> f43798c;

        public a(long j10, @NotNull o<? super Unit> oVar) {
            super(j10);
            this.f43798c = oVar;
        }

        public void run() {
            this.f43798c.o(j1.this, Unit.f39065a);
        }

        @NotNull
        public String toString() {
            return super.toString() + this.f43798c;
        }
    }

    private static final class b extends c {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final Runnable f43800c;

        public b(long j10, @NotNull Runnable runnable) {
            super(j10);
            this.f43800c = runnable;
        }

        public void run() {
            this.f43800c.run();
        }

        @NotNull
        public String toString() {
            return super.toString() + this.f43800c;
        }
    }

    public static abstract class c implements Runnable, Comparable<c>, e1, o0 {
        private volatile Object _heap;

        /* renamed from: a  reason: collision with root package name */
        public long f43801a;

        /* renamed from: b  reason: collision with root package name */
        private int f43802b = -1;

        public c(long j10) {
            this.f43801a = j10;
        }

        public n0<?> c() {
            Object obj = this._heap;
            if (obj instanceof n0) {
                return (n0) obj;
            }
            return null;
        }

        public void d(n0<?> n0Var) {
            boolean z10;
            if (this._heap != m1.f43808a) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this._heap = n0Var;
                return;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        public final void dispose() {
            d dVar;
            synchronized (this) {
                Object obj = this._heap;
                if (obj != m1.f43808a) {
                    if (obj instanceof d) {
                        dVar = (d) obj;
                    } else {
                        dVar = null;
                    }
                    if (dVar != null) {
                        dVar.g(this);
                    }
                    this._heap = m1.f43808a;
                    Unit unit = Unit.f39065a;
                }
            }
        }

        /* renamed from: g */
        public int compareTo(@NotNull c cVar) {
            int i10 = ((this.f43801a - cVar.f43801a) > 0 ? 1 : ((this.f43801a - cVar.f43801a) == 0 ? 0 : -1));
            if (i10 > 0) {
                return 1;
            }
            return i10 < 0 ? -1 : 0;
        }

        public int getIndex() {
            return this.f43802b;
        }

        public final int l(long j10, @NotNull d dVar, @NotNull j1 j1Var) {
            synchronized (this) {
                if (this._heap == m1.f43808a) {
                    return 2;
                }
                synchronized (dVar) {
                    c cVar = (c) dVar.b();
                    if (j1Var.b()) {
                        return 1;
                    }
                    if (cVar == null) {
                        dVar.f43803c = j10;
                    } else {
                        long j11 = cVar.f43801a;
                        if (j11 - j10 < 0) {
                            j10 = j11;
                        }
                        if (j10 - dVar.f43803c > 0) {
                            dVar.f43803c = j10;
                        }
                    }
                    long j12 = this.f43801a;
                    long j13 = dVar.f43803c;
                    if (j12 - j13 < 0) {
                        this.f43801a = j13;
                    }
                    dVar.a(this);
                    return 0;
                }
            }
        }

        public final boolean m(long j10) {
            return j10 - this.f43801a >= 0;
        }

        public void setIndex(int i10) {
            this.f43802b = i10;
        }

        @NotNull
        public String toString() {
            return "Delayed[nanos=" + this.f43801a + ']';
        }
    }

    public static final class d extends n0<c> {

        /* renamed from: c  reason: collision with root package name */
        public long f43803c;

        public d(long j10) {
            this.f43803c = j10;
        }
    }

    static {
        Class<Object> cls = Object.class;
        Class<j1> cls2 = j1.class;
        f43795e = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "_queue");
        f43796f = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "_delayed");
        f43797g = AtomicIntegerFieldUpdater.newUpdater(cls2, "_isCompleted");
    }

    private final void B1(boolean z10) {
        f43797g.set(this, z10 ? 1 : 0);
    }

    private final boolean C1(c cVar) {
        d dVar = (d) f43796f.get(this);
        return (dVar != null ? (c) dVar.e() : null) == cVar;
    }

    /* access modifiers changed from: private */
    public final boolean b() {
        return f43797g.get(this) != 0;
    }

    private final void r1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43795e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f43795e, this, (Object) null, m1.f43809b)) {
                    return;
                }
            } else if (obj instanceof u) {
                ((u) obj).d();
                return;
            } else if (obj != m1.f43809b) {
                u uVar = new u(8, true);
                uVar.a((Runnable) obj);
                if (androidx.concurrent.futures.b.a(f43795e, this, obj, uVar)) {
                    return;
                }
            } else {
                return;
            }
        }
    }

    private final Runnable s1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43795e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof u) {
                u uVar = (u) obj;
                Object j10 = uVar.j();
                if (j10 != u.f45896h) {
                    return (Runnable) j10;
                }
                androidx.concurrent.futures.b.a(f43795e, this, obj, uVar.i());
            } else if (obj == m1.f43809b) {
                return null;
            } else {
                if (androidx.concurrent.futures.b.a(f43795e, this, obj, (Object) null)) {
                    return (Runnable) obj;
                }
            }
        }
    }

    private final boolean u1(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43795e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (b()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f43795e, this, (Object) null, runnable)) {
                    return true;
                }
            } else if (obj instanceof u) {
                u uVar = (u) obj;
                int a10 = uVar.a(runnable);
                if (a10 == 0) {
                    return true;
                }
                if (a10 == 1) {
                    androidx.concurrent.futures.b.a(f43795e, this, obj, uVar.i());
                } else if (a10 == 2) {
                    return false;
                }
            } else if (obj == m1.f43809b) {
                return false;
            } else {
                u uVar2 = new u(8, true);
                uVar2.a((Runnable) obj);
                uVar2.a(runnable);
                if (androidx.concurrent.futures.b.a(f43795e, this, obj, uVar2)) {
                    return true;
                }
            }
        }
    }

    private final void w1() {
        c cVar;
        c.a();
        long nanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) f43796f.get(this);
            if (dVar != null && (cVar = (c) dVar.i()) != null) {
                o1(nanoTime, cVar);
            } else {
                return;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: ln.j1$d} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int z1(long r4, ln.j1.c r6) {
        /*
            r3 = this;
            boolean r0 = r3.b()
            if (r0 == 0) goto L_0x0008
            r4 = 1
            return r4
        L_0x0008:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f43796f
            java.lang.Object r1 = r0.get(r3)
            ln.j1$d r1 = (ln.j1.d) r1
            if (r1 != 0) goto L_0x0022
            r1 = 0
            ln.j1$d r2 = new ln.j1$d
            r2.<init>(r4)
            androidx.concurrent.futures.b.a(r0, r3, r1, r2)
            java.lang.Object r0 = r0.get(r3)
            r1 = r0
            ln.j1$d r1 = (ln.j1.d) r1
        L_0x0022:
            int r4 = r6.l(r4, r1, r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ln.j1.z1(long, ln.j1$c):int");
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final e1 A1(long j10, @NotNull Runnable runnable) {
        long c10 = m1.c(j10);
        if (c10 >= 4611686018427387903L) {
            return n2.f43811a;
        }
        c.a();
        long nanoTime = System.nanoTime();
        b bVar = new b(c10 + nanoTime, runnable);
        y1(nanoTime, bVar);
        return bVar;
    }

    public void J0(long j10, @NotNull o<? super Unit> oVar) {
        long c10 = m1.c(j10);
        if (c10 < 4611686018427387903L) {
            c.a();
            long nanoTime = System.nanoTime();
            a aVar = new a(c10 + nanoTime, oVar);
            y1(nanoTime, aVar);
            r.a(oVar, aVar);
        }
    }

    @NotNull
    public e1 W(long j10, @NotNull Runnable runnable, @NotNull CoroutineContext coroutineContext) {
        return v0.a.a(this, j10, runnable, coroutineContext);
    }

    public final void X0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        t1(runnable);
    }

    /* access modifiers changed from: protected */
    public long f1() {
        c cVar;
        if (super.f1() == 0) {
            return 0;
        }
        Object obj = f43795e.get(this);
        if (obj != null) {
            if (obj instanceof u) {
                if (!((u) obj).g()) {
                    return 0;
                }
            } else if (obj == m1.f43809b) {
                return Long.MAX_VALUE;
            } else {
                return 0;
            }
        }
        d dVar = (d) f43796f.get(this);
        if (dVar == null || (cVar = (c) dVar.e()) == null) {
            return Long.MAX_VALUE;
        }
        long j10 = cVar.f43801a;
        c.a();
        return m.e(j10 - System.nanoTime(), 0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0053  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long k1() {
        /*
            r9 = this;
            boolean r0 = r9.l1()
            r1 = 0
            if (r0 == 0) goto L_0x0009
            return r1
        L_0x0009:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f43796f
            java.lang.Object r0 = r0.get(r9)
            ln.j1$d r0 = (ln.j1.d) r0
            if (r0 == 0) goto L_0x0049
            boolean r3 = r0.d()
            if (r3 != 0) goto L_0x0049
            ln.c.a()
            long r3 = java.lang.System.nanoTime()
        L_0x0020:
            monitor-enter(r0)
            qn.o0 r5 = r0.b()     // Catch:{ all -> 0x0046 }
            r6 = 0
            if (r5 != 0) goto L_0x002a
            monitor-exit(r0)
            goto L_0x0041
        L_0x002a:
            ln.j1$c r5 = (ln.j1.c) r5     // Catch:{ all -> 0x0046 }
            boolean r7 = r5.m(r3)     // Catch:{ all -> 0x0046 }
            r8 = 0
            if (r7 == 0) goto L_0x0038
            boolean r5 = r9.u1(r5)     // Catch:{ all -> 0x0046 }
            goto L_0x0039
        L_0x0038:
            r5 = 0
        L_0x0039:
            if (r5 == 0) goto L_0x0040
            qn.o0 r5 = r0.h(r8)     // Catch:{ all -> 0x0046 }
            r6 = r5
        L_0x0040:
            monitor-exit(r0)
        L_0x0041:
            ln.j1$c r6 = (ln.j1.c) r6
            if (r6 != 0) goto L_0x0020
            goto L_0x0049
        L_0x0046:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L_0x0049:
            java.lang.Runnable r0 = r9.s1()
            if (r0 == 0) goto L_0x0053
            r0.run()
            return r1
        L_0x0053:
            long r0 = r9.f1()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ln.j1.k1():long");
    }

    public void shutdown() {
        x2.f43840a.c();
        B1(true);
        r1();
        do {
        } while (k1() <= 0);
        w1();
    }

    public void t1(@NotNull Runnable runnable) {
        if (u1(runnable)) {
            p1();
        } else {
            r0.f43823h.t1(runnable);
        }
    }

    /* access modifiers changed from: protected */
    public boolean v1() {
        if (!j1()) {
            return false;
        }
        d dVar = (d) f43796f.get(this);
        if (dVar != null && !dVar.d()) {
            return false;
        }
        Object obj = f43795e.get(this);
        if (obj != null) {
            if (obj instanceof u) {
                return ((u) obj).g();
            }
            if (obj == m1.f43809b) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public final void x1() {
        f43795e.set(this, (Object) null);
        f43796f.set(this, (Object) null);
    }

    public final void y1(long j10, @NotNull c cVar) {
        int z12 = z1(j10, cVar);
        if (z12 != 0) {
            if (z12 == 1) {
                o1(j10, cVar);
            } else if (z12 != 2) {
                throw new IllegalStateException("unexpected result".toString());
            }
        } else if (C1(cVar)) {
            p1();
        }
    }
}
