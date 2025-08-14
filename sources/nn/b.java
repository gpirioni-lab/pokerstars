package nn;

import cl.n;
import com.google.common.primitives.Longs;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t0;
import ln.g3;
import ln.o;
import ln.p;
import ln.r;
import org.jetbrains.annotations.NotNull;
import qn.e0;
import qn.f0;
import qn.g0;
import qn.h0;
import qn.q0;
import qn.z;
import sk.t;
import sk.u;
import tn.i;
import tn.j;
import tn.l;

public class b<E> implements d<E> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f44135d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f44136e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final AtomicLongFieldUpdater f44137f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final AtomicLongFieldUpdater f44138g;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f44139h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f44140i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f44141j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f44142k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f44143l;
    private volatile Object _closeCause;

    /* renamed from: a  reason: collision with root package name */
    private final int f44144a;

    /* renamed from: b  reason: collision with root package name */
    public final Function1<E, Unit> f44145b;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;

    /* renamed from: c  reason: collision with root package name */
    private final n<j<?>, Object, Object, Function1<Throwable, Unit>> f44146c;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    private final class a implements f<E>, g3 {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public Object f44147a = c.f44183p;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public p<? super Boolean> f44148b;

        public a() {
        }

        private final Object f(i<E> iVar, int i10, long j10, kotlin.coroutines.d<? super Boolean> dVar) {
            Boolean a10;
            b<E> bVar = b.this;
            p b10 = r.b(c.d(dVar));
            try {
                this.f44148b = b10;
                Object B = bVar.N0(iVar, i10, j10, this);
                if (B == c.f44180m) {
                    bVar.u0(this, iVar, i10);
                } else {
                    Function1<Throwable, Unit> function1 = null;
                    if (B == c.f44182o) {
                        if (j10 < bVar.V()) {
                            iVar.b();
                        }
                        i iVar2 = (i) b.f44140i.get(bVar);
                        while (true) {
                            if (bVar.c0()) {
                                h();
                                break;
                            }
                            long andIncrement = b.f44136e.getAndIncrement(bVar);
                            int i11 = c.f44169b;
                            long j11 = andIncrement / ((long) i11);
                            int i12 = (int) (andIncrement % ((long) i11));
                            if (iVar2.f45847c != j11) {
                                i b11 = bVar.O(j11, iVar2);
                                if (b11 != null) {
                                    iVar2 = b11;
                                }
                            }
                            Object B2 = bVar.N0(iVar2, i12, andIncrement, this);
                            if (B2 == c.f44180m) {
                                bVar.u0(this, iVar2, i12);
                                break;
                            } else if (B2 == c.f44182o) {
                                if (andIncrement < bVar.V()) {
                                    iVar2.b();
                                }
                            } else if (B2 != c.f44181n) {
                                iVar2.b();
                                this.f44147a = B2;
                                this.f44148b = null;
                                a10 = kotlin.coroutines.jvm.internal.b.a(true);
                                Function1<E, Unit> function12 = bVar.f44145b;
                                if (function12 != null) {
                                    function1 = z.a(function12, B2, b10.getContext());
                                }
                            } else {
                                throw new IllegalStateException("unexpected".toString());
                            }
                        }
                    } else {
                        iVar.b();
                        this.f44147a = B;
                        this.f44148b = null;
                        a10 = kotlin.coroutines.jvm.internal.b.a(true);
                        Function1<E, Unit> function13 = bVar.f44145b;
                        if (function13 != null) {
                            function1 = z.a(function13, B, b10.getContext());
                        }
                    }
                    b10.h(a10, function1);
                }
                Object z10 = b10.z();
                if (z10 == d.f()) {
                    h.c(dVar);
                }
                return z10;
            } catch (Throwable th2) {
                b10.K();
                throw th2;
            }
        }

        private final boolean g() {
            this.f44147a = c.z();
            Throwable R = b.this.R();
            if (R == null) {
                return false;
            }
            throw g0.a(R);
        }

        /* access modifiers changed from: private */
        public final void h() {
            p<? super Boolean> pVar = this.f44148b;
            this.f44148b = null;
            this.f44147a = c.z();
            Throwable R = b.this.R();
            if (R == null) {
                t.a aVar = t.f39789b;
                pVar.resumeWith(t.b(Boolean.FALSE));
                return;
            }
            t.a aVar2 = t.f39789b;
            pVar.resumeWith(t.b(u.a(R)));
        }

        public Object a(@NotNull kotlin.coroutines.d<? super Boolean> dVar) {
            i iVar;
            b<E> bVar = b.this;
            i iVar2 = (i) b.f44140i.get(bVar);
            while (!bVar.c0()) {
                long andIncrement = b.f44136e.getAndIncrement(bVar);
                int i10 = c.f44169b;
                long j10 = andIncrement / ((long) i10);
                int i11 = (int) (andIncrement % ((long) i10));
                if (iVar2.f45847c != j10) {
                    i b10 = bVar.O(j10, iVar2);
                    if (b10 == null) {
                        continue;
                    } else {
                        iVar = b10;
                    }
                } else {
                    iVar = iVar2;
                }
                Object B = bVar.N0(iVar, i11, andIncrement, (Object) null);
                if (B == c.f44180m) {
                    throw new IllegalStateException("unreachable".toString());
                } else if (B == c.f44182o) {
                    if (andIncrement < bVar.V()) {
                        iVar.b();
                    }
                    iVar2 = iVar;
                } else if (B == c.f44181n) {
                    return f(iVar, i11, andIncrement, dVar);
                } else {
                    iVar.b();
                    this.f44147a = B;
                    return kotlin.coroutines.jvm.internal.b.a(true);
                }
            }
            return kotlin.coroutines.jvm.internal.b.a(g());
        }

        public void c(@NotNull e0<?> e0Var, int i10) {
            p<? super Boolean> pVar = this.f44148b;
            if (pVar != null) {
                pVar.c(e0Var, i10);
            }
        }

        public final boolean i(E e10) {
            p<? super Boolean> pVar = this.f44148b;
            Function1<Throwable, Unit> function1 = null;
            this.f44148b = null;
            this.f44147a = e10;
            Boolean bool = Boolean.TRUE;
            Function1<E, Unit> function12 = b.this.f44145b;
            if (function12 != null) {
                function1 = z.a(function12, e10, pVar.getContext());
            }
            return c.B(pVar, bool, function1);
        }

        public final void j() {
            p<? super Boolean> pVar = this.f44148b;
            this.f44148b = null;
            this.f44147a = c.z();
            Throwable R = b.this.R();
            if (R == null) {
                t.a aVar = t.f39789b;
                pVar.resumeWith(t.b(Boolean.FALSE));
                return;
            }
            t.a aVar2 = t.f39789b;
            pVar.resumeWith(t.b(u.a(R)));
        }

        public E next() {
            boolean z10;
            E e10 = this.f44147a;
            if (e10 != c.f44183p) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f44147a = c.f44183p;
                if (e10 != c.z()) {
                    return e10;
                }
                throw g0.a(b.this.S());
            }
            throw new IllegalStateException("`hasNext()` has not been invoked".toString());
        }
    }

    /* renamed from: nn.b$b  reason: collision with other inner class name */
    private static final class C0821b implements g3 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final o<Boolean> f44150a;

        /* renamed from: b  reason: collision with root package name */
        private final /* synthetic */ p<Boolean> f44151b;

        @NotNull
        public final o<Boolean> a() {
            return this.f44150a;
        }

        public void c(@NotNull e0<?> e0Var, int i10) {
            this.f44151b.c(e0Var, i10);
        }
    }

    /* synthetic */ class c extends kotlin.jvm.internal.p implements n<b<?>, j<?>, Object, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public static final c f44152a = new c();

        c() {
            super(3, b.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            j((b) obj, (j) obj2, obj3);
            return Unit.f39065a;
        }

        public final void j(@NotNull b<?> bVar, @NotNull j<?> jVar, Object obj) {
            bVar.B0(jVar, obj);
        }
    }

    /* synthetic */ class d extends kotlin.jvm.internal.p implements n<b<?>, Object, Object, Object> {

        /* renamed from: a  reason: collision with root package name */
        public static final d f44153a = new d();

        d() {
            super(3, b.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        /* renamed from: j */
        public final Object invoke(@NotNull b<?> bVar, Object obj, Object obj2) {
            return bVar.w0(obj, obj2);
        }
    }

    static final class e extends kotlin.jvm.internal.t implements n<j<?>, Object, Object, Function1<? super Throwable, ? extends Unit>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ b<E> f44154l;

        static final class a extends kotlin.jvm.internal.t implements Function1<Throwable, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Object f44155l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ b<E> f44156m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ j<?> f44157n;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(Object obj, b<E> bVar, j<?> jVar) {
                super(1);
                this.f44155l = obj;
                this.f44156m = bVar;
                this.f44157n = jVar;
            }

            public final void b(@NotNull Throwable th2) {
                if (this.f44155l != c.z()) {
                    z.b(this.f44156m.f44145b, this.f44155l, this.f44157n.getContext());
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b((Throwable) obj);
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(b<E> bVar) {
            super(3);
            this.f44154l = bVar;
        }

        @NotNull
        /* renamed from: a */
        public final Function1<Throwable, Unit> invoke(@NotNull j<?> jVar, Object obj, Object obj2) {
            return new a(obj2, this.f44154l, jVar);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", l = {739}, m = "receiveCatching-JP2dKIU$suspendImpl")
    static final class f<E> extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        /* synthetic */ Object f44158q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ b<E> f44159r;

        /* renamed from: s  reason: collision with root package name */
        int f44160s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(b<E> bVar, kotlin.coroutines.d<? super f> dVar) {
            super(dVar);
            this.f44159r = bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f44158q = obj;
            this.f44160s |= Integer.MIN_VALUE;
            Object y02 = b.y0(this.f44159r, this);
            return y02 == d.f() ? y02 : h.b(y02);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", l = {3056}, m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk")
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f44161q;

        /* renamed from: r  reason: collision with root package name */
        Object f44162r;

        /* renamed from: s  reason: collision with root package name */
        int f44163s;

        /* renamed from: t  reason: collision with root package name */
        long f44164t;

        /* renamed from: u  reason: collision with root package name */
        /* synthetic */ Object f44165u;

        /* renamed from: v  reason: collision with root package name */
        final /* synthetic */ b<E> f44166v;

        /* renamed from: w  reason: collision with root package name */
        int f44167w;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(b<E> bVar, kotlin.coroutines.d<? super g> dVar) {
            super(dVar);
            this.f44166v = bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f44165u = obj;
            this.f44167w |= Integer.MIN_VALUE;
            Object z10 = this.f44166v.z0((i) null, 0, 0, this);
            return z10 == d.f() ? z10 : h.b(z10);
        }
    }

    static {
        Class<Object> cls = Object.class;
        Class<b> cls2 = b.class;
        f44135d = AtomicLongFieldUpdater.newUpdater(cls2, "sendersAndCloseStatus");
        f44136e = AtomicLongFieldUpdater.newUpdater(cls2, "receivers");
        f44137f = AtomicLongFieldUpdater.newUpdater(cls2, "bufferEnd");
        f44138g = AtomicLongFieldUpdater.newUpdater(cls2, "completedExpandBuffersAndPauseFlag");
        f44139h = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "sendSegment");
        f44140i = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "receiveSegment");
        f44141j = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "bufferEndSegment");
        f44142k = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "_closeCause");
        f44143l = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "closeHandler");
    }

    public b(int i10, Function1<? super E, Unit> function1) {
        boolean z10;
        e eVar;
        this.f44144a = i10;
        this.f44145b = function1;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.bufferEnd = c.A(i10);
            this.completedExpandBuffersAndPauseFlag = Q();
            i iVar = new i(0, (i) null, this, 3);
            this.sendSegment = iVar;
            this.receiveSegment = iVar;
            this.bufferEndSegment = g0() ? c.f44168a : iVar;
            if (function1 != null) {
                eVar = new e(this);
            } else {
                eVar = null;
            }
            this.f44146c = eVar;
            this._closeCause = c.f44186s;
            return;
        }
        throw new IllegalArgumentException(("Invalid channel capacity: " + i10 + ", should be >=0").toString());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: ln.p} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: tn.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: kotlin.jvm.functions.Function1<E, kotlin.Unit>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: tn.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: tn.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v11, resolved type: kotlin.jvm.functions.Function1<E, kotlin.Unit>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v6, resolved type: tn.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: tn.i} */
    /* JADX WARNING: type inference failed for: r7v2, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.Object A0(nn.i<E> r9, int r10, long r11, kotlin.coroutines.d<? super E> r13) {
        /*
            r8 = this;
            kotlin.coroutines.d r0 = vk.c.d(r13)
            ln.p r0 = ln.r.b(r0)
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r6 = r0
            java.lang.Object r1 = r1.N0(r2, r3, r4, r6)     // Catch:{ all -> 0x00d1 }
            qn.h0 r2 = nn.c.f44180m     // Catch:{ all -> 0x00d1 }
            if (r1 != r2) goto L_0x001c
            r8.u0(r0, r9, r10)     // Catch:{ all -> 0x00d1 }
            goto L_0x00c3
        L_0x001c:
            qn.h0 r10 = nn.c.f44182o     // Catch:{ all -> 0x00d1 }
            r7 = 0
            if (r1 != r10) goto L_0x00b3
            long r1 = r8.V()     // Catch:{ all -> 0x00d1 }
            int r10 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r10 >= 0) goto L_0x002e
            r9.b()     // Catch:{ all -> 0x00d1 }
        L_0x002e:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r9 = f44140i     // Catch:{ all -> 0x00d1 }
            java.lang.Object r9 = r9.get(r8)     // Catch:{ all -> 0x00d1 }
            nn.i r9 = (nn.i) r9     // Catch:{ all -> 0x00d1 }
        L_0x0038:
            boolean r10 = r8.c0()     // Catch:{ all -> 0x00d1 }
            if (r10 == 0) goto L_0x0043
            r8.o0(r0)     // Catch:{ all -> 0x00d1 }
            goto L_0x00c3
        L_0x0043:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r10 = f44136e     // Catch:{ all -> 0x00d1 }
            long r10 = r10.getAndIncrement(r8)     // Catch:{ all -> 0x00d1 }
            int r12 = nn.c.f44169b     // Catch:{ all -> 0x00d1 }
            long r1 = (long) r12     // Catch:{ all -> 0x00d1 }
            long r1 = r10 / r1
            long r3 = (long) r12     // Catch:{ all -> 0x00d1 }
            long r3 = r10 % r3
            int r12 = (int) r3     // Catch:{ all -> 0x00d1 }
            long r3 = r9.f45847c     // Catch:{ all -> 0x00d1 }
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 == 0) goto L_0x0062
            nn.i r1 = r8.O(r1, r9)     // Catch:{ all -> 0x00d1 }
            if (r1 != 0) goto L_0x0061
            goto L_0x0038
        L_0x0061:
            r9 = r1
        L_0x0062:
            r1 = r8
            r2 = r9
            r3 = r12
            r4 = r10
            r6 = r0
            java.lang.Object r1 = r1.N0(r2, r3, r4, r6)     // Catch:{ all -> 0x00d1 }
            qn.h0 r2 = nn.c.f44180m     // Catch:{ all -> 0x00d1 }
            if (r1 != r2) goto L_0x007c
            boolean r10 = r0 instanceof ln.g3     // Catch:{ all -> 0x00d1 }
            if (r10 == 0) goto L_0x0076
            r7 = r0
        L_0x0076:
            if (r7 == 0) goto L_0x00c3
            r8.u0(r7, r9, r12)     // Catch:{ all -> 0x00d1 }
            goto L_0x00c3
        L_0x007c:
            qn.h0 r12 = nn.c.f44182o     // Catch:{ all -> 0x00d1 }
            if (r1 != r12) goto L_0x008e
            long r1 = r8.V()     // Catch:{ all -> 0x00d1 }
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 >= 0) goto L_0x0038
            r9.b()     // Catch:{ all -> 0x00d1 }
            goto L_0x0038
        L_0x008e:
            qn.h0 r10 = nn.c.f44181n     // Catch:{ all -> 0x00d1 }
            if (r1 == r10) goto L_0x00a7
            r9.b()     // Catch:{ all -> 0x00d1 }
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r9 = r8.f44145b     // Catch:{ all -> 0x00d1 }
            if (r9 == 0) goto L_0x00a3
            kotlin.coroutines.CoroutineContext r10 = r0.getContext()     // Catch:{ all -> 0x00d1 }
            kotlin.jvm.functions.Function1 r7 = qn.z.a(r9, r1, r10)     // Catch:{ all -> 0x00d1 }
        L_0x00a3:
            r0.h(r1, r7)     // Catch:{ all -> 0x00d1 }
            goto L_0x00c3
        L_0x00a7:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00d1 }
            java.lang.String r10 = "unexpected"
            java.lang.String r10 = r10.toString()     // Catch:{ all -> 0x00d1 }
            r9.<init>(r10)     // Catch:{ all -> 0x00d1 }
            throw r9     // Catch:{ all -> 0x00d1 }
        L_0x00b3:
            r9.b()     // Catch:{ all -> 0x00d1 }
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r9 = r8.f44145b     // Catch:{ all -> 0x00d1 }
            if (r9 == 0) goto L_0x00a3
            kotlin.coroutines.CoroutineContext r10 = r0.getContext()     // Catch:{ all -> 0x00d1 }
            kotlin.jvm.functions.Function1 r7 = qn.z.a(r9, r1, r10)     // Catch:{ all -> 0x00d1 }
            goto L_0x00a3
        L_0x00c3:
            java.lang.Object r9 = r0.z()
            java.lang.Object r10 = vk.d.f()
            if (r9 != r10) goto L_0x00d0
            kotlin.coroutines.jvm.internal.h.c(r13)
        L_0x00d0:
            return r9
        L_0x00d1:
            r9 = move-exception
            r0.K()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: nn.b.A0(nn.i, int, long, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final void B0(j<?> jVar, Object obj) {
        g3 g3Var;
        i iVar = (i) f44140i.get(this);
        while (!c0()) {
            long andIncrement = f44136e.getAndIncrement(this);
            int i10 = c.f44169b;
            long j10 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (iVar.f45847c != j10) {
                i b10 = O(j10, iVar);
                if (b10 == null) {
                    continue;
                } else {
                    iVar = b10;
                }
            }
            Object B = N0(iVar, i11, andIncrement, jVar);
            if (B == c.f44180m) {
                if (jVar instanceof g3) {
                    g3Var = (g3) jVar;
                } else {
                    g3Var = null;
                }
                if (g3Var != null) {
                    u0(g3Var, iVar, i11);
                    return;
                }
                return;
            } else if (B == c.f44182o) {
                if (andIncrement < V()) {
                    iVar.b();
                }
            } else if (B != c.f44181n) {
                iVar.b();
                jVar.b(B);
                return;
            } else {
                throw new IllegalStateException("unexpected".toString());
            }
        }
        p0(jVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00b4, code lost:
        r13 = (nn.i) r13.g();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void C0(nn.i<E> r13) {
        /*
            r12 = this;
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r0 = r12.f44145b
            r1 = 0
            r2 = 1
            java.lang.Object r3 = qn.n.b(r1, r2, r1)
        L_0x0008:
            int r4 = nn.c.f44169b
            int r4 = r4 - r2
        L_0x000b:
            r5 = -1
            if (r5 >= r4) goto L_0x00b4
            long r6 = r13.f45847c
            int r8 = nn.c.f44169b
            long r8 = (long) r8
            long r6 = r6 * r8
            long r8 = (long) r4
            long r6 = r6 + r8
        L_0x0017:
            java.lang.Object r8 = r13.w(r4)
            qn.h0 r9 = nn.c.f44176i
            if (r8 == r9) goto L_0x00bc
            qn.h0 r9 = nn.c.f44171d
            if (r8 != r9) goto L_0x0049
            long r9 = r12.T()
            int r11 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r11 < 0) goto L_0x00bc
            qn.h0 r9 = nn.c.z()
            boolean r8 = r13.r(r4, r8, r9)
            if (r8 == 0) goto L_0x0017
            if (r0 == 0) goto L_0x0041
            java.lang.Object r5 = r13.v(r4)
            qn.q0 r1 = qn.z.c(r0, r5, r1)
        L_0x0041:
            r13.s(r4)
            r13.p()
            goto L_0x00b0
        L_0x0049:
            qn.h0 r9 = nn.c.f44172e
            if (r8 == r9) goto L_0x00a3
            if (r8 != 0) goto L_0x0052
            goto L_0x00a3
        L_0x0052:
            boolean r9 = r8 instanceof ln.g3
            if (r9 != 0) goto L_0x006f
            boolean r9 = r8 instanceof nn.v
            if (r9 == 0) goto L_0x005b
            goto L_0x006f
        L_0x005b:
            qn.h0 r9 = nn.c.f44174g
            if (r8 == r9) goto L_0x00bc
            qn.h0 r9 = nn.c.f44173f
            if (r8 != r9) goto L_0x0068
            goto L_0x00bc
        L_0x0068:
            qn.h0 r9 = nn.c.f44174g
            if (r8 == r9) goto L_0x0017
            goto L_0x00b0
        L_0x006f:
            long r9 = r12.T()
            int r11 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r11 < 0) goto L_0x00bc
            boolean r9 = r8 instanceof nn.v
            if (r9 == 0) goto L_0x0081
            r9 = r8
            nn.v r9 = (nn.v) r9
            ln.g3 r9 = r9.f44210a
            goto L_0x0084
        L_0x0081:
            r9 = r8
            ln.g3 r9 = (ln.g3) r9
        L_0x0084:
            qn.h0 r10 = nn.c.z()
            boolean r8 = r13.r(r4, r8, r10)
            if (r8 == 0) goto L_0x0017
            if (r0 == 0) goto L_0x0098
            java.lang.Object r5 = r13.v(r4)
            qn.q0 r1 = qn.z.c(r0, r5, r1)
        L_0x0098:
            java.lang.Object r3 = qn.n.c(r3, r9)
            r13.s(r4)
            r13.p()
            goto L_0x00b0
        L_0x00a3:
            qn.h0 r9 = nn.c.z()
            boolean r8 = r13.r(r4, r8, r9)
            if (r8 == 0) goto L_0x0017
            r13.p()
        L_0x00b0:
            int r4 = r4 + -1
            goto L_0x000b
        L_0x00b4:
            qn.e r13 = r13.g()
            nn.i r13 = (nn.i) r13
            if (r13 != 0) goto L_0x0008
        L_0x00bc:
            if (r3 == 0) goto L_0x00dd
            boolean r13 = r3 instanceof java.util.ArrayList
            if (r13 != 0) goto L_0x00c8
            ln.g3 r3 = (ln.g3) r3
            r12.E0(r3)
            goto L_0x00dd
        L_0x00c8:
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r13 = r3.size()
            int r13 = r13 - r2
        L_0x00cf:
            if (r5 >= r13) goto L_0x00dd
            java.lang.Object r0 = r3.get(r13)
            ln.g3 r0 = (ln.g3) r0
            r12.E0(r0)
            int r13 = r13 + -1
            goto L_0x00cf
        L_0x00dd:
            if (r1 != 0) goto L_0x00e0
            return
        L_0x00e0:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: nn.b.C0(nn.i):void");
    }

    private final boolean D(long j10) {
        return j10 < Q() || j10 < T() + ((long) this.f44144a);
    }

    private final void D0(g3 g3Var) {
        F0(g3Var, true);
    }

    private final void E0(g3 g3Var) {
        F0(g3Var, false);
    }

    private final void F(i<E> iVar, long j10) {
        Object b10 = qn.n.b((Object) null, 1, (DefaultConstructorMarker) null);
        loop0:
        while (iVar != null) {
            for (int i10 = c.f44169b - 1; -1 < i10; i10--) {
                if ((iVar.f45847c * ((long) c.f44169b)) + ((long) i10) < j10) {
                    break loop0;
                }
                while (true) {
                    Object w10 = iVar.w(i10);
                    if (w10 == null || w10 == c.f44172e) {
                        if (iVar.r(i10, w10, c.z())) {
                            iVar.p();
                            break;
                        }
                    } else if (w10 instanceof v) {
                        if (iVar.r(i10, w10, c.z())) {
                            b10 = qn.n.c(b10, ((v) w10).f44210a);
                            iVar.x(i10, true);
                            break;
                        }
                    } else if (!(w10 instanceof g3)) {
                        break;
                    } else if (iVar.r(i10, w10, c.z())) {
                        b10 = qn.n.c(b10, w10);
                        iVar.x(i10, true);
                        break;
                    }
                }
            }
            iVar = (i) iVar.g();
        }
        if (b10 == null) {
            return;
        }
        if (!(b10 instanceof ArrayList)) {
            D0((g3) b10);
            return;
        }
        ArrayList arrayList = (ArrayList) b10;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            D0((g3) arrayList.get(size));
        }
    }

    private final void F0(g3 g3Var, boolean z10) {
        Throwable th2;
        if (g3Var instanceof C0821b) {
            o<Boolean> a10 = ((C0821b) g3Var).a();
            t.a aVar = t.f39789b;
            a10.resumeWith(t.b(Boolean.FALSE));
        } else if (g3Var instanceof o) {
            kotlin.coroutines.d dVar = (kotlin.coroutines.d) g3Var;
            t.a aVar2 = t.f39789b;
            if (z10) {
                th2 = S();
            } else {
                th2 = U();
            }
            dVar.resumeWith(t.b(u.a(th2)));
        } else if (g3Var instanceof s) {
            p<h<? extends E>> pVar = ((s) g3Var).f44209a;
            t.a aVar3 = t.f39789b;
            pVar.resumeWith(t.b(h.b(h.f44192b.a(R()))));
        } else if (g3Var instanceof a) {
            ((a) g3Var).j();
        } else if (g3Var instanceof j) {
            ((j) g3Var).f(this, c.z());
        } else {
            throw new IllegalStateException(("Unexpected waiter: " + g3Var).toString());
        }
    }

    private final i<E> G() {
        i iVar = f44141j.get(this);
        i iVar2 = (i) f44139h.get(this);
        if (iVar2.f45847c > ((i) iVar).f45847c) {
            iVar = iVar2;
        }
        i iVar3 = (i) f44140i.get(this);
        if (iVar3.f45847c > ((i) iVar).f45847c) {
            iVar = iVar3;
        }
        return (i) qn.d.b((qn.e) iVar);
    }

    static /* synthetic */ <E> Object G0(b<E> bVar, E e10, kotlin.coroutines.d<? super Unit> dVar) {
        i iVar = (i) f44139h.get(bVar);
        while (true) {
            long andIncrement = f44135d.getAndIncrement(bVar);
            long j10 = 1152921504606846975L & andIncrement;
            boolean o10 = bVar.e0(andIncrement);
            int i10 = c.f44169b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (iVar.f45847c != j11) {
                i e11 = bVar.P(j11, iVar);
                if (e11 != null) {
                    iVar = e11;
                } else if (o10) {
                    Object q02 = bVar.q0(e10, dVar);
                    if (q02 == d.f()) {
                        return q02;
                    }
                }
            }
            int C = bVar.P0(iVar, i11, e10, j10, (Object) null, o10);
            if (C == 0) {
                iVar.b();
                break;
            } else if (C == 1) {
                break;
            } else if (C != 2) {
                if (C == 3) {
                    Object H0 = bVar.H0(iVar, i11, e10, j10, dVar);
                    if (H0 == d.f()) {
                        return H0;
                    }
                } else if (C == 4) {
                    if (j10 < bVar.T()) {
                        iVar.b();
                    }
                    Object q03 = bVar.q0(e10, dVar);
                    if (q03 == d.f()) {
                        return q03;
                    }
                } else if (C == 5) {
                    iVar.b();
                }
            } else if (o10) {
                iVar.p();
                Object q04 = bVar.q0(e10, dVar);
                if (q04 == d.f()) {
                    return q04;
                }
            }
        }
        return Unit.f39065a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:59:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0122 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0123  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.Object H0(nn.i<E> r21, int r22, E r23, long r24, kotlin.coroutines.d<? super kotlin.Unit> r26) {
        /*
            r20 = this;
            r9 = r20
            r0 = r23
            kotlin.coroutines.d r1 = vk.c.d(r26)
            ln.p r10 = ln.r.b(r1)
            r8 = 0
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r24
            r7 = r10
            int r1 = r1.P0(r2, r3, r4, r5, r7, r8)     // Catch:{ all -> 0x0126 }
            if (r1 == 0) goto L_0x0101
            r11 = 1
            if (r1 == r11) goto L_0x00f8
            r12 = 2
            if (r1 == r12) goto L_0x00f0
            r13 = 4
            if (r1 == r13) goto L_0x00e3
            java.lang.String r14 = "unexpected"
            r15 = 5
            if (r1 != r15) goto L_0x00d9
            r21.b()     // Catch:{ all -> 0x0126 }
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = f44139h     // Catch:{ all -> 0x0126 }
            java.lang.Object r1 = r1.get(r9)     // Catch:{ all -> 0x0126 }
            nn.i r1 = (nn.i) r1     // Catch:{ all -> 0x0126 }
        L_0x0039:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = f44135d     // Catch:{ all -> 0x0126 }
            long r2 = r2.getAndIncrement(r9)     // Catch:{ all -> 0x0126 }
            r4 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r16 = r2 & r4
            boolean r18 = r9.e0(r2)     // Catch:{ all -> 0x0126 }
            int r2 = nn.c.f44169b     // Catch:{ all -> 0x0126 }
            long r3 = (long) r2     // Catch:{ all -> 0x0126 }
            long r3 = r16 / r3
            long r5 = (long) r2     // Catch:{ all -> 0x0126 }
            long r5 = r16 % r5
            int r8 = (int) r5     // Catch:{ all -> 0x0126 }
            long r5 = r1.f45847c     // Catch:{ all -> 0x0126 }
            int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r2 == 0) goto L_0x006a
            nn.i r2 = r9.P(r3, r1)     // Catch:{ all -> 0x0126 }
            if (r2 != 0) goto L_0x0068
            if (r18 == 0) goto L_0x0039
        L_0x0063:
            r9.r0(r0, r10)     // Catch:{ all -> 0x0126 }
            goto L_0x010f
        L_0x0068:
            r7 = r2
            goto L_0x006b
        L_0x006a:
            r7 = r1
        L_0x006b:
            r1 = r20
            r2 = r7
            r3 = r8
            r4 = r23
            r5 = r16
            r21 = r7
            r7 = r10
            r19 = r8
            r8 = r18
            int r1 = r1.P0(r2, r3, r4, r5, r7, r8)     // Catch:{ all -> 0x0126 }
            if (r1 == 0) goto L_0x00cb
            if (r1 == r11) goto L_0x00bf
            if (r1 == r12) goto L_0x00a8
            r2 = 3
            if (r1 == r2) goto L_0x009e
            if (r1 == r13) goto L_0x0092
            if (r1 == r15) goto L_0x008c
            goto L_0x008f
        L_0x008c:
            r21.b()     // Catch:{ all -> 0x0126 }
        L_0x008f:
            r1 = r21
            goto L_0x0039
        L_0x0092:
            long r1 = r20.T()     // Catch:{ all -> 0x0126 }
            int r3 = (r16 > r1 ? 1 : (r16 == r1 ? 0 : -1))
            if (r3 >= 0) goto L_0x0063
            r21.b()     // Catch:{ all -> 0x0126 }
            goto L_0x0063
        L_0x009e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0126 }
            java.lang.String r1 = r14.toString()     // Catch:{ all -> 0x0126 }
            r0.<init>(r1)     // Catch:{ all -> 0x0126 }
            throw r0     // Catch:{ all -> 0x0126 }
        L_0x00a8:
            if (r18 == 0) goto L_0x00ae
            r21.p()     // Catch:{ all -> 0x0126 }
            goto L_0x0063
        L_0x00ae:
            boolean r0 = r10 instanceof ln.g3     // Catch:{ all -> 0x0126 }
            if (r0 == 0) goto L_0x00b4
            r0 = r10
            goto L_0x00b5
        L_0x00b4:
            r0 = 0
        L_0x00b5:
            if (r0 == 0) goto L_0x010f
            r2 = r21
            r1 = r19
            r9.v0(r0, r2, r1)     // Catch:{ all -> 0x0126 }
            goto L_0x010f
        L_0x00bf:
            sk.t$a r0 = sk.t.f39789b     // Catch:{ all -> 0x0126 }
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0126 }
            java.lang.Object r0 = sk.t.b(r0)     // Catch:{ all -> 0x0126 }
        L_0x00c7:
            r10.resumeWith(r0)     // Catch:{ all -> 0x0126 }
            goto L_0x010f
        L_0x00cb:
            r2 = r21
            r2.b()     // Catch:{ all -> 0x0126 }
            sk.t$a r0 = sk.t.f39789b     // Catch:{ all -> 0x0126 }
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0126 }
            java.lang.Object r0 = sk.t.b(r0)     // Catch:{ all -> 0x0126 }
            goto L_0x00c7
        L_0x00d9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0126 }
            java.lang.String r1 = r14.toString()     // Catch:{ all -> 0x0126 }
            r0.<init>(r1)     // Catch:{ all -> 0x0126 }
            throw r0     // Catch:{ all -> 0x0126 }
        L_0x00e3:
            long r1 = r20.T()     // Catch:{ all -> 0x0126 }
            int r3 = (r24 > r1 ? 1 : (r24 == r1 ? 0 : -1))
            if (r3 >= 0) goto L_0x0063
            r21.b()     // Catch:{ all -> 0x0126 }
            goto L_0x0063
        L_0x00f0:
            r0 = r21
            r1 = r22
            r9.v0(r10, r0, r1)     // Catch:{ all -> 0x0126 }
            goto L_0x010f
        L_0x00f8:
            sk.t$a r0 = sk.t.f39789b     // Catch:{ all -> 0x0126 }
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0126 }
            java.lang.Object r0 = sk.t.b(r0)     // Catch:{ all -> 0x0126 }
            goto L_0x00c7
        L_0x0101:
            r0 = r21
            r21.b()     // Catch:{ all -> 0x0126 }
            sk.t$a r0 = sk.t.f39789b     // Catch:{ all -> 0x0126 }
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0126 }
            java.lang.Object r0 = sk.t.b(r0)     // Catch:{ all -> 0x0126 }
            goto L_0x00c7
        L_0x010f:
            java.lang.Object r0 = r10.z()
            java.lang.Object r1 = vk.d.f()
            if (r0 != r1) goto L_0x011c
            kotlin.coroutines.jvm.internal.h.c(r26)
        L_0x011c:
            java.lang.Object r1 = vk.d.f()
            if (r0 != r1) goto L_0x0123
            return r0
        L_0x0123:
            kotlin.Unit r0 = kotlin.Unit.f39065a
            return r0
        L_0x0126:
            r0 = move-exception
            r10.K()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: nn.b.H0(nn.i, int, java.lang.Object, long, kotlin.coroutines.d):java.lang.Object");
    }

    private final void I(long j10) {
        C0(J(j10));
    }

    private final boolean I0(long j10) {
        if (e0(j10)) {
            return false;
        }
        return !D(j10 & 1152921504606846975L);
    }

    private final i<E> J(long j10) {
        i<E> G = G();
        if (f0()) {
            long h02 = h0(G);
            if (h02 != -1) {
                L(h02);
            }
        }
        F(G, j10);
        return G;
    }

    private final boolean J0(Object obj, E e10) {
        if (obj instanceof j) {
            return ((j) obj).f(this, e10);
        }
        Function1<Throwable, Unit> function1 = null;
        if (obj instanceof s) {
            s sVar = (s) obj;
            p<h<? extends E>> pVar = sVar.f44209a;
            h b10 = h.b(h.f44192b.c(e10));
            Function1<E, Unit> function12 = this.f44145b;
            if (function12 != null) {
                function1 = z.a(function12, e10, sVar.f44209a.getContext());
            }
            return c.B(pVar, b10, function1);
        } else if (obj instanceof a) {
            return ((a) obj).i(e10);
        } else {
            if (obj instanceof o) {
                o oVar = (o) obj;
                Function1<E, Unit> function13 = this.f44145b;
                if (function13 != null) {
                    function1 = z.a(function13, e10, oVar.getContext());
                }
                return c.B(oVar, e10, function1);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
    }

    private final void K() {
        v();
    }

    private final boolean K0(Object obj, i<E> iVar, int i10) {
        if (obj instanceof o) {
            return c.C((o) obj, Unit.f39065a, (Function1) null, 2, (Object) null);
        }
        if (obj instanceof j) {
            l B = ((i) obj).B(this, Unit.f39065a);
            if (B == l.REREGISTER) {
                iVar.s(i10);
            }
            if (B == l.SUCCESSFUL) {
                return true;
            }
            return false;
        } else if (obj instanceof C0821b) {
            return c.C(((C0821b) obj).a(), Boolean.TRUE, (Function1) null, 2, (Object) null);
        } else {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
    }

    private final boolean L0(i<E> iVar, int i10, long j10) {
        Object w10 = iVar.w(i10);
        if (!(w10 instanceof g3) || j10 < f44136e.get(this) || !iVar.r(i10, w10, c.f44174g)) {
            return M0(iVar, i10, j10);
        }
        if (K0(w10, iVar, i10)) {
            iVar.A(i10, c.f44171d);
            return true;
        }
        iVar.A(i10, c.f44177j);
        iVar.x(i10, false);
        return false;
    }

    private final void M() {
        if (!g0()) {
            i iVar = (i) f44141j.get(this);
            while (true) {
                long andIncrement = f44137f.getAndIncrement(this);
                int i10 = c.f44169b;
                long j10 = andIncrement / ((long) i10);
                if (V() <= andIncrement) {
                    if (iVar.f45847c < j10 && iVar.e() != null) {
                        l0(j10, iVar);
                    }
                    Y(this, 0, 1, (Object) null);
                    return;
                }
                if (iVar.f45847c != j10) {
                    i N = N(j10, iVar, andIncrement);
                    if (N == null) {
                        continue;
                    } else {
                        iVar = N;
                    }
                }
                if (L0(iVar, (int) (andIncrement % ((long) i10)), andIncrement)) {
                    Y(this, 0, 1, (Object) null);
                    return;
                }
                Y(this, 0, 1, (Object) null);
            }
        }
    }

    private final boolean M0(i<E> iVar, int i10, long j10) {
        while (true) {
            Object w10 = iVar.w(i10);
            if (w10 instanceof g3) {
                if (j10 < f44136e.get(this)) {
                    if (iVar.r(i10, w10, new v((g3) w10))) {
                        return true;
                    }
                } else if (iVar.r(i10, w10, c.f44174g)) {
                    if (K0(w10, iVar, i10)) {
                        iVar.A(i10, c.f44171d);
                        return true;
                    }
                    iVar.A(i10, c.f44177j);
                    iVar.x(i10, false);
                    return false;
                }
            } else if (w10 == c.f44177j) {
                return false;
            } else {
                if (w10 == null) {
                    if (iVar.r(i10, w10, c.f44172e)) {
                        return true;
                    }
                } else if (w10 == c.f44171d || w10 == c.f44175h || w10 == c.f44176i || w10 == c.f44178k || w10 == c.z()) {
                    return true;
                } else {
                    if (w10 != c.f44173f) {
                        throw new IllegalStateException(("Unexpected cell state: " + w10).toString());
                    }
                }
            }
        }
        return true;
    }

    private final i<E> N(long j10, i<E> iVar, long j11) {
        Object c10;
        boolean z10;
        long j12 = j10;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f44141j;
        Function2 function2 = (Function2) c.y();
        i<E> iVar2 = iVar;
        do {
            c10 = qn.d.c(iVar2, j12, function2);
            if (f0.c(c10)) {
                break;
            }
            e0 b10 = f0.b(c10);
            while (true) {
                e0 e0Var = (e0) atomicReferenceFieldUpdater.get(this);
                if (e0Var.f45847c >= b10.f45847c) {
                    break;
                } else if (!b10.q()) {
                    z10 = false;
                    continue;
                    break;
                } else if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, e0Var, b10)) {
                    if (e0Var.m()) {
                        e0Var.k();
                    }
                } else if (b10.m()) {
                    b10.k();
                }
            }
            z10 = true;
            continue;
        } while (!z10);
        if (f0.c(c10)) {
            K();
            l0(j10, iVar);
            Y(this, 0, 1, (Object) null);
            return null;
        }
        i<E> iVar3 = (i) f0.b(c10);
        long j13 = iVar3.f45847c;
        if (j13 <= j12) {
            return iVar3;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f44137f;
        int i10 = c.f44169b;
        if (atomicLongFieldUpdater.compareAndSet(this, j11 + 1, ((long) i10) * j13)) {
            X((iVar3.f45847c * ((long) i10)) - j11);
            return null;
        }
        Y(this, 0, 1, (Object) null);
        return null;
    }

    /* access modifiers changed from: private */
    public final Object N0(i<E> iVar, int i10, long j10, Object obj) {
        Object w10 = iVar.w(i10);
        if (w10 == null) {
            if (j10 >= (f44135d.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return c.f44181n;
                }
                if (iVar.r(i10, w10, obj)) {
                    M();
                    return c.f44180m;
                }
            }
        } else if (w10 == c.f44171d && iVar.r(i10, w10, c.f44176i)) {
            M();
            return iVar.y(i10);
        }
        return O0(iVar, i10, j10, obj);
    }

    /* access modifiers changed from: private */
    public final i<E> O(long j10, i<E> iVar) {
        Object c10;
        boolean z10;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f44140i;
        Function2 function2 = (Function2) c.y();
        do {
            c10 = qn.d.c(iVar, j10, function2);
            if (f0.c(c10)) {
                break;
            }
            e0 b10 = f0.b(c10);
            while (true) {
                e0 e0Var = (e0) atomicReferenceFieldUpdater.get(this);
                z10 = true;
                if (e0Var.f45847c >= b10.f45847c) {
                    break;
                } else if (!b10.q()) {
                    z10 = false;
                    continue;
                    break;
                } else if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, e0Var, b10)) {
                    if (e0Var.m()) {
                        e0Var.k();
                        continue;
                    } else {
                        continue;
                    }
                } else if (b10.m()) {
                    b10.k();
                }
            }
        } while (!z10);
        if (f0.c(c10)) {
            K();
            if (iVar.f45847c * ((long) c.f44169b) >= V()) {
                return null;
            }
            iVar.b();
            return null;
        }
        i<E> iVar2 = (i) f0.b(c10);
        if (!g0() && j10 <= Q() / ((long) c.f44169b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f44141j;
            while (true) {
                e0 e0Var2 = (e0) atomicReferenceFieldUpdater2.get(this);
                if (e0Var2.f45847c >= iVar2.f45847c || !iVar2.q()) {
                    break;
                } else if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater2, this, e0Var2, iVar2)) {
                    if (e0Var2.m()) {
                        e0Var2.k();
                    }
                } else if (iVar2.m()) {
                    iVar2.k();
                }
            }
        }
        long j11 = iVar2.f45847c;
        if (j11 <= j10) {
            return iVar2;
        }
        int i10 = c.f44169b;
        R0(j11 * ((long) i10));
        if (iVar2.f45847c * ((long) i10) >= V()) {
            return null;
        }
        iVar2.b();
        return null;
    }

    private final Object O0(i<E> iVar, int i10, long j10, Object obj) {
        while (true) {
            Object w10 = iVar.w(i10);
            if (w10 == null || w10 == c.f44172e) {
                if (j10 < (f44135d.get(this) & 1152921504606846975L)) {
                    if (iVar.r(i10, w10, c.f44175h)) {
                        M();
                        return c.f44182o;
                    }
                } else if (obj == null) {
                    return c.f44181n;
                } else {
                    if (iVar.r(i10, w10, obj)) {
                        M();
                        return c.f44180m;
                    }
                }
            } else if (w10 == c.f44171d) {
                if (iVar.r(i10, w10, c.f44176i)) {
                    M();
                    return iVar.y(i10);
                }
            } else if (w10 == c.f44177j) {
                return c.f44182o;
            } else {
                if (w10 == c.f44175h) {
                    return c.f44182o;
                }
                if (w10 == c.z()) {
                    M();
                    return c.f44182o;
                } else if (w10 != c.f44174g && iVar.r(i10, w10, c.f44173f)) {
                    boolean z10 = w10 instanceof v;
                    if (z10) {
                        w10 = ((v) w10).f44210a;
                    }
                    if (K0(w10, iVar, i10)) {
                        iVar.A(i10, c.f44176i);
                        M();
                        return iVar.y(i10);
                    }
                    iVar.A(i10, c.f44177j);
                    iVar.x(i10, false);
                    if (z10) {
                        M();
                    }
                    return c.f44182o;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final i<E> P(long j10, i<E> iVar) {
        Object c10;
        boolean z10;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f44139h;
        Function2 function2 = (Function2) c.y();
        do {
            c10 = qn.d.c(iVar, j10, function2);
            if (f0.c(c10)) {
                break;
            }
            e0 b10 = f0.b(c10);
            while (true) {
                e0 e0Var = (e0) atomicReferenceFieldUpdater.get(this);
                z10 = true;
                if (e0Var.f45847c >= b10.f45847c) {
                    break;
                } else if (!b10.q()) {
                    z10 = false;
                    continue;
                    break;
                } else if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, e0Var, b10)) {
                    if (e0Var.m()) {
                        e0Var.k();
                        continue;
                    } else {
                        continue;
                    }
                } else if (b10.m()) {
                    b10.k();
                }
            }
        } while (!z10);
        if (f0.c(c10)) {
            K();
            if (iVar.f45847c * ((long) c.f44169b) >= T()) {
                return null;
            }
            iVar.b();
            return null;
        }
        i<E> iVar2 = (i) f0.b(c10);
        long j11 = iVar2.f45847c;
        if (j11 <= j10) {
            return iVar2;
        }
        int i10 = c.f44169b;
        S0(j11 * ((long) i10));
        if (iVar2.f45847c * ((long) i10) >= T()) {
            return null;
        }
        iVar2.b();
        return null;
    }

    /* access modifiers changed from: private */
    public final int P0(i<E> iVar, int i10, E e10, long j10, Object obj, boolean z10) {
        iVar.B(i10, e10);
        if (z10) {
            return Q0(iVar, i10, e10, j10, obj, z10);
        }
        Object w10 = iVar.w(i10);
        if (w10 == null) {
            if (D(j10)) {
                if (iVar.r(i10, (Object) null, c.f44171d)) {
                    return 1;
                }
            } else if (obj == null) {
                return 3;
            } else {
                if (iVar.r(i10, (Object) null, obj)) {
                    return 2;
                }
            }
        } else if (w10 instanceof g3) {
            iVar.s(i10);
            if (J0(w10, e10)) {
                iVar.A(i10, c.f44176i);
                s0();
                return 0;
            }
            if (iVar.t(i10, c.f44178k) != c.f44178k) {
                iVar.x(i10, true);
            }
            return 5;
        }
        return Q0(iVar, i10, e10, j10, obj, z10);
    }

    private final long Q() {
        return f44137f.get(this);
    }

    private final int Q0(i<E> iVar, int i10, E e10, long j10, Object obj, boolean z10) {
        while (true) {
            Object w10 = iVar.w(i10);
            if (w10 == null) {
                if (!D(j10) || z10) {
                    if (z10) {
                        if (iVar.r(i10, (Object) null, c.f44177j)) {
                            iVar.x(i10, false);
                            return 4;
                        }
                    } else if (obj == null) {
                        return 3;
                    } else {
                        if (iVar.r(i10, (Object) null, obj)) {
                            return 2;
                        }
                    }
                } else if (iVar.r(i10, (Object) null, c.f44171d)) {
                    return 1;
                }
            } else if (w10 == c.f44172e) {
                if (iVar.r(i10, w10, c.f44171d)) {
                    return 1;
                }
            } else if (w10 == c.f44178k) {
                iVar.s(i10);
                return 5;
            } else if (w10 == c.f44175h) {
                iVar.s(i10);
                return 5;
            } else if (w10 == c.z()) {
                iVar.s(i10);
                K();
                return 4;
            } else {
                iVar.s(i10);
                if (w10 instanceof v) {
                    w10 = ((v) w10).f44210a;
                }
                if (J0(w10, e10)) {
                    iVar.A(i10, c.f44176i);
                    s0();
                    return 0;
                }
                if (iVar.t(i10, c.f44178k) != c.f44178k) {
                    iVar.x(i10, true);
                }
                return 5;
            }
        }
    }

    private final void R0(long j10) {
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f44136e;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            if (j11 >= j10 || f44136e.compareAndSet(this, j11, j10)) {
            }
            j11 = atomicLongFieldUpdater.get(this);
            return;
        } while (f44136e.compareAndSet(this, j11, j10));
    }

    /* access modifiers changed from: private */
    public final Throwable S() {
        Throwable R = R();
        return R == null ? new m("Channel was closed") : R;
    }

    private final void S0(long j10) {
        long j11;
        long j12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f44135d;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            j12 = 1152921504606846975L & j11;
            if (j12 < j10) {
            } else {
                return;
            }
        } while (!f44135d.compareAndSet(this, j11, c.w(j12, (int) (j11 >> 60))));
    }

    private final void X(long j10) {
        boolean z10;
        boolean z11;
        if ((f44138g.addAndGet(this, j10) & Longs.MAX_POWER_OF_TWO) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            do {
                if ((f44138g.get(this) & Longs.MAX_POWER_OF_TWO) != 0) {
                    z11 = true;
                    continue;
                } else {
                    z11 = false;
                    continue;
                }
            } while (z11);
        }
    }

    static /* synthetic */ void Y(b bVar, long j10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                j10 = 1;
            }
            bVar.X(j10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
    }

    private final void Z() {
        Object obj;
        h0 h0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f44143l;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                h0Var = c.f44184q;
            } else {
                h0Var = c.f44185r;
            }
        } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj, h0Var));
        if (obj != null) {
            Function1 function1 = (Function1) t0.f(obj, 1);
            ((Function1) obj).invoke(R());
        }
    }

    private final boolean a0(i<E> iVar, int i10, long j10) {
        Object w10;
        do {
            w10 = iVar.w(i10);
            if (w10 != null && w10 != c.f44172e) {
                if (w10 == c.f44171d) {
                    return true;
                }
                if (w10 == c.f44177j || w10 == c.z() || w10 == c.f44176i || w10 == c.f44175h) {
                    return false;
                }
                if (w10 == c.f44174g) {
                    return true;
                }
                if (w10 != c.f44173f && j10 == T()) {
                    return true;
                }
                return false;
            }
        } while (!iVar.r(i10, w10, c.f44175h));
        M();
        return false;
    }

    private final boolean b0(long j10, boolean z10) {
        int i10 = (int) (j10 >> 60);
        if (i10 == 0 || i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            J(j10 & 1152921504606846975L);
            if (!z10 || !W()) {
                return true;
            }
            return false;
        } else if (i10 == 3) {
            I(j10 & 1152921504606846975L);
        } else {
            throw new IllegalStateException(("unexpected close status: " + i10).toString());
        }
        return true;
    }

    private final boolean d0(long j10) {
        return b0(j10, true);
    }

    /* access modifiers changed from: private */
    public final boolean e0(long j10) {
        return b0(j10, false);
    }

    private final boolean g0() {
        long Q = Q();
        return Q == 0 || Q == Long.MAX_VALUE;
    }

    private final long h0(i<E> iVar) {
        do {
            int i10 = c.f44169b;
            while (true) {
                i10--;
                if (-1 < i10) {
                    long j10 = (iVar.f45847c * ((long) c.f44169b)) + ((long) i10);
                    if (j10 < T()) {
                        return -1;
                    }
                    while (true) {
                        Object w10 = iVar.w(i10);
                        if (w10 == null || w10 == c.f44172e) {
                            if (iVar.r(i10, w10, c.z())) {
                                iVar.p();
                                break;
                            }
                        } else if (w10 == c.f44171d) {
                            return j10;
                        }
                    }
                } else {
                    iVar = (i) iVar.g();
                }
            }
        } while (iVar != null);
        return -1;
    }

    private final void i0() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f44135d;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if (((int) (j10 >> 60)) == 0) {
            } else {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, c.w(1152921504606846975L & j10, 1)));
    }

    private final void j0() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f44135d;
        do {
            j10 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, c.w(1152921504606846975L & j10, 3)));
    }

    private final void k0() {
        long j10;
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f44135d;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            int i10 = (int) (j10 >> 60);
            if (i10 == 0) {
                j11 = c.w(j10 & 1152921504606846975L, 2);
            } else if (i10 == 1) {
                j11 = c.w(j10 & 1152921504606846975L, 3);
            } else {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, j11));
    }

    private final void l0(long j10, i<E> iVar) {
        boolean z10;
        i<E> iVar2;
        i<E> iVar3;
        while (iVar.f45847c < j10 && (iVar3 = (i) iVar.e()) != null) {
            iVar = iVar3;
        }
        while (true) {
            if (!iVar.h() || (iVar2 = (i) iVar.e()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f44141j;
                while (true) {
                    e0 e0Var = (e0) atomicReferenceFieldUpdater.get(this);
                    z10 = true;
                    if (e0Var.f45847c >= iVar.f45847c) {
                        break;
                    } else if (!iVar.q()) {
                        z10 = false;
                        break;
                    } else if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, e0Var, iVar)) {
                        if (e0Var.m()) {
                            e0Var.k();
                        }
                    } else if (iVar.m()) {
                        iVar.k();
                    }
                }
                if (z10) {
                    return;
                }
            } else {
                iVar = iVar2;
            }
        }
    }

    /* access modifiers changed from: private */
    public final void n0(o<? super h<? extends E>> oVar) {
        t.a aVar = t.f39789b;
        oVar.resumeWith(t.b(h.b(h.f44192b.a(R()))));
    }

    /* access modifiers changed from: private */
    public final void o0(o<? super E> oVar) {
        t.a aVar = t.f39789b;
        oVar.resumeWith(t.b(u.a(S())));
    }

    private final void p0(j<?> jVar) {
        jVar.b(c.z());
    }

    private final Object q0(E e10, kotlin.coroutines.d<? super Unit> dVar) {
        q0 d10;
        p pVar = new p(c.d(dVar), 1);
        pVar.C();
        Function1<E, Unit> function1 = this.f44145b;
        if (function1 == null || (d10 = z.d(function1, e10, (q0) null, 2, (Object) null)) == null) {
            Throwable U = U();
            t.a aVar = t.f39789b;
            pVar.resumeWith(t.b(u.a(U)));
        } else {
            f.a(d10, U());
            t.a aVar2 = t.f39789b;
            pVar.resumeWith(t.b(u.a(d10)));
        }
        Object z10 = pVar.z();
        if (z10 == d.f()) {
            h.c(dVar);
        }
        if (z10 == d.f()) {
            return z10;
        }
        return Unit.f39065a;
    }

    /* access modifiers changed from: private */
    public final void r0(E e10, o<? super Unit> oVar) {
        Function1<E, Unit> function1 = this.f44145b;
        if (function1 != null) {
            z.b(function1, e10, oVar.getContext());
        }
        Throwable U = U();
        t.a aVar = t.f39789b;
        oVar.resumeWith(t.b(u.a(U)));
    }

    /* access modifiers changed from: private */
    public final void u0(g3 g3Var, i<E> iVar, int i10) {
        t0();
        g3Var.c(iVar, i10);
    }

    /* access modifiers changed from: private */
    public final void v0(g3 g3Var, i<E> iVar, int i10) {
        g3Var.c(iVar, i10 + c.f44169b);
    }

    /* access modifiers changed from: private */
    public final Object w0(Object obj, Object obj2) {
        Object obj3;
        if (obj2 == c.z()) {
            obj3 = h.f44192b.a(R());
        } else {
            obj3 = h.f44192b.c(obj2);
        }
        return h.b(obj3);
    }

    static /* synthetic */ <E> Object x0(b<E> bVar, kotlin.coroutines.d<? super E> dVar) {
        i iVar = (i) f44140i.get(bVar);
        while (!bVar.c0()) {
            long andIncrement = f44136e.getAndIncrement(bVar);
            int i10 = c.f44169b;
            long j10 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (iVar.f45847c != j10) {
                i b10 = bVar.O(j10, iVar);
                if (b10 == null) {
                    continue;
                } else {
                    iVar = b10;
                }
            }
            Object B = bVar.N0(iVar, i11, andIncrement, (Object) null);
            if (B == c.f44180m) {
                throw new IllegalStateException("unexpected".toString());
            } else if (B == c.f44182o) {
                if (andIncrement < bVar.V()) {
                    iVar.b();
                }
            } else if (B == c.f44181n) {
                return bVar.A0(iVar, i11, andIncrement, dVar);
            } else {
                iVar.b();
                return B;
            }
        }
        throw g0.a(bVar.S());
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ <E> java.lang.Object y0(nn.b<E> r14, kotlin.coroutines.d<? super nn.h<? extends E>> r15) {
        /*
            boolean r0 = r15 instanceof nn.b.f
            if (r0 == 0) goto L_0x0013
            r0 = r15
            nn.b$f r0 = (nn.b.f) r0
            int r1 = r0.f44160s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f44160s = r1
            goto L_0x0018
        L_0x0013:
            nn.b$f r0 = new nn.b$f
            r0.<init>(r14, r15)
        L_0x0018:
            r6 = r0
            java.lang.Object r15 = r6.f44158q
            java.lang.Object r0 = vk.d.f()
            int r1 = r6.f44160s
            r2 = 1
            if (r1 == 0) goto L_0x0039
            if (r1 != r2) goto L_0x0031
            sk.u.b(r15)
            nn.h r15 = (nn.h) r15
            java.lang.Object r14 = r15.k()
            goto L_0x00b6
        L_0x0031:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L_0x0039:
            sk.u.b(r15)
            r15 = 0
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = f44140i
            java.lang.Object r1 = r1.get(r14)
            nn.i r1 = (nn.i) r1
        L_0x0047:
            boolean r3 = r14.c0()
            if (r3 == 0) goto L_0x0059
            nn.h$b r15 = nn.h.f44192b
            java.lang.Throwable r14 = r14.R()
            java.lang.Object r14 = r15.a(r14)
            goto L_0x00b6
        L_0x0059:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = f44136e
            long r4 = r3.getAndIncrement(r14)
            int r3 = nn.c.f44169b
            long r7 = (long) r3
            long r7 = r4 / r7
            long r9 = (long) r3
            long r9 = r4 % r9
            int r3 = (int) r9
            long r9 = r1.f45847c
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 == 0) goto L_0x0079
            nn.i r7 = r14.O(r7, r1)
            if (r7 != 0) goto L_0x0077
            goto L_0x0047
        L_0x0077:
            r13 = r7
            goto L_0x007a
        L_0x0079:
            r13 = r1
        L_0x007a:
            r7 = r14
            r8 = r13
            r9 = r3
            r10 = r4
            r12 = r15
            java.lang.Object r1 = r7.N0(r8, r9, r10, r12)
            qn.h0 r7 = nn.c.f44180m
            if (r1 == r7) goto L_0x00b7
            qn.h0 r7 = nn.c.f44182o
            if (r1 != r7) goto L_0x009c
            long r7 = r14.V()
            int r1 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r1 >= 0) goto L_0x009a
            r13.b()
        L_0x009a:
            r1 = r13
            goto L_0x0047
        L_0x009c:
            qn.h0 r15 = nn.c.f44181n
            if (r1 != r15) goto L_0x00ad
            r6.f44160s = r2
            r1 = r14
            r2 = r13
            java.lang.Object r14 = r1.z0(r2, r3, r4, r6)
            if (r14 != r0) goto L_0x00b6
            return r0
        L_0x00ad:
            r13.b()
            nn.h$b r14 = nn.h.f44192b
            java.lang.Object r14 = r14.c(r1)
        L_0x00b6:
            return r14
        L_0x00b7:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "unexpected"
            java.lang.String r15 = r15.toString()
            r14.<init>(r15)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: nn.b.y0(nn.b, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object z0(nn.i<E> r11, int r12, long r13, kotlin.coroutines.d<? super nn.h<? extends E>> r15) {
        /*
            r10 = this;
            boolean r0 = r15 instanceof nn.b.g
            if (r0 == 0) goto L_0x0013
            r0 = r15
            nn.b$g r0 = (nn.b.g) r0
            int r1 = r0.f44167w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f44167w = r1
            goto L_0x0018
        L_0x0013:
            nn.b$g r0 = new nn.b$g
            r0.<init>(r10, r15)
        L_0x0018:
            java.lang.Object r15 = r0.f44165u
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f44167w
            r3 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 != r3) goto L_0x0032
            java.lang.Object r11 = r0.f44162r
            nn.i r11 = (nn.i) r11
            java.lang.Object r11 = r0.f44161q
            nn.b r11 = (nn.b) r11
            sk.u.b(r15)
            goto L_0x012c
        L_0x0032:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x003a:
            sk.u.b(r15)
            r0.f44161q = r10
            r0.f44162r = r11
            r0.f44163s = r12
            r0.f44164t = r13
            r0.f44167w = r3
            kotlin.coroutines.d r15 = vk.c.d(r0)
            ln.p r15 = ln.r.b(r15)
            nn.s r8 = new nn.s     // Catch:{ all -> 0x0133 }
            r8.<init>(r15)     // Catch:{ all -> 0x0133 }
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r7 = r8
            java.lang.Object r2 = r2.N0(r3, r4, r5, r7)     // Catch:{ all -> 0x0133 }
            qn.h0 r3 = nn.c.f44180m     // Catch:{ all -> 0x0133 }
            if (r2 != r3) goto L_0x0068
            r10.u0(r8, r11, r12)     // Catch:{ all -> 0x0133 }
            goto L_0x011c
        L_0x0068:
            qn.h0 r12 = nn.c.f44182o     // Catch:{ all -> 0x0133 }
            r9 = 0
            if (r2 != r12) goto L_0x0102
            long r2 = r10.V()     // Catch:{ all -> 0x0133 }
            int r12 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r12 >= 0) goto L_0x007a
            r11.b()     // Catch:{ all -> 0x0133 }
        L_0x007a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r11 = f44140i     // Catch:{ all -> 0x0133 }
            java.lang.Object r11 = r11.get(r10)     // Catch:{ all -> 0x0133 }
            nn.i r11 = (nn.i) r11     // Catch:{ all -> 0x0133 }
        L_0x0084:
            boolean r12 = r10.c0()     // Catch:{ all -> 0x0133 }
            if (r12 == 0) goto L_0x008f
            r10.n0(r15)     // Catch:{ all -> 0x0133 }
            goto L_0x011c
        L_0x008f:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r12 = f44136e     // Catch:{ all -> 0x0133 }
            long r12 = r12.getAndIncrement(r10)     // Catch:{ all -> 0x0133 }
            int r14 = nn.c.f44169b     // Catch:{ all -> 0x0133 }
            long r2 = (long) r14     // Catch:{ all -> 0x0133 }
            long r2 = r12 / r2
            long r4 = (long) r14     // Catch:{ all -> 0x0133 }
            long r4 = r12 % r4
            int r14 = (int) r4     // Catch:{ all -> 0x0133 }
            long r4 = r11.f45847c     // Catch:{ all -> 0x0133 }
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L_0x00ae
            nn.i r2 = r10.O(r2, r11)     // Catch:{ all -> 0x0133 }
            if (r2 != 0) goto L_0x00ad
            goto L_0x0084
        L_0x00ad:
            r11 = r2
        L_0x00ae:
            r2 = r10
            r3 = r11
            r4 = r14
            r5 = r12
            r7 = r8
            java.lang.Object r2 = r2.N0(r3, r4, r5, r7)     // Catch:{ all -> 0x0133 }
            qn.h0 r3 = nn.c.f44180m     // Catch:{ all -> 0x0133 }
            if (r2 != r3) goto L_0x00c1
            r10.u0(r8, r11, r14)     // Catch:{ all -> 0x0133 }
            goto L_0x011c
        L_0x00c1:
            qn.h0 r14 = nn.c.f44182o     // Catch:{ all -> 0x0133 }
            if (r2 != r14) goto L_0x00d3
            long r2 = r10.V()     // Catch:{ all -> 0x0133 }
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 >= 0) goto L_0x0084
            r11.b()     // Catch:{ all -> 0x0133 }
            goto L_0x0084
        L_0x00d3:
            qn.h0 r12 = nn.c.f44181n     // Catch:{ all -> 0x0133 }
            if (r2 == r12) goto L_0x00f6
            r11.b()     // Catch:{ all -> 0x0133 }
            nn.h$b r11 = nn.h.f44192b     // Catch:{ all -> 0x0133 }
            java.lang.Object r11 = r11.c(r2)     // Catch:{ all -> 0x0133 }
            nn.h r11 = nn.h.b(r11)     // Catch:{ all -> 0x0133 }
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r12 = r10.f44145b     // Catch:{ all -> 0x0133 }
            if (r12 == 0) goto L_0x00f2
            kotlin.coroutines.CoroutineContext r13 = r15.getContext()     // Catch:{ all -> 0x0133 }
            kotlin.jvm.functions.Function1 r9 = qn.z.a(r12, r2, r13)     // Catch:{ all -> 0x0133 }
        L_0x00f2:
            r15.h(r11, r9)     // Catch:{ all -> 0x0133 }
            goto L_0x011c
        L_0x00f6:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0133 }
            java.lang.String r12 = "unexpected"
            java.lang.String r12 = r12.toString()     // Catch:{ all -> 0x0133 }
            r11.<init>(r12)     // Catch:{ all -> 0x0133 }
            throw r11     // Catch:{ all -> 0x0133 }
        L_0x0102:
            r11.b()     // Catch:{ all -> 0x0133 }
            nn.h$b r11 = nn.h.f44192b     // Catch:{ all -> 0x0133 }
            java.lang.Object r11 = r11.c(r2)     // Catch:{ all -> 0x0133 }
            nn.h r11 = nn.h.b(r11)     // Catch:{ all -> 0x0133 }
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r12 = r10.f44145b     // Catch:{ all -> 0x0133 }
            if (r12 == 0) goto L_0x00f2
            kotlin.coroutines.CoroutineContext r13 = r15.getContext()     // Catch:{ all -> 0x0133 }
            kotlin.jvm.functions.Function1 r9 = qn.z.a(r12, r2, r13)     // Catch:{ all -> 0x0133 }
            goto L_0x00f2
        L_0x011c:
            java.lang.Object r15 = r15.z()
            java.lang.Object r11 = vk.d.f()
            if (r15 != r11) goto L_0x0129
            kotlin.coroutines.jvm.internal.h.c(r0)
        L_0x0129:
            if (r15 != r1) goto L_0x012c
            return r1
        L_0x012c:
            nn.h r15 = (nn.h) r15
            java.lang.Object r11 = r15.k()
            return r11
        L_0x0133:
            r11 = move-exception
            r15.K()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: nn.b.z0(nn.i, int, long, kotlin.coroutines.d):java.lang.Object");
    }

    public boolean E(Throwable th2) {
        if (th2 == null) {
            th2 = new CancellationException("Channel was cancelled");
        }
        return H(th2, true);
    }

    /* access modifiers changed from: protected */
    public boolean H(Throwable th2, boolean z10) {
        if (z10) {
            i0();
        }
        boolean a10 = androidx.concurrent.futures.b.a(f44142k, this, c.f44186s, th2);
        if (z10) {
            j0();
        } else {
            k0();
        }
        K();
        m0();
        if (a10) {
            Z();
        }
        return a10;
    }

    /* access modifiers changed from: protected */
    public final void L(long j10) {
        q0 d10;
        i iVar = (i) f44140i.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f44136e;
            long j11 = atomicLongFieldUpdater.get(this);
            if (j10 >= Math.max(((long) this.f44144a) + j11, Q())) {
                if (atomicLongFieldUpdater.compareAndSet(this, j11, j11 + 1)) {
                    int i10 = c.f44169b;
                    long j12 = j11 / ((long) i10);
                    int i11 = (int) (j11 % ((long) i10));
                    if (iVar.f45847c != j12) {
                        i O = O(j12, iVar);
                        if (O == null) {
                            continue;
                        } else {
                            iVar = O;
                        }
                    }
                    Object N0 = N0(iVar, i11, j11, (Object) null);
                    if (N0 != c.f44182o) {
                        iVar.b();
                        Function1<E, Unit> function1 = this.f44145b;
                        if (!(function1 == null || (d10 = z.d(function1, N0, (q0) null, 2, (Object) null)) == null)) {
                            throw d10;
                        }
                    } else if (j11 < V()) {
                        iVar.b();
                    }
                }
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public final Throwable R() {
        return (Throwable) f44142k.get(this);
    }

    public final long T() {
        return f44136e.get(this);
    }

    public final void T0(long j10) {
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        boolean z10;
        long j12;
        if (!g0()) {
            do {
            } while (Q() <= j10);
            int g10 = c.f44170c;
            int i10 = 0;
            while (i10 < g10) {
                long Q = Q();
                if (Q != (f44138g.get(this) & 4611686018427387903L) || Q != Q()) {
                    i10++;
                } else {
                    return;
                }
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f44138g;
            do {
                j11 = atomicLongFieldUpdater2.get(this);
            } while (!atomicLongFieldUpdater2.compareAndSet(this, j11, c.v(j11 & 4611686018427387903L, true)));
            while (true) {
                long Q2 = Q();
                atomicLongFieldUpdater = f44138g;
                long j13 = atomicLongFieldUpdater.get(this);
                long j14 = j13 & 4611686018427387903L;
                if ((Longs.MAX_POWER_OF_TWO & j13) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (Q2 == j14 && Q2 == Q()) {
                    break;
                } else if (!z10) {
                    atomicLongFieldUpdater.compareAndSet(this, j13, c.v(j14, true));
                }
            }
            do {
                j12 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j12, c.v(j12 & 4611686018427387903L, false)));
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final Throwable U() {
        Throwable R = R();
        return R == null ? new n("Channel was closed") : R;
    }

    public final long V() {
        return f44135d.get(this) & 1152921504606846975L;
    }

    public final boolean W() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f44140i;
            i iVar = (i) atomicReferenceFieldUpdater.get(this);
            long T = T();
            if (V() <= T) {
                return false;
            }
            int i10 = c.f44169b;
            long j10 = T / ((long) i10);
            if (iVar.f45847c == j10 || (iVar = O(j10, iVar)) != null) {
                iVar.b();
                if (a0(iVar, (int) (T % ((long) i10)), T)) {
                    return true;
                }
                f44136e.compareAndSet(this, T, T + 1);
            } else if (((i) atomicReferenceFieldUpdater.get(this)).f45847c < j10) {
                return false;
            }
        }
    }

    public final void a(CancellationException cancellationException) {
        E(cancellationException);
    }

    public Object c(@NotNull kotlin.coroutines.d<? super E> dVar) {
        return x0(this, dVar);
    }

    public boolean c0() {
        return d0(f44135d.get(this));
    }

    /* access modifiers changed from: protected */
    public boolean f0() {
        return false;
    }

    @NotNull
    public f<E> iterator() {
        return new a();
    }

    public void j(@NotNull Function1<? super Throwable, Unit> function1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f44143l;
        if (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, (Object) null, function1)) {
            do {
                Object obj = atomicReferenceFieldUpdater.get(this);
                if (obj != c.f44184q) {
                    if (obj == c.f44185r) {
                        throw new IllegalStateException("Another handler was already registered and successfully invoked".toString());
                    }
                    throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
                }
            } while (!androidx.concurrent.futures.b.a(f44143l, this, c.f44184q, c.f44185r));
            function1.invoke(R());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:53:?, code lost:
        return nn.h.f44192b.a(U());
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object k(E r15) {
        /*
            r14 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = f44135d
            long r0 = r0.get(r14)
            boolean r0 = r14.I0(r0)
            if (r0 == 0) goto L_0x0013
            nn.h$b r15 = nn.h.f44192b
            java.lang.Object r15 = r15.b()
            return r15
        L_0x0013:
            qn.h0 r8 = nn.c.f44177j
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f44139h
            java.lang.Object r0 = r0.get(r14)
            nn.i r0 = (nn.i) r0
        L_0x0021:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = f44135d
            long r1 = r1.getAndIncrement(r14)
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r9 = r1 & r3
            boolean r11 = r14.e0(r1)
            int r1 = nn.c.f44169b
            long r2 = (long) r1
            long r2 = r9 / r2
            long r4 = (long) r1
            long r4 = r9 % r4
            int r12 = (int) r4
            long r4 = r0.f45847c
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 == 0) goto L_0x004e
            nn.i r1 = r14.P(r2, r0)
            if (r1 != 0) goto L_0x004c
            if (r11 == 0) goto L_0x0021
            goto L_0x008e
        L_0x004c:
            r13 = r1
            goto L_0x004f
        L_0x004e:
            r13 = r0
        L_0x004f:
            r0 = r14
            r1 = r13
            r2 = r12
            r3 = r15
            r4 = r9
            r6 = r8
            r7 = r11
            int r0 = r0.P0(r1, r2, r3, r4, r6, r7)
            if (r0 == 0) goto L_0x00b0
            r1 = 1
            if (r0 == r1) goto L_0x00b3
            r1 = 2
            if (r0 == r1) goto L_0x0089
            r1 = 3
            if (r0 == r1) goto L_0x007d
            r1 = 4
            if (r0 == r1) goto L_0x0071
            r1 = 5
            if (r0 == r1) goto L_0x006c
            goto L_0x006f
        L_0x006c:
            r13.b()
        L_0x006f:
            r0 = r13
            goto L_0x0021
        L_0x0071:
            long r0 = r14.T()
            int r15 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r15 >= 0) goto L_0x008e
            r13.b()
            goto L_0x008e
        L_0x007d:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "unexpected"
            java.lang.String r0 = r0.toString()
            r15.<init>(r0)
            throw r15
        L_0x0089:
            if (r11 == 0) goto L_0x0099
            r13.p()
        L_0x008e:
            nn.h$b r15 = nn.h.f44192b
            java.lang.Throwable r0 = r14.U()
            java.lang.Object r15 = r15.a(r0)
            goto L_0x00bb
        L_0x0099:
            boolean r15 = r8 instanceof ln.g3
            if (r15 == 0) goto L_0x00a0
            ln.g3 r8 = (ln.g3) r8
            goto L_0x00a1
        L_0x00a0:
            r8 = 0
        L_0x00a1:
            if (r8 == 0) goto L_0x00a6
            r14.v0(r8, r13, r12)
        L_0x00a6:
            r13.p()
            nn.h$b r15 = nn.h.f44192b
            java.lang.Object r15 = r15.b()
            goto L_0x00bb
        L_0x00b0:
            r13.b()
        L_0x00b3:
            nn.h$b r15 = nn.h.f44192b
            kotlin.Unit r0 = kotlin.Unit.f39065a
            java.lang.Object r15 = r15.c(r0)
        L_0x00bb:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: nn.b.k(java.lang.Object):java.lang.Object");
    }

    @NotNull
    public tn.f<h<E>> l() {
        return new tn.g(this, (n) t0.f(c.f44152a, 3), (n) t0.f(d.f44153a, 3), this.f44146c);
    }

    /* access modifiers changed from: protected */
    public void m0() {
    }

    @NotNull
    public Object n() {
        i iVar;
        g3 g3Var;
        long j10 = f44136e.get(this);
        long j11 = f44135d.get(this);
        if (d0(j11)) {
            return h.f44192b.a(R());
        }
        if (j10 >= (j11 & 1152921504606846975L)) {
            return h.f44192b.b();
        }
        h0 i10 = c.f44178k;
        i iVar2 = (i) f44140i.get(this);
        while (!c0()) {
            long andIncrement = f44136e.getAndIncrement(this);
            int i11 = c.f44169b;
            long j12 = andIncrement / ((long) i11);
            int i12 = (int) (andIncrement % ((long) i11));
            if (iVar2.f45847c != j12) {
                i b10 = O(j12, iVar2);
                if (b10 == null) {
                    continue;
                } else {
                    iVar = b10;
                }
            } else {
                iVar = iVar2;
            }
            Object B = N0(iVar, i12, andIncrement, i10);
            if (B == c.f44180m) {
                if (i10 instanceof g3) {
                    g3Var = (g3) i10;
                } else {
                    g3Var = null;
                }
                if (g3Var != null) {
                    u0(g3Var, iVar, i12);
                }
                T0(andIncrement);
                iVar.p();
                return h.f44192b.b();
            } else if (B == c.f44182o) {
                if (andIncrement < V()) {
                    iVar.b();
                }
                iVar2 = iVar;
            } else if (B != c.f44181n) {
                iVar.b();
                return h.f44192b.c(B);
            } else {
                throw new IllegalStateException("unexpected".toString());
            }
        }
        return h.f44192b.a(R());
    }

    public Object q(@NotNull kotlin.coroutines.d<? super h<? extends E>> dVar) {
        return y0(this, dVar);
    }

    public boolean s(Throwable th2) {
        return H(th2, false);
    }

    /* access modifiers changed from: protected */
    public void s0() {
    }

    public Object t(E e10, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        return G0(this, e10, dVar);
    }

    /* access modifiers changed from: protected */
    public void t0() {
    }

    /* JADX WARNING: type inference failed for: r2v9, types: [qn.e] */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01e0, code lost:
        r3 = r3.e();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01e7, code lost:
        if (r3 != null) goto L_0x0202;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
            r16 = this;
            r0 = r16
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = f44135d
            long r2 = r2.get(r0)
            r4 = 60
            long r2 = r2 >> r4
            int r3 = (int) r2
            r2 = 3
            r4 = 2
            if (r3 == r4) goto L_0x001e
            if (r3 == r2) goto L_0x0018
            goto L_0x0023
        L_0x0018:
            java.lang.String r3 = "cancelled,"
            r1.append(r3)
            goto L_0x0023
        L_0x001e:
            java.lang.String r3 = "closed,"
            r1.append(r3)
        L_0x0023:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "capacity="
            r3.append(r5)
            int r5 = r0.f44144a
            r3.append(r5)
            r5 = 44
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            r1.append(r3)
            java.lang.String r3 = "data=["
            r1.append(r3)
            nn.i[] r2 = new nn.i[r2]
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = f44140i
            java.lang.Object r3 = r3.get(r0)
            r6 = 0
            r2[r6] = r3
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = f44139h
            java.lang.Object r3 = r3.get(r0)
            r7 = 1
            r2[r7] = r3
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = f44141j
            java.lang.Object r3 = r3.get(r0)
            r2[r4] = r3
            java.util.List r2 = kotlin.collections.r.m(r2)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x006c:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0088
            java.lang.Object r4 = r2.next()
            r8 = r4
            nn.i r8 = (nn.i) r8
            nn.i r9 = nn.c.f44168a
            if (r8 == r9) goto L_0x0081
            r8 = 1
            goto L_0x0082
        L_0x0081:
            r8 = 0
        L_0x0082:
            if (r8 == 0) goto L_0x006c
            r3.add(r4)
            goto L_0x006c
        L_0x0088:
            java.util.Iterator r2 = r3.iterator()
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0206
            java.lang.Object r3 = r2.next()
            boolean r4 = r2.hasNext()
            if (r4 != 0) goto L_0x009d
            goto L_0x00b7
        L_0x009d:
            r4 = r3
            nn.i r4 = (nn.i) r4
            long r8 = r4.f45847c
        L_0x00a2:
            java.lang.Object r4 = r2.next()
            r10 = r4
            nn.i r10 = (nn.i) r10
            long r10 = r10.f45847c
            int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r12 <= 0) goto L_0x00b1
            r3 = r4
            r8 = r10
        L_0x00b1:
            boolean r4 = r2.hasNext()
            if (r4 != 0) goto L_0x00a2
        L_0x00b7:
            nn.i r3 = (nn.i) r3
            long r10 = r16.T()
            long r12 = r16.V()
        L_0x00c1:
            int r2 = nn.c.f44169b
            r4 = 0
        L_0x00c4:
            if (r4 >= r2) goto L_0x01e0
            long r8 = r3.f45847c
            int r14 = nn.c.f44169b
            long r14 = (long) r14
            long r8 = r8 * r14
            long r14 = (long) r4
            long r8 = r8 + r14
            int r14 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r14 < 0) goto L_0x00d7
            int r15 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r15 >= 0) goto L_0x01e9
        L_0x00d7:
            java.lang.Object r15 = r3.w(r4)
            java.lang.Object r6 = r3.v(r4)
            boolean r7 = r15 instanceof ln.o
            if (r7 == 0) goto L_0x00f9
            int r7 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r7 >= 0) goto L_0x00ed
            if (r14 < 0) goto L_0x00ed
            java.lang.String r7 = "receive"
            goto L_0x01a6
        L_0x00ed:
            if (r14 >= 0) goto L_0x00f5
            if (r7 < 0) goto L_0x00f5
            java.lang.String r7 = "send"
            goto L_0x01a6
        L_0x00f5:
            java.lang.String r7 = "cont"
            goto L_0x01a6
        L_0x00f9:
            boolean r7 = r15 instanceof tn.j
            if (r7 == 0) goto L_0x0113
            int r7 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r7 >= 0) goto L_0x0107
            if (r14 < 0) goto L_0x0107
            java.lang.String r7 = "onReceive"
            goto L_0x01a6
        L_0x0107:
            if (r14 >= 0) goto L_0x010f
            if (r7 < 0) goto L_0x010f
            java.lang.String r7 = "onSend"
            goto L_0x01a6
        L_0x010f:
            java.lang.String r7 = "select"
            goto L_0x01a6
        L_0x0113:
            boolean r7 = r15 instanceof nn.s
            if (r7 == 0) goto L_0x011b
            java.lang.String r7 = "receiveCatching"
            goto L_0x01a6
        L_0x011b:
            boolean r7 = r15 instanceof nn.b.C0821b
            if (r7 == 0) goto L_0x0123
            java.lang.String r7 = "sendBroadcast"
            goto L_0x01a6
        L_0x0123:
            boolean r7 = r15 instanceof nn.v
            if (r7 == 0) goto L_0x013f
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "EB("
            r7.append(r8)
            r7.append(r15)
            r8 = 41
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            goto L_0x01a6
        L_0x013f:
            qn.h0 r7 = nn.c.f44173f
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r15, r7)
            if (r7 == 0) goto L_0x014b
            r7 = 1
            goto L_0x0153
        L_0x014b:
            qn.h0 r7 = nn.c.f44174g
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r15, r7)
        L_0x0153:
            if (r7 == 0) goto L_0x0158
            java.lang.String r7 = "resuming_sender"
            goto L_0x01a6
        L_0x0158:
            if (r15 != 0) goto L_0x015c
            r7 = 1
            goto L_0x0164
        L_0x015c:
            qn.h0 r7 = nn.c.f44172e
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r15, r7)
        L_0x0164:
            if (r7 == 0) goto L_0x0168
            r7 = 1
            goto L_0x0170
        L_0x0168:
            qn.h0 r7 = nn.c.f44176i
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r15, r7)
        L_0x0170:
            if (r7 == 0) goto L_0x0174
            r7 = 1
            goto L_0x017c
        L_0x0174:
            qn.h0 r7 = nn.c.f44175h
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r15, r7)
        L_0x017c:
            if (r7 == 0) goto L_0x0180
            r7 = 1
            goto L_0x0188
        L_0x0180:
            qn.h0 r7 = nn.c.f44178k
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r15, r7)
        L_0x0188:
            if (r7 == 0) goto L_0x018c
            r7 = 1
            goto L_0x0194
        L_0x018c:
            qn.h0 r7 = nn.c.f44177j
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r15, r7)
        L_0x0194:
            if (r7 == 0) goto L_0x0198
            r7 = 1
            goto L_0x01a0
        L_0x0198:
            qn.h0 r7 = nn.c.z()
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r15, r7)
        L_0x01a0:
            if (r7 != 0) goto L_0x01da
            java.lang.String r7 = r15.toString()
        L_0x01a6:
            if (r6 == 0) goto L_0x01c8
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r9 = 40
            r8.append(r9)
            r8.append(r7)
            r8.append(r5)
            r8.append(r6)
            java.lang.String r6 = "),"
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            r1.append(r6)
            goto L_0x01da
        L_0x01c8:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r7)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            r1.append(r6)
        L_0x01da:
            int r4 = r4 + 1
            r6 = 0
            r7 = 1
            goto L_0x00c4
        L_0x01e0:
            qn.e r2 = r3.e()
            r3 = r2
            nn.i r3 = (nn.i) r3
            if (r3 != 0) goto L_0x0202
        L_0x01e9:
            char r2 = kotlin.text.u.x1(r1)
            if (r2 != r5) goto L_0x01f8
            int r2 = r1.length()
            r4 = 1
            int r2 = r2 - r4
            r1.deleteCharAt(r2)
        L_0x01f8:
            java.lang.String r2 = "]"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            return r1
        L_0x0202:
            r6 = 0
            r7 = 1
            goto L_0x00c1
        L_0x0206:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: nn.b.toString():java.lang.String");
    }

    public boolean v() {
        return e0(f44135d.get(this));
    }
}
