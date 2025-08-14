package sn;

import android.support.v4.media.session.PlaybackStateCompat;
import com.urbanairship.remotedata.RemoteData;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m0;
import ln.q0;
import org.jetbrains.annotations.NotNull;
import qn.c0;
import qn.h0;

public final class a implements Executor, Closeable {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final C0860a f46423h = new C0860a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final AtomicLongFieldUpdater f46424i = AtomicLongFieldUpdater.newUpdater(a.class, "parkedWorkersStack");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f46425j = AtomicLongFieldUpdater.newUpdater(a.class, "controlState");
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f46426k = AtomicIntegerFieldUpdater.newUpdater(a.class, "_isTerminated");
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final h0 f46427l = new h0("NOT_IN_STACK");
    private volatile int _isTerminated;

    /* renamed from: a  reason: collision with root package name */
    public final int f46428a;

    /* renamed from: b  reason: collision with root package name */
    public final int f46429b;

    /* renamed from: c  reason: collision with root package name */
    public final long f46430c;
    private volatile long controlState;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final String f46431d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final d f46432e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final d f46433f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final c0<c> f46434g;
    private volatile long parkedWorkersStack;

    /* renamed from: sn.a$a  reason: collision with other inner class name */
    public static final class C0860a {
        private C0860a() {
        }

        public /* synthetic */ C0860a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f46435a;

        /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|3|4|5|6|7|8|9|10|11|13) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                sn.a$d[] r0 = sn.a.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                sn.a$d r1 = sn.a.d.PARKING     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                sn.a$d r1 = sn.a.d.BLOCKING     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                sn.a$d r1 = sn.a.d.CPU_ACQUIRED     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                sn.a$d r1 = sn.a.d.DORMANT     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                sn.a$d r1 = sn.a.d.TERMINATED     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                f46435a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: sn.a.b.<clinit>():void");
        }
    }

    public enum d {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    public a(int i10, int i11, long j10, @NotNull String str) {
        boolean z10;
        boolean z11;
        boolean z12;
        this.f46428a = i10;
        this.f46429b = i11;
        this.f46430c = j10;
        this.f46431d = str;
        boolean z13 = true;
        if (i10 >= 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i11 >= i10) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (i11 <= 2097150) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    if (j10 <= 0 ? false : z13) {
                        this.f46432e = new d();
                        this.f46433f = new d();
                        this.f46434g = new c0<>((i10 + 1) * 2);
                        this.controlState = ((long) i10) << 42;
                        this._isTerminated = 0;
                        return;
                    }
                    throw new IllegalArgumentException(("Idle worker keep alive time " + j10 + " must be positive").toString());
                }
                throw new IllegalArgumentException(("Max pool size " + i11 + " should not exceed maximal supported number of threads 2097150").toString());
            }
            throw new IllegalArgumentException(("Max pool size " + i11 + " should be greater than or equals to core pool size " + i10).toString());
        }
        throw new IllegalArgumentException(("Core pool size " + i10 + " should be at least 1").toString());
    }

    public static /* synthetic */ void A(a aVar, Runnable runnable, i iVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            iVar = l.f46464g;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        aVar.u(runnable, iVar, z10);
    }

    private final int D(c cVar) {
        Object i10 = cVar.i();
        while (i10 != f46427l) {
            if (i10 == null) {
                return 0;
            }
            c cVar2 = (c) i10;
            int h10 = cVar2.h();
            if (h10 != 0) {
                return h10;
            }
            i10 = cVar2.i();
        }
        return -1;
    }

    private final c E() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f46424i;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            c b10 = this.f46434g.b((int) (2097151 & j10));
            if (b10 == null) {
                return null;
            }
            long j11 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j10) & -2097152;
            int D = D(b10);
            if (D >= 0) {
                if (f46424i.compareAndSet(this, j10, ((long) D) | j11)) {
                    b10.r(f46427l);
                    return b10;
                }
            }
        }
    }

    private final void a0(long j10, boolean z10) {
        if (!z10 && !h0() && !f0(j10)) {
            h0();
        }
    }

    private final boolean b(h hVar) {
        boolean z10 = true;
        if (hVar.f46455b.b() != 1) {
            z10 = false;
        }
        if (z10) {
            return this.f46433f.a(hVar);
        }
        return this.f46432e.a(hVar);
    }

    private final h c0(c cVar, h hVar, boolean z10) {
        if (cVar == null || cVar.f46439c == d.TERMINATED) {
            return hVar;
        }
        if (hVar.f46455b.b() == 0 && cVar.f46439c == d.BLOCKING) {
            return hVar;
        }
        cVar.f46443g = true;
        return cVar.f46437a.a(hVar, z10);
    }

    private final boolean f0(long j10) {
        if (m.d(((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21)), 0) < this.f46428a) {
            int g10 = g();
            if (g10 == 1 && this.f46428a > 1) {
                g();
            }
            if (g10 > 0) {
                return true;
            }
        }
        return false;
    }

    private final int g() {
        boolean z10;
        synchronized (this.f46434g) {
            if (isTerminated()) {
                return -1;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = f46425j;
            long j10 = atomicLongFieldUpdater.get(this);
            int i10 = (int) (j10 & 2097151);
            boolean z11 = false;
            int d10 = m.d(i10 - ((int) ((j10 & 4398044413952L) >> 21)), 0);
            if (d10 >= this.f46428a) {
                return 0;
            }
            if (i10 >= this.f46429b) {
                return 0;
            }
            int i11 = ((int) (f46425j.get(this) & 2097151)) + 1;
            if (i11 <= 0 || this.f46434g.b(i11) != null) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                c cVar = new c(this, i11);
                this.f46434g.c(i11, cVar);
                if (i11 == ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    z11 = true;
                }
                if (z11) {
                    int i12 = d10 + 1;
                    cVar.start();
                    return i12;
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    static /* synthetic */ boolean g0(a aVar, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = f46425j.get(aVar);
        }
        return aVar.f0(j10);
    }

    private final boolean h0() {
        c E;
        do {
            E = E();
            if (E == null) {
                return false;
            }
        } while (!c.j().compareAndSet(E, -1, 0));
        LockSupport.unpark(E);
        return true;
    }

    private final c p() {
        c cVar;
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof c) {
            cVar = (c) currentThread;
        } else {
            cVar = null;
        }
        if (cVar == null || !Intrinsics.a(a.this, this)) {
            return null;
        }
        return cVar;
    }

    public final boolean L(@NotNull c cVar) {
        long j10;
        int h10;
        if (cVar.i() != f46427l) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f46424i;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            h10 = cVar.h();
            cVar.r(this.f46434g.b((int) (2097151 & j10)));
        } while (!f46424i.compareAndSet(this, j10, ((PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j10) & -2097152) | ((long) h10)));
        return true;
    }

    public final void V(@NotNull c cVar, int i10, int i11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f46424i;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            int i12 = (int) (2097151 & j10);
            long j11 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j10) & -2097152;
            if (i12 == i10) {
                if (i11 == 0) {
                    i12 = D(cVar);
                } else {
                    i12 = i11;
                }
            }
            if (i12 >= 0) {
                if (f46424i.compareAndSet(this, j10, j11 | ((long) i12))) {
                    return;
                }
            }
        }
    }

    public final void W(@NotNull h hVar) {
        try {
            hVar.run();
        } catch (Throwable th2) {
            ln.c.a();
            throw th2;
        }
        ln.c.a();
    }

    public final void X(long j10) {
        int i10;
        h hVar;
        if (f46426k.compareAndSet(this, 0, 1)) {
            c p10 = p();
            synchronized (this.f46434g) {
                i10 = (int) (f46425j.get(this) & 2097151);
            }
            if (1 <= i10) {
                int i11 = 1;
                while (true) {
                    c b10 = this.f46434g.b(i11);
                    if (b10 != p10) {
                        while (b10.isAlive()) {
                            LockSupport.unpark(b10);
                            b10.join(j10);
                        }
                        b10.f46437a.f(this.f46433f);
                    }
                    if (i11 == i10) {
                        break;
                    }
                    i11++;
                }
            }
            this.f46433f.b();
            this.f46432e.b();
            while (true) {
                if (p10 != null) {
                    hVar = p10.g(true);
                    if (hVar != null) {
                        continue;
                        W(hVar);
                    }
                }
                hVar = (h) this.f46432e.d();
                if (hVar == null && (hVar = (h) this.f46433f.d()) == null) {
                    break;
                }
                W(hVar);
            }
            if (p10 != null) {
                p10.u(d.TERMINATED);
            }
            f46424i.set(this, 0);
            f46425j.set(this, 0);
        }
    }

    public final void b0() {
        if (!h0() && !g0(this, 0, 1, (Object) null)) {
            h0();
        }
    }

    public void close() {
        X(RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS);
    }

    public void execute(@NotNull Runnable runnable) {
        A(this, runnable, (i) null, false, 6, (Object) null);
    }

    public final boolean isTerminated() {
        return f46426k.get(this) != 0;
    }

    @NotNull
    public final h m(@NotNull Runnable runnable, @NotNull i iVar) {
        long a10 = l.f46463f.a();
        if (!(runnable instanceof h)) {
            return new k(runnable, a10, iVar);
        }
        h hVar = (h) runnable;
        hVar.f46454a = a10;
        hVar.f46455b = iVar;
        return hVar;
    }

    @NotNull
    public String toString() {
        ArrayList arrayList = new ArrayList();
        int a10 = this.f46434g.a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < a10; i15++) {
            c b10 = this.f46434g.b(i15);
            if (b10 != null) {
                int e10 = b10.f46437a.e();
                int i16 = b.f46435a[b10.f46439c.ordinal()];
                if (i16 == 1) {
                    i12++;
                } else if (i16 == 2) {
                    i11++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(e10);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (i16 == 3) {
                    i10++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(e10);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                } else if (i16 == 4) {
                    i13++;
                    if (e10 > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(e10);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else if (i16 == 5) {
                    i14++;
                }
            }
        }
        long j10 = f46425j.get(this);
        return this.f46431d + '@' + q0.b(this) + "[Pool Size {core = " + this.f46428a + ", max = " + this.f46429b + "}, Worker States {CPU = " + i10 + ", blocking = " + i11 + ", parked = " + i12 + ", dormant = " + i13 + ", terminated = " + i14 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f46432e.c() + ", global blocking queue size = " + this.f46433f.c() + ", Control State {created workers= " + ((int) (2097151 & j10)) + ", blocking tasks = " + ((int) ((4398044413952L & j10) >> 21)) + ", CPUs acquired = " + (this.f46428a - ((int) ((9223367638808264704L & j10) >> 42))) + "}]";
    }

    public final void u(@NotNull Runnable runnable, @NotNull i iVar, boolean z10) {
        boolean z11;
        long j10;
        ln.c.a();
        h m10 = m(runnable, iVar);
        boolean z12 = false;
        if (m10.f46455b.b() == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            j10 = f46425j.addAndGet(this, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
        } else {
            j10 = 0;
        }
        c p10 = p();
        h c02 = c0(p10, m10, z10);
        if (c02 == null || b(c02)) {
            if (z10 && p10 != null) {
                z12 = true;
            }
            if (z11) {
                a0(j10, z12);
            } else if (!z12) {
                b0();
            }
        } else {
            throw new RejectedExecutionException(this.f46431d + " was terminated");
        }
    }

    public final class c extends Thread {
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        private static final AtomicIntegerFieldUpdater f46436i = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl");
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final n f46437a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final m0<h> f46438b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public d f46439c;

        /* renamed from: d  reason: collision with root package name */
        private long f46440d;

        /* renamed from: e  reason: collision with root package name */
        private long f46441e;

        /* renamed from: f  reason: collision with root package name */
        private int f46442f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f46443g;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        private volatile int workerCtl;

        private c() {
            setDaemon(true);
            this.f46437a = new n();
            this.f46438b = new m0<>();
            this.f46439c = d.DORMANT;
            this.nextParkedWorker = a.f46427l;
            this.f46442f = kotlin.random.c.f39167a.c();
        }

        private final void b(int i10) {
            if (i10 != 0) {
                a.f46425j.addAndGet(a.this, -2097152);
                if (this.f46439c != d.TERMINATED) {
                    this.f46439c = d.DORMANT;
                }
            }
        }

        private final void c(int i10) {
            if (i10 != 0 && u(d.BLOCKING)) {
                a.this.b0();
            }
        }

        private final void d(h hVar) {
            int b10 = hVar.f46455b.b();
            k(b10);
            c(b10);
            a.this.W(hVar);
            b(b10);
        }

        private final h e(boolean z10) {
            boolean z11;
            h o10;
            h o11;
            if (z10) {
                if (m(a.this.f46428a * 2) == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11 && (o11 = o()) != null) {
                    return o11;
                }
                h g10 = this.f46437a.g();
                if (g10 != null) {
                    return g10;
                }
                if (!z11 && (o10 = o()) != null) {
                    return o10;
                }
            } else {
                h o12 = o();
                if (o12 != null) {
                    return o12;
                }
            }
            return v(3);
        }

        private final h f() {
            h h10 = this.f46437a.h();
            if (h10 != null) {
                return h10;
            }
            h hVar = (h) a.this.f46433f.d();
            if (hVar == null) {
                return v(1);
            }
            return hVar;
        }

        @NotNull
        public static final AtomicIntegerFieldUpdater j() {
            return f46436i;
        }

        private final void k(int i10) {
            this.f46440d = 0;
            if (this.f46439c == d.PARKING) {
                this.f46439c = d.BLOCKING;
            }
        }

        private final boolean l() {
            return this.nextParkedWorker != a.f46427l;
        }

        private final void n() {
            if (this.f46440d == 0) {
                this.f46440d = System.nanoTime() + a.this.f46430c;
            }
            LockSupport.parkNanos(a.this.f46430c);
            if (System.nanoTime() - this.f46440d >= 0) {
                this.f46440d = 0;
                w();
            }
        }

        private final h o() {
            if (m(2) == 0) {
                h hVar = (h) a.this.f46432e.d();
                if (hVar != null) {
                    return hVar;
                }
                return (h) a.this.f46433f.d();
            }
            h hVar2 = (h) a.this.f46433f.d();
            if (hVar2 != null) {
                return hVar2;
            }
            return (h) a.this.f46432e.d();
        }

        private final void p() {
            loop0:
            while (true) {
                boolean z10 = false;
                while (!a.this.isTerminated() && this.f46439c != d.TERMINATED) {
                    h g10 = g(this.f46443g);
                    if (g10 != null) {
                        this.f46441e = 0;
                        d(g10);
                    } else {
                        this.f46443g = false;
                        if (this.f46441e == 0) {
                            t();
                        } else if (!z10) {
                            z10 = true;
                        } else {
                            u(d.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f46441e);
                            this.f46441e = 0;
                        }
                    }
                }
            }
            u(d.TERMINATED);
        }

        private final boolean s() {
            boolean z10;
            if (this.f46439c != d.CPU_ACQUIRED) {
                a aVar = a.this;
                AtomicLongFieldUpdater a10 = a.f46425j;
                while (true) {
                    long j10 = a10.get(aVar);
                    if (((int) ((9223367638808264704L & j10) >> 42)) != 0) {
                        if (a.f46425j.compareAndSet(aVar, j10, j10 - 4398046511104L)) {
                            z10 = true;
                            break;
                        }
                    } else {
                        z10 = false;
                        break;
                    }
                }
                if (!z10) {
                    return false;
                }
                this.f46439c = d.CPU_ACQUIRED;
            }
            return true;
        }

        private final void t() {
            if (!l()) {
                a.this.L(this);
                return;
            }
            f46436i.set(this, -1);
            while (l() && f46436i.get(this) == -1 && !a.this.isTerminated() && this.f46439c != d.TERMINATED) {
                u(d.PARKING);
                Thread.interrupted();
                n();
            }
        }

        private final h v(int i10) {
            int i11 = (int) (a.f46425j.get(a.this) & 2097151);
            if (i11 < 2) {
                return null;
            }
            int m10 = m(i11);
            a aVar = a.this;
            long j10 = Long.MAX_VALUE;
            for (int i12 = 0; i12 < i11; i12++) {
                m10++;
                if (m10 > i11) {
                    m10 = 1;
                }
                c b10 = aVar.f46434g.b(m10);
                if (b10 == null || b10 == this) {
                    int i13 = i10;
                } else {
                    long n10 = b10.f46437a.n(i10, this.f46438b);
                    if (n10 == -1) {
                        m0<h> m0Var = this.f46438b;
                        h hVar = (h) m0Var.f39149a;
                        m0Var.f39149a = null;
                        return hVar;
                    } else if (n10 > 0) {
                        j10 = Math.min(j10, n10);
                    }
                }
            }
            if (j10 == Long.MAX_VALUE) {
                j10 = 0;
            }
            this.f46441e = j10;
            return null;
        }

        private final void w() {
            a aVar = a.this;
            synchronized (aVar.f46434g) {
                if (!aVar.isTerminated()) {
                    if (((int) (a.f46425j.get(aVar) & 2097151)) > aVar.f46428a) {
                        if (f46436i.compareAndSet(this, -1, 1)) {
                            int i10 = this.indexInArray;
                            q(0);
                            aVar.V(this, i10, 0);
                            int andDecrement = (int) (a.f46425j.getAndDecrement(aVar) & 2097151);
                            if (andDecrement != i10) {
                                c b10 = aVar.f46434g.b(andDecrement);
                                aVar.f46434g.c(i10, b10);
                                b10.q(i10);
                                aVar.V(b10, andDecrement, i10);
                            }
                            aVar.f46434g.c(andDecrement, null);
                            Unit unit = Unit.f39065a;
                            this.f46439c = d.TERMINATED;
                        }
                    }
                }
            }
        }

        public final h g(boolean z10) {
            if (s()) {
                return e(z10);
            }
            return f();
        }

        public final int h() {
            return this.indexInArray;
        }

        public final Object i() {
            return this.nextParkedWorker;
        }

        public final int m(int i10) {
            int i11 = this.f46442f;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.f46442f = i14;
            int i15 = i10 - 1;
            if ((i15 & i10) == 0) {
                return i14 & i15;
            }
            return (i14 & Integer.MAX_VALUE) % i10;
        }

        public final void q(int i10) {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(a.this.f46431d);
            sb2.append("-worker-");
            if (i10 == 0) {
                str = "TERMINATED";
            } else {
                str = String.valueOf(i10);
            }
            sb2.append(str);
            setName(sb2.toString());
            this.indexInArray = i10;
        }

        public final void r(Object obj) {
            this.nextParkedWorker = obj;
        }

        public void run() {
            p();
        }

        public final boolean u(@NotNull d dVar) {
            boolean z10;
            d dVar2 = this.f46439c;
            if (dVar2 == d.CPU_ACQUIRED) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                a.f46425j.addAndGet(a.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.f46439c = dVar;
            }
            return z10;
        }

        public c(a aVar, int i10) {
            this();
            q(i10);
        }
    }
}
