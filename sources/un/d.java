package un;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.t;
import ln.g3;
import ln.o;
import org.jetbrains.annotations.NotNull;
import tn.j;

public class d {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f46657c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final AtomicLongFieldUpdater f46658d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f46659e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final AtomicLongFieldUpdater f46660f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f46661g;
    private volatile int _availablePermits;

    /* renamed from: a  reason: collision with root package name */
    private final int f46662a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function1<Throwable, Unit> f46663b;
    private volatile long deqIdx;
    private volatile long enqIdx;
    private volatile Object head;
    private volatile Object tail;

    /* synthetic */ class a extends p implements Function2<Long, f, f> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f46664a = new a();

        a() {
            super(2, e.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return j(((Number) obj).longValue(), (f) obj2);
        }

        @NotNull
        public final f j(long j10, f fVar) {
            return e.h(j10, fVar);
        }
    }

    static final class b extends t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f46665l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(d dVar) {
            super(1);
            this.f46665l = dVar;
        }

        public final void b(@NotNull Throwable th2) {
            this.f46665l.i();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Throwable) obj);
            return Unit.f39065a;
        }
    }

    /* synthetic */ class c extends p implements Function2<Long, f, f> {

        /* renamed from: a  reason: collision with root package name */
        public static final c f46666a = new c();

        c() {
            super(2, e.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return j(((Number) obj).longValue(), (f) obj2);
        }

        @NotNull
        public final f j(long j10, f fVar) {
            return e.h(j10, fVar);
        }
    }

    static {
        Class<Object> cls = Object.class;
        Class<d> cls2 = d.class;
        f46657c = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, TtmlNode.TAG_HEAD);
        f46658d = AtomicLongFieldUpdater.newUpdater(cls2, "deqIdx");
        f46659e = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "tail");
        f46660f = AtomicLongFieldUpdater.newUpdater(cls2, "enqIdx");
        f46661g = AtomicIntegerFieldUpdater.newUpdater(cls2, "_availablePermits");
    }

    public d(int i10, int i11) {
        boolean z10;
        this.f46662a = i10;
        boolean z11 = true;
        if (i10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if ((i11 < 0 || i11 > i10) ? false : z11) {
                f fVar = new f(0, (f) null, 2);
                this.head = fVar;
                this.tail = fVar;
                this._availablePermits = i10 - i11;
                this.f46663b = new b(this);
                return;
            }
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i10).toString());
        }
        throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i10).toString());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0051, code lost:
        continue;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0037, code lost:
        r10 = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean e(ln.g3 r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = f46659e
            java.lang.Object r3 = r2.get(r0)
            un.f r3 = (un.f) r3
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = f46660f
            long r4 = r4.getAndIncrement(r0)
            un.d$a r6 = un.d.a.f46664a
            int r7 = un.e.f46672f
            long r7 = (long) r7
            long r7 = r4 / r7
        L_0x001b:
            java.lang.Object r9 = qn.d.c(r3, r7, r6)
            boolean r10 = qn.f0.c(r9)
            if (r10 != 0) goto L_0x005e
            qn.e0 r10 = qn.f0.b(r9)
        L_0x0029:
            java.lang.Object r13 = r2.get(r0)
            qn.e0 r13 = (qn.e0) r13
            long r14 = r13.f45847c
            long r11 = r10.f45847c
            int r16 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            if (r16 < 0) goto L_0x0039
        L_0x0037:
            r10 = 1
            goto L_0x0051
        L_0x0039:
            boolean r11 = r10.q()
            if (r11 != 0) goto L_0x0041
            r10 = 0
            goto L_0x0051
        L_0x0041:
            boolean r11 = androidx.concurrent.futures.b.a(r2, r0, r13, r10)
            if (r11 == 0) goto L_0x0054
            boolean r10 = r13.m()
            if (r10 == 0) goto L_0x0037
            r13.k()
            goto L_0x0037
        L_0x0051:
            if (r10 == 0) goto L_0x001b
            goto L_0x005e
        L_0x0054:
            boolean r11 = r10.m()
            if (r11 == 0) goto L_0x0029
            r10.k()
            goto L_0x0029
        L_0x005e:
            qn.e0 r2 = qn.f0.b(r9)
            un.f r2 = (un.f) r2
            int r3 = un.e.f46672f
            long r6 = (long) r3
            long r4 = r4 % r6
            int r3 = (int) r4
            r4 = 0
            java.util.concurrent.atomic.AtomicReferenceArray r5 = r2.r()
            boolean r4 = com.google.common.util.concurrent.r.a(r5, r3, r4, r1)
            if (r4 == 0) goto L_0x007b
            r1.c(r2, r3)
            r1 = 1
            return r1
        L_0x007b:
            qn.h0 r4 = un.e.f46668b
            qn.h0 r5 = un.e.f46669c
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r2.r()
            boolean r2 = com.google.common.util.concurrent.r.a(r2, r3, r4, r5)
            if (r2 == 0) goto L_0x00c4
            boolean r2 = r1 instanceof ln.o
            if (r2 == 0) goto L_0x009c
            ln.o r1 = (ln.o) r1
            kotlin.Unit r2 = kotlin.Unit.f39065a
            kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> r3 = r0.f46663b
            r1.h(r2, r3)
        L_0x009a:
            r1 = 1
            goto L_0x00a8
        L_0x009c:
            boolean r2 = r1 instanceof tn.j
            if (r2 == 0) goto L_0x00a9
            tn.j r1 = (tn.j) r1
            kotlin.Unit r2 = kotlin.Unit.f39065a
            r1.b(r2)
            goto L_0x009a
        L_0x00a8:
            return r1
        L_0x00a9:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "unexpected: "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L_0x00c4:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: un.d.e(ln.g3):boolean");
    }

    /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: 
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    private final void f() {
        /*
            r3 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = f46661g
            int r1 = r0.get(r3)
            int r2 = r3.f46662a
            if (r1 <= r2) goto L_0x0010
            boolean r0 = r0.compareAndSet(r3, r1, r2)
            if (r0 == 0) goto L_0x0000
        L_0x0010:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: un.d.f():void");
    }

    private final int g() {
        int andDecrement;
        do {
            andDecrement = f46661g.getAndDecrement(this);
        } while (andDecrement > this.f46662a);
        return andDecrement;
    }

    private final boolean k(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            Object r10 = oVar.r(Unit.f39065a, (Object) null, this.f46663b);
            if (r10 == null) {
                return false;
            }
            oVar.w(r10);
            return true;
        } else if (obj instanceof j) {
            return ((j) obj).f(this, Unit.f39065a);
        } else {
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x004f, code lost:
        continue;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0035, code lost:
        r9 = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean l() {
        /*
            r16 = this;
            r0 = r16
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = f46657c
            java.lang.Object r2 = r1.get(r0)
            un.f r2 = (un.f) r2
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = f46658d
            long r3 = r3.getAndIncrement(r0)
            int r5 = un.e.f46672f
            long r5 = (long) r5
            long r5 = r3 / r5
            un.d$c r7 = un.d.c.f46666a
        L_0x0019:
            java.lang.Object r8 = qn.d.c(r2, r5, r7)
            boolean r9 = qn.f0.c(r8)
            if (r9 != 0) goto L_0x005c
            qn.e0 r9 = qn.f0.b(r8)
        L_0x0027:
            java.lang.Object r12 = r1.get(r0)
            qn.e0 r12 = (qn.e0) r12
            long r13 = r12.f45847c
            long r10 = r9.f45847c
            int r15 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r15 < 0) goto L_0x0037
        L_0x0035:
            r9 = 1
            goto L_0x004f
        L_0x0037:
            boolean r10 = r9.q()
            if (r10 != 0) goto L_0x003f
            r9 = 0
            goto L_0x004f
        L_0x003f:
            boolean r10 = androidx.concurrent.futures.b.a(r1, r0, r12, r9)
            if (r10 == 0) goto L_0x0052
            boolean r9 = r12.m()
            if (r9 == 0) goto L_0x0035
            r12.k()
            goto L_0x0035
        L_0x004f:
            if (r9 == 0) goto L_0x0019
            goto L_0x005c
        L_0x0052:
            boolean r10 = r9.m()
            if (r10 == 0) goto L_0x0027
            r9.k()
            goto L_0x0027
        L_0x005c:
            qn.e0 r1 = qn.f0.b(r8)
            un.f r1 = (un.f) r1
            r1.b()
            long r7 = r1.f45847c
            int r2 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r2 <= 0) goto L_0x006d
            r2 = 0
            return r2
        L_0x006d:
            int r2 = un.e.f46672f
            long r5 = (long) r2
            long r3 = r3 % r5
            int r2 = (int) r3
            qn.h0 r3 = un.e.f46668b
            java.util.concurrent.atomic.AtomicReferenceArray r4 = r1.r()
            java.lang.Object r3 = r4.getAndSet(r2, r3)
            if (r3 != 0) goto L_0x00b0
            int r3 = un.e.f46667a
            r10 = 0
        L_0x0087:
            if (r10 >= r3) goto L_0x009d
            java.util.concurrent.atomic.AtomicReferenceArray r4 = r1.r()
            java.lang.Object r4 = r4.get(r2)
            qn.h0 r5 = un.e.f46669c
            if (r4 != r5) goto L_0x0099
            r4 = 1
            return r4
        L_0x0099:
            r4 = 1
            int r10 = r10 + 1
            goto L_0x0087
        L_0x009d:
            r4 = 1
            qn.h0 r3 = un.e.f46668b
            qn.h0 r5 = un.e.f46670d
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r1.r()
            boolean r1 = com.google.common.util.concurrent.r.a(r1, r2, r3, r5)
            r1 = r1 ^ r4
            return r1
        L_0x00b0:
            qn.h0 r1 = un.e.f46671e
            if (r3 != r1) goto L_0x00b8
            r1 = 0
            return r1
        L_0x00b8:
            boolean r1 = r0.k(r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: un.d.l():boolean");
    }

    /* access modifiers changed from: protected */
    public final void d(@NotNull o<? super Unit> oVar) {
        while (g() <= 0) {
            if (e((g3) oVar)) {
                return;
            }
        }
        oVar.h(Unit.f39065a, this.f46663b);
    }

    public int h() {
        return Math.max(f46661g.get(this), 0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void i() {
        /*
            r3 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = f46661g
            int r0 = r0.getAndIncrement(r3)
            int r1 = r3.f46662a
            if (r0 >= r1) goto L_0x0014
            if (r0 < 0) goto L_0x000d
            return
        L_0x000d:
            boolean r0 = r3.l()
            if (r0 == 0) goto L_0x0000
            return
        L_0x0014:
            r3.f()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "The number of released permits cannot be greater than "
            r1.append(r2)
            int r2 = r3.f46662a
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: un.d.i():void");
    }

    public boolean j() {
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f46661g;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 > this.f46662a) {
                f();
            } else if (i10 <= 0) {
                return false;
            } else {
                if (atomicIntegerFieldUpdater.compareAndSet(this, i10, i10 - 1)) {
                    return true;
                }
            }
        }
    }
}
