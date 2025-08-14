package ln;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.h;
import kotlin.coroutines.jvm.internal.k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import qn.a0;
import qn.r;
import qn.s;

public class g2 implements y1, w, p2 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f43756a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f43757b;
    private volatile Object _parentHandle;
    private volatile Object _state;

    private static final class a<T> extends p<T> {
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        private final g2 f43758i;

        public a(@NotNull kotlin.coroutines.d<? super T> dVar, @NotNull g2 g2Var) {
            super(dVar, 1);
            this.f43758i = g2Var;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public String I() {
            return "AwaitContinuation";
        }

        @NotNull
        public Throwable x(@NotNull y1 y1Var) {
            Throwable e10;
            Object j02 = this.f43758i.j0();
            if ((j02 instanceof c) && (e10 = ((c) j02).e()) != null) {
                return e10;
            }
            if (j02 instanceof c0) {
                return ((c0) j02).f43726a;
            }
            return y1Var.D();
        }
    }

    private static final class b extends f2 {
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final g2 f43759e;
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        private final c f43760f;
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        private final v f43761g;

        /* renamed from: h  reason: collision with root package name */
        private final Object f43762h;

        public b(@NotNull g2 g2Var, @NotNull c cVar, @NotNull v vVar, Object obj) {
            this.f43759e = g2Var;
            this.f43760f = cVar;
            this.f43761g = vVar;
            this.f43762h = obj;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            v((Throwable) obj);
            return Unit.f39065a;
        }

        public void v(Throwable th2) {
            this.f43759e.Q(this.f43760f, this.f43761g, this.f43762h);
        }
    }

    private static final class c implements t1 {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private static final AtomicIntegerFieldUpdater f43763b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private static final AtomicReferenceFieldUpdater f43764c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private static final AtomicReferenceFieldUpdater f43765d;
        private volatile Object _exceptionsHolder;
        private volatile int _isCompleting;
        private volatile Object _rootCause;
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final l2 f43766a;

        static {
            Class<Object> cls = Object.class;
            Class<c> cls2 = c.class;
            f43763b = AtomicIntegerFieldUpdater.newUpdater(cls2, "_isCompleting");
            f43764c = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "_rootCause");
            f43765d = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "_exceptionsHolder");
        }

        public c(@NotNull l2 l2Var, boolean z10, Throwable th2) {
            this.f43766a = l2Var;
            this._isCompleting = z10 ? 1 : 0;
            this._rootCause = th2;
        }

        private final ArrayList<Throwable> c() {
            return new ArrayList<>(4);
        }

        private final Object d() {
            return f43765d.get(this);
        }

        private final void k(Object obj) {
            f43765d.set(this, obj);
        }

        public final void a(@NotNull Throwable th2) {
            Throwable e10 = e();
            if (e10 == null) {
                l(th2);
            } else if (th2 != e10) {
                Object d10 = d();
                if (d10 == null) {
                    k(th2);
                } else if (d10 instanceof Throwable) {
                    if (th2 != d10) {
                        ArrayList<Throwable> c10 = c();
                        c10.add(d10);
                        c10.add(th2);
                        k(c10);
                    }
                } else if (d10 instanceof ArrayList) {
                    ((ArrayList) d10).add(th2);
                } else {
                    throw new IllegalStateException(("State is " + d10).toString());
                }
            }
        }

        @NotNull
        public l2 b() {
            return this.f43766a;
        }

        public final Throwable e() {
            return (Throwable) f43764c.get(this);
        }

        public final boolean f() {
            return e() != null;
        }

        public final boolean g() {
            return f43763b.get(this) != 0;
        }

        public final boolean h() {
            return d() == h2.f43780e;
        }

        @NotNull
        public final List<Throwable> i(Throwable th2) {
            ArrayList<Throwable> arrayList;
            Object d10 = d();
            if (d10 == null) {
                arrayList = c();
            } else if (d10 instanceof Throwable) {
                ArrayList<Throwable> c10 = c();
                c10.add(d10);
                arrayList = c10;
            } else if (d10 instanceof ArrayList) {
                arrayList = (ArrayList) d10;
            } else {
                throw new IllegalStateException(("State is " + d10).toString());
            }
            Throwable e10 = e();
            if (e10 != null) {
                arrayList.add(0, e10);
            }
            if (th2 != null && !Intrinsics.a(th2, e10)) {
                arrayList.add(th2);
            }
            k(h2.f43780e);
            return arrayList;
        }

        public boolean isActive() {
            return e() == null;
        }

        public final void j(boolean z10) {
            f43763b.set(this, z10 ? 1 : 0);
        }

        public final void l(Throwable th2) {
            f43764c.set(this, th2);
        }

        @NotNull
        public String toString() {
            return "Finishing[cancelling=" + f() + ", completing=" + g() + ", rootCause=" + e() + ", exceptions=" + d() + ", list=" + b() + ']';
        }
    }

    public static final class d extends s.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ g2 f43767d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Object f43768e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(s sVar, g2 g2Var, Object obj) {
            super(sVar);
            this.f43767d = g2Var;
            this.f43768e = obj;
        }

        /* renamed from: f */
        public Object d(@NotNull s sVar) {
            boolean z10;
            if (this.f43767d.j0() == this.f43768e) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return null;
            }
            return r.a();
        }
    }

    @f(c = "kotlinx.coroutines.JobSupport$children$1", f = "JobSupport.kt", l = {955, 957}, m = "invokeSuspend")
    static final class e extends k implements Function2<kotlin.sequences.k<? super y1>, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: r  reason: collision with root package name */
        Object f43769r;

        /* renamed from: s  reason: collision with root package name */
        Object f43770s;

        /* renamed from: t  reason: collision with root package name */
        int f43771t;

        /* renamed from: u  reason: collision with root package name */
        private /* synthetic */ Object f43772u;

        /* renamed from: v  reason: collision with root package name */
        final /* synthetic */ g2 f43773v;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(g2 g2Var, kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
            this.f43773v = g2Var;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            e eVar = new e(this.f43773v, dVar);
            eVar.f43772u = obj;
            return eVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x0066  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r7.f43771t
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x002b
                if (r1 == r3) goto L_0x0027
                if (r1 != r2) goto L_0x001f
                java.lang.Object r1 = r7.f43770s
                qn.s r1 = (qn.s) r1
                java.lang.Object r3 = r7.f43769r
                qn.q r3 = (qn.q) r3
                java.lang.Object r4 = r7.f43772u
                kotlin.sequences.k r4 = (kotlin.sequences.k) r4
                sk.u.b(r8)
                r8 = r7
                goto L_0x007e
            L_0x001f:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L_0x0027:
                sk.u.b(r8)
                goto L_0x0083
            L_0x002b:
                sk.u.b(r8)
                java.lang.Object r8 = r7.f43772u
                kotlin.sequences.k r8 = (kotlin.sequences.k) r8
                ln.g2 r1 = r7.f43773v
                java.lang.Object r1 = r1.j0()
                boolean r4 = r1 instanceof ln.v
                if (r4 == 0) goto L_0x0049
                ln.v r1 = (ln.v) r1
                ln.w r1 = r1.f43835e
                r7.f43771t = r3
                java.lang.Object r8 = r8.c(r1, r7)
                if (r8 != r0) goto L_0x0083
                return r0
            L_0x0049:
                boolean r3 = r1 instanceof ln.t1
                if (r3 == 0) goto L_0x0083
                ln.t1 r1 = (ln.t1) r1
                ln.l2 r1 = r1.b()
                if (r1 == 0) goto L_0x0083
                java.lang.Object r3 = r1.k()
                qn.s r3 = (qn.s) r3
                r4 = r8
                r8 = r7
                r6 = r3
                r3 = r1
                r1 = r6
            L_0x0060:
                boolean r5 = kotlin.jvm.internal.Intrinsics.a(r1, r3)
                if (r5 != 0) goto L_0x0083
                boolean r5 = r1 instanceof ln.v
                if (r5 == 0) goto L_0x007e
                r5 = r1
                ln.v r5 = (ln.v) r5
                ln.w r5 = r5.f43835e
                r8.f43772u = r4
                r8.f43769r = r3
                r8.f43770s = r1
                r8.f43771t = r2
                java.lang.Object r5 = r4.c(r5, r8)
                if (r5 != r0) goto L_0x007e
                return r0
            L_0x007e:
                qn.s r1 = r1.l()
                goto L_0x0060
            L_0x0083:
                kotlin.Unit r8 = kotlin.Unit.f39065a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: ln.g2.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* renamed from: l */
        public final Object invoke(@NotNull kotlin.sequences.k<? super y1> kVar, kotlin.coroutines.d<? super Unit> dVar) {
            return ((e) create(kVar, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    static {
        Class<Object> cls = Object.class;
        Class<g2> cls2 = g2.class;
        f43756a = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "_state");
        f43757b = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "_parentHandle");
    }

    public g2(boolean z10) {
        h1 h1Var;
        if (z10) {
            h1Var = h2.f43782g;
        } else {
            h1Var = h2.f43781f;
        }
        this._state = h1Var;
    }

    private final void B(Throwable th2, List<? extends Throwable> list) {
        if (list.size() > 1) {
            Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
            for (Throwable th3 : list) {
                if (th3 != th2 && th3 != th2 && !(th3 instanceof CancellationException) && newSetFromMap.add(th3)) {
                    f.a(th2, th3);
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [ln.s1] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void C0(ln.h1 r3) {
        /*
            r2 = this;
            ln.l2 r0 = new ln.l2
            r0.<init>()
            boolean r1 = r3.isActive()
            if (r1 == 0) goto L_0x000c
            goto L_0x0012
        L_0x000c:
            ln.s1 r1 = new ln.s1
            r1.<init>(r0)
            r0 = r1
        L_0x0012:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = f43756a
            androidx.concurrent.futures.b.a(r1, r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ln.g2.C0(ln.h1):void");
    }

    private final void D0(f2 f2Var) {
        f2Var.f(new l2());
        androidx.concurrent.futures.b.a(f43756a, this, f2Var, f2Var.l());
    }

    private final Object G(kotlin.coroutines.d<Object> dVar) {
        a aVar = new a(c.d(dVar), this);
        aVar.C();
        r.a(aVar, V(new q2(aVar)));
        Object z10 = aVar.z();
        if (z10 == d.f()) {
            h.c(dVar);
        }
        return z10;
    }

    private final int G0(Object obj) {
        if (obj instanceof h1) {
            if (((h1) obj).isActive()) {
                return 0;
            }
            if (!androidx.concurrent.futures.b.a(f43756a, this, obj, h2.f43782g)) {
                return -1;
            }
            B0();
            return 1;
        } else if (!(obj instanceof s1)) {
            return 0;
        } else {
            if (!androidx.concurrent.futures.b.a(f43756a, this, obj, ((s1) obj).b())) {
                return -1;
            }
            B0();
            return 1;
        }
    }

    private final String H0(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (cVar.f()) {
                return "Cancelling";
            }
            if (cVar.g()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof t1) {
            if (((t1) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof c0) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static /* synthetic */ CancellationException J0(g2 g2Var, Throwable th2, String str, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return g2Var.I0(th2, str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
    }

    private final Object K(Object obj) {
        Object N0;
        do {
            Object j02 = j0();
            if (!(j02 instanceof t1) || ((j02 instanceof c) && ((c) j02).g())) {
                return h2.f43776a;
            }
            N0 = N0(j02, new c0(R(obj), false, 2, (DefaultConstructorMarker) null));
        } while (N0 == h2.f43778c);
        return N0;
    }

    private final boolean L0(t1 t1Var, Object obj) {
        if (!androidx.concurrent.futures.b.a(f43756a, this, t1Var, h2.g(obj))) {
            return false;
        }
        z0((Throwable) null);
        A0(obj);
        P(t1Var, obj);
        return true;
    }

    private final boolean M(Throwable th2) {
        if (n0()) {
            return true;
        }
        boolean z10 = th2 instanceof CancellationException;
        u i02 = i0();
        if (i02 == null || i02 == n2.f43811a) {
            return z10;
        }
        if (i02.a(th2) || z10) {
            return true;
        }
        return false;
    }

    private final boolean M0(t1 t1Var, Throwable th2) {
        l2 g02 = g0(t1Var);
        if (g02 == null) {
            return false;
        }
        if (!androidx.concurrent.futures.b.a(f43756a, this, t1Var, new c(g02, false, th2))) {
            return false;
        }
        x0(g02, th2);
        return true;
    }

    private final Object N0(Object obj, Object obj2) {
        if (!(obj instanceof t1)) {
            return h2.f43776a;
        }
        if ((!(obj instanceof h1) && !(obj instanceof f2)) || (obj instanceof v) || (obj2 instanceof c0)) {
            return O0((t1) obj, obj2);
        }
        if (L0((t1) obj, obj2)) {
            return obj2;
        }
        return h2.f43778c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x006e, code lost:
        r3 = (java.lang.Throwable) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0071, code lost:
        if (r2 == null) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0073, code lost:
        x0(r0, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0076, code lost:
        r9 = T(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x007a, code lost:
        if (r9 == null) goto L_0x0085;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0080, code lost:
        if (P0(r1, r9, r10) == false) goto L_0x0085;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0084, code lost:
        return ln.h2.f43777b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0089, code lost:
        return S(r1, r10);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.Object O0(ln.t1 r9, java.lang.Object r10) {
        /*
            r8 = this;
            ln.l2 r0 = r8.g0(r9)
            if (r0 != 0) goto L_0x000b
            qn.h0 r9 = ln.h2.f43778c
            return r9
        L_0x000b:
            boolean r1 = r9 instanceof ln.g2.c
            r2 = 0
            if (r1 == 0) goto L_0x0014
            r1 = r9
            ln.g2$c r1 = (ln.g2.c) r1
            goto L_0x0015
        L_0x0014:
            r1 = r2
        L_0x0015:
            r3 = 0
            if (r1 != 0) goto L_0x001d
            ln.g2$c r1 = new ln.g2$c
            r1.<init>(r0, r3, r2)
        L_0x001d:
            kotlin.jvm.internal.m0 r4 = new kotlin.jvm.internal.m0
            r4.<init>()
            monitor-enter(r1)
            boolean r5 = r1.g()     // Catch:{ all -> 0x008a }
            if (r5 == 0) goto L_0x002f
            qn.h0 r9 = ln.h2.f43776a     // Catch:{ all -> 0x008a }
            monitor-exit(r1)
            return r9
        L_0x002f:
            r5 = 1
            r1.j(r5)     // Catch:{ all -> 0x008a }
            if (r1 == r9) goto L_0x0043
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = f43756a     // Catch:{ all -> 0x008a }
            boolean r6 = androidx.concurrent.futures.b.a(r6, r8, r9, r1)     // Catch:{ all -> 0x008a }
            if (r6 != 0) goto L_0x0043
            qn.h0 r9 = ln.h2.f43778c     // Catch:{ all -> 0x008a }
            monitor-exit(r1)
            return r9
        L_0x0043:
            boolean r6 = r1.f()     // Catch:{ all -> 0x008a }
            boolean r7 = r10 instanceof ln.c0     // Catch:{ all -> 0x008a }
            if (r7 == 0) goto L_0x004f
            r7 = r10
            ln.c0 r7 = (ln.c0) r7     // Catch:{ all -> 0x008a }
            goto L_0x0050
        L_0x004f:
            r7 = r2
        L_0x0050:
            if (r7 == 0) goto L_0x0057
            java.lang.Throwable r7 = r7.f43726a     // Catch:{ all -> 0x008a }
            r1.a(r7)     // Catch:{ all -> 0x008a }
        L_0x0057:
            java.lang.Throwable r7 = r1.e()     // Catch:{ all -> 0x008a }
            if (r6 != 0) goto L_0x005e
            r3 = 1
        L_0x005e:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch:{ all -> 0x008a }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x008a }
            if (r3 == 0) goto L_0x0069
            r2 = r7
        L_0x0069:
            r4.f39149a = r2     // Catch:{ all -> 0x008a }
            kotlin.Unit r3 = kotlin.Unit.f39065a     // Catch:{ all -> 0x008a }
            monitor-exit(r1)
            r3 = r2
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            if (r2 == 0) goto L_0x0076
            r8.x0(r0, r2)
        L_0x0076:
            ln.v r9 = r8.T(r9)
            if (r9 == 0) goto L_0x0085
            boolean r9 = r8.P0(r1, r9, r10)
            if (r9 == 0) goto L_0x0085
            qn.h0 r9 = ln.h2.f43777b
            return r9
        L_0x0085:
            java.lang.Object r9 = r8.S(r1, r10)
            return r9
        L_0x008a:
            r9 = move-exception
            monitor-exit(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ln.g2.O0(ln.t1, java.lang.Object):java.lang.Object");
    }

    private final void P(t1 t1Var, Object obj) {
        c0 c0Var;
        u i02 = i0();
        if (i02 != null) {
            i02.dispose();
            F0(n2.f43811a);
        }
        Throwable th2 = null;
        if (obj instanceof c0) {
            c0Var = (c0) obj;
        } else {
            c0Var = null;
        }
        if (c0Var != null) {
            th2 = c0Var.f43726a;
        }
        if (t1Var instanceof f2) {
            try {
                ((f2) t1Var).v(th2);
            } catch (Throwable th3) {
                l0(new f0("Exception in completion handler " + t1Var + " for " + this, th3));
            }
        } else {
            l2 b10 = t1Var.b();
            if (b10 != null) {
                y0(b10, th2);
            }
        }
    }

    private final boolean P0(c cVar, v vVar, Object obj) {
        while (y1.a.d(vVar.f43835e, false, false, new b(this, cVar, vVar, obj), 1, (Object) null) == n2.f43811a) {
            vVar = w0(vVar);
            if (vVar == null) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public final void Q(c cVar, v vVar, Object obj) {
        v w02 = w0(vVar);
        if (w02 == null || !P0(cVar, w02, obj)) {
            C(S(cVar, obj));
        }
    }

    private final Throwable R(Object obj) {
        boolean z10;
        if (obj == null) {
            z10 = true;
        } else {
            z10 = obj instanceof Throwable;
        }
        if (!z10) {
            return ((p2) obj).h0();
        }
        Throwable th2 = (Throwable) obj;
        if (th2 == null) {
            return new z1(N(), (Throwable) null, this);
        }
        return th2;
    }

    private final Object S(c cVar, Object obj) {
        c0 c0Var;
        Throwable th2;
        boolean f10;
        Throwable Z;
        if (obj instanceof c0) {
            c0Var = (c0) obj;
        } else {
            c0Var = null;
        }
        if (c0Var != null) {
            th2 = c0Var.f43726a;
        } else {
            th2 = null;
        }
        synchronized (cVar) {
            f10 = cVar.f();
            List<Throwable> i10 = cVar.i(th2);
            Z = Z(cVar, i10);
            if (Z != null) {
                B(Z, i10);
            }
        }
        boolean z10 = false;
        if (!(Z == null || Z == th2)) {
            obj = new c0(Z, false, 2, (DefaultConstructorMarker) null);
        }
        if (Z != null) {
            if (M(Z) || k0(Z)) {
                z10 = true;
            }
            if (z10) {
                ((c0) obj).b();
            }
        }
        if (!f10) {
            z0(Z);
        }
        A0(obj);
        androidx.concurrent.futures.b.a(f43756a, this, cVar, h2.g(obj));
        P(cVar, obj);
        return obj;
    }

    private final v T(t1 t1Var) {
        v vVar = t1Var instanceof v ? (v) t1Var : null;
        if (vVar != null) {
            return vVar;
        }
        l2 b10 = t1Var.b();
        if (b10 != null) {
            return w0(b10);
        }
        return null;
    }

    private final Throwable Y(Object obj) {
        c0 c0Var = obj instanceof c0 ? (c0) obj : null;
        if (c0Var != null) {
            return c0Var.f43726a;
        }
        return null;
    }

    private final Throwable Z(c cVar, List<? extends Throwable> list) {
        T t10;
        boolean z10;
        T t11 = null;
        if (!list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    t10 = null;
                    break;
                }
                t10 = it.next();
                if (!(((Throwable) t10) instanceof CancellationException)) {
                    break;
                }
            }
            Throwable th2 = (Throwable) t10;
            if (th2 != null) {
                return th2;
            }
            Throwable th3 = (Throwable) list.get(0);
            if (th3 instanceof a3) {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    T next = it2.next();
                    Throwable th4 = (Throwable) next;
                    if (th4 == th3 || !(th4 instanceof a3)) {
                        z10 = false;
                        continue;
                    } else {
                        z10 = true;
                        continue;
                    }
                    if (z10) {
                        t11 = next;
                        break;
                    }
                }
                Throwable th5 = (Throwable) t11;
                if (th5 != null) {
                    return th5;
                }
            }
            return th3;
        } else if (cVar.f()) {
            return new z1(N(), (Throwable) null, this);
        } else {
            return null;
        }
    }

    private final l2 g0(t1 t1Var) {
        l2 b10 = t1Var.b();
        if (b10 != null) {
            return b10;
        }
        if (t1Var instanceof h1) {
            return new l2();
        }
        if (t1Var instanceof f2) {
            D0((f2) t1Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + t1Var).toString());
    }

    private final boolean o0() {
        Object j02;
        do {
            j02 = j0();
            if (!(j02 instanceof t1)) {
                return false;
            }
        } while (G0(j02) < 0);
        return true;
    }

    private final Object p0(kotlin.coroutines.d<? super Unit> dVar) {
        p pVar = new p(c.d(dVar), 1);
        pVar.C();
        r.a(pVar, V(new r2(pVar)));
        Object z10 = pVar.z();
        if (z10 == d.f()) {
            h.c(dVar);
        }
        if (z10 == d.f()) {
            return z10;
        }
        return Unit.f39065a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x003e, code lost:
        if (r0 == null) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0040, code lost:
        x0(((ln.g2.c) r2).b(), r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x004d, code lost:
        return ln.h2.a();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.Object r0(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 0
            r1 = r0
        L_0x0002:
            java.lang.Object r2 = r6.j0()
            boolean r3 = r2 instanceof ln.g2.c
            if (r3 == 0) goto L_0x0051
            monitor-enter(r2)
            r3 = r2
            ln.g2$c r3 = (ln.g2.c) r3     // Catch:{ all -> 0x004e }
            boolean r3 = r3.h()     // Catch:{ all -> 0x004e }
            if (r3 == 0) goto L_0x001a
            qn.h0 r7 = ln.h2.f43779d     // Catch:{ all -> 0x004e }
            monitor-exit(r2)
            return r7
        L_0x001a:
            r3 = r2
            ln.g2$c r3 = (ln.g2.c) r3     // Catch:{ all -> 0x004e }
            boolean r3 = r3.f()     // Catch:{ all -> 0x004e }
            if (r7 != 0) goto L_0x0025
            if (r3 != 0) goto L_0x0031
        L_0x0025:
            if (r1 != 0) goto L_0x002b
            java.lang.Throwable r1 = r6.R(r7)     // Catch:{ all -> 0x004e }
        L_0x002b:
            r7 = r2
            ln.g2$c r7 = (ln.g2.c) r7     // Catch:{ all -> 0x004e }
            r7.a(r1)     // Catch:{ all -> 0x004e }
        L_0x0031:
            r7 = r2
            ln.g2$c r7 = (ln.g2.c) r7     // Catch:{ all -> 0x004e }
            java.lang.Throwable r7 = r7.e()     // Catch:{ all -> 0x004e }
            r1 = r3 ^ 1
            if (r1 == 0) goto L_0x003d
            r0 = r7
        L_0x003d:
            monitor-exit(r2)
            if (r0 == 0) goto L_0x0049
            ln.g2$c r2 = (ln.g2.c) r2
            ln.l2 r7 = r2.b()
            r6.x0(r7, r0)
        L_0x0049:
            qn.h0 r7 = ln.h2.f43776a
            return r7
        L_0x004e:
            r7 = move-exception
            monitor-exit(r2)
            throw r7
        L_0x0051:
            boolean r3 = r2 instanceof ln.t1
            if (r3 == 0) goto L_0x00a2
            if (r1 != 0) goto L_0x005b
            java.lang.Throwable r1 = r6.R(r7)
        L_0x005b:
            r3 = r2
            ln.t1 r3 = (ln.t1) r3
            boolean r4 = r3.isActive()
            if (r4 == 0) goto L_0x006f
            boolean r2 = r6.M0(r3, r1)
            if (r2 == 0) goto L_0x0002
            qn.h0 r7 = ln.h2.f43776a
            return r7
        L_0x006f:
            ln.c0 r3 = new ln.c0
            r4 = 0
            r5 = 2
            r3.<init>(r1, r4, r5, r0)
            java.lang.Object r3 = r6.N0(r2, r3)
            qn.h0 r4 = ln.h2.f43776a
            if (r3 == r4) goto L_0x0087
            qn.h0 r2 = ln.h2.f43778c
            if (r3 == r2) goto L_0x0002
            return r3
        L_0x0087:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Cannot happen in "
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        L_0x00a2:
            qn.h0 r7 = ln.h2.f43779d
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ln.g2.r0(java.lang.Object):java.lang.Object");
    }

    private final f2 u0(Function1<? super Throwable, Unit> function1, boolean z10) {
        f2 f2Var = null;
        if (z10) {
            if (function1 instanceof a2) {
                f2Var = (a2) function1;
            }
            if (f2Var == null) {
                f2Var = new w1(function1);
            }
        } else {
            if (function1 instanceof f2) {
                f2Var = (f2) function1;
            }
            if (f2Var == null) {
                f2Var = new x1(function1);
            }
        }
        f2Var.x(this);
        return f2Var;
    }

    private final v w0(s sVar) {
        while (sVar.o()) {
            sVar = sVar.n();
        }
        while (true) {
            sVar = sVar.l();
            if (!sVar.o()) {
                if (sVar instanceof v) {
                    return (v) sVar;
                }
                if (sVar instanceof l2) {
                    return null;
                }
            }
        }
    }

    private final void x0(l2 l2Var, Throwable th2) {
        z0(th2);
        f0 f0Var = null;
        for (s sVar = (s) l2Var.k(); !Intrinsics.a(sVar, l2Var); sVar = sVar.l()) {
            if (sVar instanceof a2) {
                f2 f2Var = (f2) sVar;
                try {
                    f2Var.v(th2);
                } catch (Throwable th3) {
                    if (f0Var != null) {
                        f.a(f0Var, th3);
                    } else {
                        f0Var = new f0("Exception in completion handler " + f2Var + " for " + this, th3);
                        Unit unit = Unit.f39065a;
                    }
                }
            }
        }
        if (f0Var != null) {
            l0(f0Var);
        }
        M(th2);
    }

    private final void y0(l2 l2Var, Throwable th2) {
        f0 f0Var = null;
        for (s sVar = (s) l2Var.k(); !Intrinsics.a(sVar, l2Var); sVar = sVar.l()) {
            if (sVar instanceof f2) {
                f2 f2Var = (f2) sVar;
                try {
                    f2Var.v(th2);
                } catch (Throwable th3) {
                    if (f0Var != null) {
                        f.a(f0Var, th3);
                    } else {
                        f0Var = new f0("Exception in completion handler " + f2Var + " for " + this, th3);
                        Unit unit = Unit.f39065a;
                    }
                }
            }
        }
        if (f0Var != null) {
            l0(f0Var);
        }
    }

    private final boolean z(Object obj, l2 l2Var, f2 f2Var) {
        int t10;
        d dVar = new d(f2Var, this, obj);
        do {
            t10 = l2Var.n().t(f2Var, l2Var, dVar);
            if (t10 == 1) {
                return true;
            }
        } while (t10 != 2);
        return false;
    }

    @NotNull
    public final e1 A(boolean z10, boolean z11, @NotNull Function1<? super Throwable, Unit> function1) {
        c0 c0Var;
        f2 u02 = u0(function1, z10);
        while (true) {
            Object j02 = j0();
            if (j02 instanceof h1) {
                h1 h1Var = (h1) j02;
                if (!h1Var.isActive()) {
                    C0(h1Var);
                } else if (androidx.concurrent.futures.b.a(f43756a, this, j02, u02)) {
                    return u02;
                }
            } else {
                Throwable th2 = null;
                if (j02 instanceof t1) {
                    l2 b10 = ((t1) j02).b();
                    if (b10 == null) {
                        D0((f2) j02);
                    } else {
                        e1 e1Var = n2.f43811a;
                        if (z10 && (j02 instanceof c)) {
                            synchronized (j02) {
                                th2 = ((c) j02).e();
                                if (th2 == null || ((function1 instanceof v) && !((c) j02).g())) {
                                    if (z(j02, b10, u02)) {
                                        if (th2 == null) {
                                            return u02;
                                        }
                                        e1Var = u02;
                                    }
                                }
                                Unit unit = Unit.f39065a;
                            }
                        }
                        if (th2 != null) {
                            if (z11) {
                                function1.invoke(th2);
                            }
                            return e1Var;
                        } else if (z(j02, b10, u02)) {
                            return u02;
                        }
                    }
                } else {
                    if (z11) {
                        if (j02 instanceof c0) {
                            c0Var = (c0) j02;
                        } else {
                            c0Var = null;
                        }
                        if (c0Var != null) {
                            th2 = c0Var.f43726a;
                        }
                        function1.invoke(th2);
                    }
                    return n2.f43811a;
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void A0(Object obj) {
    }

    /* access modifiers changed from: protected */
    public void B0() {
    }

    /* access modifiers changed from: protected */
    public void C(Object obj) {
    }

    @NotNull
    public final CancellationException D() {
        Object j02 = j0();
        if (j02 instanceof c) {
            Throwable e10 = ((c) j02).e();
            if (e10 != null) {
                CancellationException I0 = I0(e10, q0.a(this) + " is cancelling");
                if (I0 != null) {
                    return I0;
                }
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (j02 instanceof t1) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (j02 instanceof c0) {
            return J0(this, ((c0) j02).f43726a, (String) null, 1, (Object) null);
        } else {
            return new z1(q0.a(this) + " has completed normally", (Throwable) null, this);
        }
    }

    public final void E(@NotNull p2 p2Var) {
        I(p2Var);
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void E0(@org.jetbrains.annotations.NotNull ln.f2 r4) {
        /*
            r3 = this;
        L_0x0000:
            java.lang.Object r0 = r3.j0()
            boolean r1 = r0 instanceof ln.f2
            if (r1 == 0) goto L_0x0018
            if (r0 == r4) goto L_0x000b
            return
        L_0x000b:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = f43756a
            ln.h1 r2 = ln.h2.f43782g
            boolean r0 = androidx.concurrent.futures.b.a(r1, r3, r0, r2)
            if (r0 == 0) goto L_0x0000
            return
        L_0x0018:
            boolean r1 = r0 instanceof ln.t1
            if (r1 == 0) goto L_0x0027
            ln.t1 r0 = (ln.t1) r0
            ln.l2 r0 = r0.b()
            if (r0 == 0) goto L_0x0027
            r4.q()
        L_0x0027:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ln.g2.E0(ln.f2):void");
    }

    /* access modifiers changed from: protected */
    public final Object F(@NotNull kotlin.coroutines.d<Object> dVar) {
        Object j02;
        do {
            j02 = j0();
            if (!(j02 instanceof t1)) {
                if (!(j02 instanceof c0)) {
                    return h2.h(j02);
                }
                throw ((c0) j02).f43726a;
            }
        } while (G0(j02) < 0);
        return G(dVar);
    }

    public final void F0(u uVar) {
        f43757b.set(this, uVar);
    }

    public final boolean H(Throwable th2) {
        return I(th2);
    }

    public final boolean I(Object obj) {
        Object a10 = h2.f43776a;
        if (e0() && (a10 = K(obj)) == h2.f43777b) {
            return true;
        }
        if (a10 == h2.f43776a) {
            a10 = r0(obj);
        }
        if (a10 == h2.f43776a || a10 == h2.f43777b) {
            return true;
        }
        if (a10 == h2.f43779d) {
            return false;
        }
        C(a10);
        return true;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final CancellationException I0(@NotNull Throwable th2, String str) {
        CancellationException cancellationException;
        if (th2 instanceof CancellationException) {
            cancellationException = (CancellationException) th2;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            if (str == null) {
                str = N();
            }
            cancellationException = new z1(str, th2, this);
        }
        return cancellationException;
    }

    public void J(@NotNull Throwable th2) {
        I(th2);
    }

    @NotNull
    public final String K0() {
        return v0() + '{' + H0(j0()) + '}';
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String N() {
        return "Job was cancelled";
    }

    public boolean O(@NotNull Throwable th2) {
        if (th2 instanceof CancellationException) {
            return true;
        }
        if (!I(th2) || !d0()) {
            return false;
        }
        return true;
    }

    public final Object U() {
        Object j02 = j0();
        if (!(!(j02 instanceof t1))) {
            throw new IllegalStateException("This job has not completed yet".toString());
        } else if (!(j02 instanceof c0)) {
            return h2.h(j02);
        } else {
            throw ((c0) j02).f43726a;
        }
    }

    @NotNull
    public final e1 V(@NotNull Function1<? super Throwable, Unit> function1) {
        return A(false, true, function1);
    }

    public void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new z1(N(), (Throwable) null, this);
        }
        J(cancellationException);
    }

    public final boolean b() {
        return !(j0() instanceof t1);
    }

    public boolean d0() {
        return true;
    }

    public boolean e0() {
        return false;
    }

    @NotNull
    public final u f0(@NotNull w wVar) {
        return (u) y1.a.d(this, true, false, new v(wVar), 2, (Object) null);
    }

    public <R> R fold(R r10, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return y1.a.b(this, r10, function2);
    }

    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.b<E> bVar) {
        return y1.a.c(this, bVar);
    }

    @NotNull
    public final Sequence<y1> getChildren() {
        return m.b(new e(this, (kotlin.coroutines.d<? super e>) null));
    }

    @NotNull
    public final CoroutineContext.b<?> getKey() {
        return y1.f43843c0;
    }

    public y1 getParent() {
        u i02 = i0();
        if (i02 != null) {
            return i02.getParent();
        }
        return null;
    }

    @NotNull
    public CancellationException h0() {
        Throwable th2;
        Object j02 = j0();
        CancellationException cancellationException = null;
        if (j02 instanceof c) {
            th2 = ((c) j02).e();
        } else if (j02 instanceof c0) {
            th2 = ((c0) j02).f43726a;
        } else if (!(j02 instanceof t1)) {
            th2 = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + j02).toString());
        }
        if (th2 instanceof CancellationException) {
            cancellationException = (CancellationException) th2;
        }
        if (cancellationException != null) {
            return cancellationException;
        }
        return new z1("Parent job is " + H0(j02), th2, this);
    }

    public final u i0() {
        return (u) f43757b.get(this);
    }

    public boolean isActive() {
        Object j02 = j0();
        if (!(j02 instanceof t1) || !((t1) j02).isActive()) {
            return false;
        }
        return true;
    }

    public final boolean isCancelled() {
        Object j02 = j0();
        if ((j02 instanceof c0) || ((j02 instanceof c) && ((c) j02).f())) {
            return true;
        }
        return false;
    }

    public final Object j0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43756a;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof a0)) {
                return obj;
            }
            ((a0) obj).a(this);
        }
    }

    /* access modifiers changed from: protected */
    public boolean k0(@NotNull Throwable th2) {
        return false;
    }

    public void l0(@NotNull Throwable th2) {
        throw th2;
    }

    /* access modifiers changed from: protected */
    public final void m0(y1 y1Var) {
        if (y1Var == null) {
            F0(n2.f43811a);
            return;
        }
        y1Var.start();
        u f02 = y1Var.f0(this);
        F0(f02);
        if (b()) {
            f02.dispose();
            F0(n2.f43811a);
        }
    }

    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.b<?> bVar) {
        return y1.a.e(this, bVar);
    }

    /* access modifiers changed from: protected */
    public boolean n0() {
        return false;
    }

    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
        return y1.a.f(this, coroutineContext);
    }

    public final Object q0(@NotNull kotlin.coroutines.d<? super Unit> dVar) {
        if (!o0()) {
            c2.i(dVar.getContext());
            return Unit.f39065a;
        }
        Object p02 = p0(dVar);
        if (p02 == d.f()) {
            return p02;
        }
        return Unit.f39065a;
    }

    public final boolean s0(Object obj) {
        Object N0;
        do {
            N0 = N0(j0(), obj);
            if (N0 == h2.f43776a) {
                return false;
            }
            if (N0 == h2.f43777b) {
                return true;
            }
        } while (N0 == h2.f43778c);
        C(N0);
        return true;
    }

    public final boolean start() {
        int G0;
        do {
            G0 = G0(j0());
            if (G0 == 0) {
                return false;
            }
        } while (G0 != 1);
        return true;
    }

    public final Object t0(Object obj) {
        Object N0;
        do {
            N0 = N0(j0(), obj);
            if (N0 == h2.f43776a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, Y(obj));
            }
        } while (N0 == h2.f43778c);
        return N0;
    }

    @NotNull
    public String toString() {
        return K0() + '@' + q0.b(this);
    }

    @NotNull
    public String v0() {
        return q0.a(this);
    }

    /* access modifiers changed from: protected */
    public void z0(Throwable th2) {
    }
}
