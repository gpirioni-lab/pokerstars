package ln;

import androidx.concurrent.futures.b;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import qn.e0;
import qn.h0;
import qn.j;
import sk.i;

public class p<T> extends z0<T> implements o<T>, e, g3 {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f43815f = AtomicIntegerFieldUpdater.newUpdater(p.class, "_decisionAndIndex");
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f43816g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f43817h;
    private volatile int _decisionAndIndex = 536870911;
    private volatile Object _parentHandle;
    private volatile Object _state = d.f43736a;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final d<T> f43818d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final CoroutineContext f43819e;

    static {
        Class<Object> cls = Object.class;
        f43816g = AtomicReferenceFieldUpdater.newUpdater(p.class, cls, "_state");
        f43817h = AtomicReferenceFieldUpdater.newUpdater(p.class, cls, "_parentHandle");
    }

    public p(@NotNull d<? super T> dVar, int i10) {
        super(i10);
        this.f43818d = dVar;
        this.f43819e = dVar.getContext();
    }

    private final String B() {
        Object A = A();
        if (A instanceof o2) {
            return "Active";
        }
        if (A instanceof s) {
            return "Cancelled";
        }
        return "Completed";
    }

    private final e1 D() {
        y1 y1Var = (y1) getContext().get(y1.f43843c0);
        if (y1Var == null) {
            return null;
        }
        e1 d10 = y1.a.d(y1Var, true, false, new t(this), 2, (Object) null);
        b.a(f43817h, this, (Object) null, d10);
        return d10;
    }

    private final void E(Object obj) {
        boolean z10;
        Object obj2 = obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43816g;
        while (true) {
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof d)) {
                if (obj3 instanceof m) {
                    z10 = true;
                } else {
                    z10 = obj3 instanceof e0;
                }
                if (z10) {
                    H(obj2, obj3);
                } else {
                    boolean z11 = obj3 instanceof c0;
                    if (z11) {
                        c0 c0Var = (c0) obj3;
                        if (!c0Var.b()) {
                            H(obj2, obj3);
                        }
                        if (obj3 instanceof s) {
                            Throwable th2 = null;
                            if (!z11) {
                                c0Var = null;
                            }
                            if (c0Var != null) {
                                th2 = c0Var.f43726a;
                            }
                            if (obj2 instanceof m) {
                                n((m) obj2, th2);
                                return;
                            } else {
                                q((e0) obj2, th2);
                                return;
                            }
                        } else {
                            return;
                        }
                    } else if (obj3 instanceof b0) {
                        b0 b0Var = (b0) obj3;
                        if (b0Var.f43718b != null) {
                            H(obj2, obj3);
                        }
                        if (!(obj2 instanceof e0)) {
                            m mVar = (m) obj2;
                            if (b0Var.c()) {
                                n(mVar, b0Var.f43721e);
                                return;
                            }
                            if (b.a(f43816g, this, obj3, b0.b(b0Var, (Object) null, mVar, (Function1) null, (Object) null, (Throwable) null, 29, (Object) null))) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else if (!(obj2 instanceof e0)) {
                        if (b.a(f43816g, this, obj3, new b0(obj3, (m) obj2, (Function1) null, (Object) null, (Throwable) null, 28, (DefaultConstructorMarker) null))) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            } else if (b.a(f43816g, this, obj3, obj2)) {
                return;
            }
        }
    }

    private final boolean F() {
        return a1.c(this.f43848c) && ((j) this.f43818d).s();
    }

    private final m G(Function1<? super Throwable, Unit> function1) {
        return function1 instanceof m ? (m) function1 : new v1(function1);
    }

    private final void H(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    private final void M(Object obj, int i10, Function1<? super Throwable, Unit> function1) {
        Object obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43816g;
        do {
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof o2) {
            } else {
                if (obj2 instanceof s) {
                    s sVar = (s) obj2;
                    if (sVar.c()) {
                        if (function1 != null) {
                            p(function1, sVar.f43726a);
                            return;
                        }
                        return;
                    }
                }
                m(obj);
                throw new i();
            }
        } while (!b.a(f43816g, this, obj2, O((o2) obj2, obj, i10, function1, (Object) null)));
        u();
        v(i10);
    }

    static /* synthetic */ void N(p pVar, Object obj, int i10, Function1 function1, int i11, Object obj2) {
        if (obj2 == null) {
            if ((i11 & 4) != 0) {
                function1 = null;
            }
            pVar.M(obj, i10, function1);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
    }

    private final Object O(o2 o2Var, Object obj, int i10, Function1<? super Throwable, Unit> function1, Object obj2) {
        m mVar;
        if (obj instanceof c0) {
            return obj;
        }
        if (!a1.b(i10) && obj2 == null) {
            return obj;
        }
        if (function1 == null && !(o2Var instanceof m) && obj2 == null) {
            return obj;
        }
        if (o2Var instanceof m) {
            mVar = (m) o2Var;
        } else {
            mVar = null;
        }
        return new b0(obj, mVar, function1, obj2, (Throwable) null, 16, (DefaultConstructorMarker) null);
    }

    private final boolean P() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f43815f;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f43815f.compareAndSet(this, i10, 1073741824 + (536870911 & i10)));
        return true;
    }

    private final h0 Q(Object obj, Object obj2, Function1<? super Throwable, Unit> function1) {
        Object obj3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43816g;
        do {
            obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj3 instanceof o2) {
            } else if (!(obj3 instanceof b0) || obj2 == null || ((b0) obj3).f43720d != obj2) {
                return null;
            } else {
                return q.f43821a;
            }
        } while (!b.a(f43816g, this, obj3, O((o2) obj3, obj, this.f43848c, function1, obj2)));
        u();
        return q.f43821a;
    }

    private final boolean R() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f43815f;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f43815f.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        return true;
    }

    private final Void m(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    private final void q(e0<?> e0Var, Throwable th2) {
        boolean z10;
        int i10 = f43815f.get(this) & 536870911;
        if (i10 != 536870911) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            try {
                e0Var.o(i10, th2, getContext());
            } catch (Throwable th3) {
                CoroutineContext context = getContext();
                l0.a(context, new f0("Exception in invokeOnCancellation handler for " + this, th3));
            }
        } else {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
        }
    }

    private final boolean s(Throwable th2) {
        if (!F()) {
            return false;
        }
        return ((j) this.f43818d).t(th2);
    }

    private final void u() {
        if (!F()) {
            t();
        }
    }

    private final void v(int i10) {
        if (!P()) {
            a1.a(this, i10);
        }
    }

    private final e1 y() {
        return (e1) f43817h.get(this);
    }

    public final Object A() {
        return f43816g.get(this);
    }

    public void C() {
        e1 D = D();
        if (D != null && b()) {
            D.dispose();
            f43817h.set(this, n2.f43811a);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String I() {
        return "CancellableContinuation";
    }

    public final void J(@NotNull Throwable th2) {
        if (!s(th2)) {
            i(th2);
            u();
        }
    }

    public final void K() {
        j jVar;
        Throwable v10;
        d<T> dVar = this.f43818d;
        if (dVar instanceof j) {
            jVar = (j) dVar;
        } else {
            jVar = null;
        }
        if (jVar != null && (v10 = jVar.v(this)) != null) {
            t();
            i(v10);
        }
    }

    public final boolean L() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43816g;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (!(obj instanceof b0) || ((b0) obj).f43720d == null) {
            f43815f.set(this, 536870911);
            atomicReferenceFieldUpdater.set(this, d.f43736a);
            return true;
        }
        t();
        return false;
    }

    public void a(Object obj, @NotNull Throwable th2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43816g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof o2) {
                throw new IllegalStateException("Not completed".toString());
            } else if (!(obj2 instanceof c0)) {
                if (obj2 instanceof b0) {
                    b0 b0Var = (b0) obj2;
                    if (!b0Var.c()) {
                        Throwable th3 = th2;
                        if (b.a(f43816g, this, obj2, b0.b(b0Var, (Object) null, (m) null, (Function1) null, (Object) null, th2, 15, (Object) null))) {
                            b0Var.d(this, th3);
                            return;
                        }
                    } else {
                        throw new IllegalStateException("Must be called at most once".toString());
                    }
                } else {
                    Throwable th4 = th2;
                    if (b.a(f43816g, this, obj2, new b0(obj2, (m) null, (Function1) null, (Object) null, th2, 14, (DefaultConstructorMarker) null))) {
                        return;
                    }
                }
            } else {
                return;
            }
        }
    }

    public boolean b() {
        return !(A() instanceof o2);
    }

    public void c(@NotNull e0<?> e0Var, int i10) {
        int i11;
        boolean z10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f43815f;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) == 536870911) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        E(e0Var);
    }

    @NotNull
    public final d<T> d() {
        return this.f43818d;
    }

    public void e(@NotNull Function1<? super Throwable, Unit> function1) {
        E(G(function1));
    }

    public Object f(@NotNull Throwable th2) {
        return Q(new c0(th2, false, 2, (DefaultConstructorMarker) null), (Object) null, (Function1<? super Throwable, Unit>) null);
    }

    public Throwable g(Object obj) {
        Throwable g10 = super.g(obj);
        if (g10 != null) {
            return g10;
        }
        return null;
    }

    public e getCallerFrame() {
        d<T> dVar = this.f43818d;
        if (dVar instanceof e) {
            return (e) dVar;
        }
        return null;
    }

    @NotNull
    public CoroutineContext getContext() {
        return this.f43819e;
    }

    public void h(T t10, Function1<? super Throwable, Unit> function1) {
        M(t10, this.f43848c, function1);
    }

    public boolean i(Throwable th2) {
        Object obj;
        boolean z10;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43816g;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            z10 = false;
            if (!(obj instanceof o2)) {
                return false;
            }
            if ((obj instanceof m) || (obj instanceof e0)) {
                z10 = true;
            }
        } while (!b.a(f43816g, this, obj, new s(this, th2, z10)));
        o2 o2Var = (o2) obj;
        if (o2Var instanceof m) {
            n((m) obj, th2);
        } else if (o2Var instanceof e0) {
            q((e0) obj, th2);
        }
        u();
        v(this.f43848c);
        return true;
    }

    public <T> T j(Object obj) {
        return obj instanceof b0 ? ((b0) obj).f43717a : obj;
    }

    public Object l() {
        return A();
    }

    public final void n(@NotNull m mVar, Throwable th2) {
        try {
            mVar.i(th2);
        } catch (Throwable th3) {
            CoroutineContext context = getContext();
            l0.a(context, new f0("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    public void o(@NotNull j0 j0Var, T t10) {
        j jVar;
        int i10;
        d<T> dVar = this.f43818d;
        j0 j0Var2 = null;
        if (dVar instanceof j) {
            jVar = (j) dVar;
        } else {
            jVar = null;
        }
        if (jVar != null) {
            j0Var2 = jVar.f45856d;
        }
        if (j0Var2 == j0Var) {
            i10 = 4;
        } else {
            i10 = this.f43848c;
        }
        N(this, t10, i10, (Function1) null, 4, (Object) null);
    }

    public final void p(@NotNull Function1<? super Throwable, Unit> function1, @NotNull Throwable th2) {
        try {
            function1.invoke(th2);
        } catch (Throwable th3) {
            CoroutineContext context = getContext();
            l0.a(context, new f0("Exception in resume onCancellation handler for " + this, th3));
        }
    }

    public Object r(T t10, Object obj, Function1<? super Throwable, Unit> function1) {
        return Q(t10, obj, function1);
    }

    public void resumeWith(@NotNull Object obj) {
        N(this, g0.c(obj, this), this.f43848c, (Function1) null, 4, (Object) null);
    }

    public final void t() {
        e1 y10 = y();
        if (y10 != null) {
            y10.dispose();
            f43817h.set(this, n2.f43811a);
        }
    }

    @NotNull
    public String toString() {
        return I() + '(' + q0.c(this.f43818d) + "){" + B() + "}@" + q0.b(this);
    }

    public void w(@NotNull Object obj) {
        v(this.f43848c);
    }

    @NotNull
    public Throwable x(@NotNull y1 y1Var) {
        return y1Var.D();
    }

    public final Object z() {
        y1 y1Var;
        boolean F = F();
        if (R()) {
            if (y() == null) {
                D();
            }
            if (F) {
                K();
            }
            return d.f();
        }
        if (F) {
            K();
        }
        Object A = A();
        if (A instanceof c0) {
            throw ((c0) A).f43726a;
        } else if (!a1.b(this.f43848c) || (y1Var = (y1) getContext().get(y1.f43843c0)) == null || y1Var.isActive()) {
            return j(A);
        } else {
            CancellationException D = y1Var.D();
            a(A, D);
            throw D;
        }
    }
}
