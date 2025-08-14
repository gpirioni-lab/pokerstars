package qn;

import androidx.concurrent.futures.b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ln.d0;
import ln.g0;
import ln.i1;
import ln.j0;
import ln.o;
import ln.p;
import ln.q0;
import ln.x2;
import ln.z0;
import org.jetbrains.annotations.NotNull;

public final class j<T> extends z0<T> implements e, d<T> {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f45855h = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final j0 f45856d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final d<T> f45857e;

    /* renamed from: f  reason: collision with root package name */
    public Object f45858f = k.f45861a;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final Object f45859g = l0.b(getContext());

    public j(@NotNull j0 j0Var, @NotNull d<? super T> dVar) {
        super(-1);
        this.f45856d = j0Var;
        this.f45857e = dVar;
    }

    private final p<?> q() {
        Object obj = f45855h.get(this);
        if (obj instanceof p) {
            return (p) obj;
        }
        return null;
    }

    public void a(Object obj, @NotNull Throwable th2) {
        if (obj instanceof d0) {
            ((d0) obj).f43738b.invoke(th2);
        }
    }

    @NotNull
    public d<T> d() {
        return this;
    }

    public e getCallerFrame() {
        d<T> dVar = this.f45857e;
        if (dVar instanceof e) {
            return (e) dVar;
        }
        return null;
    }

    @NotNull
    public CoroutineContext getContext() {
        return this.f45857e.getContext();
    }

    public Object l() {
        Object obj = this.f45858f;
        this.f45858f = k.f45861a;
        return obj;
    }

    public final void m() {
        do {
        } while (f45855h.get(this) == k.f45862b);
    }

    public final p<T> n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45855h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f45855h.set(this, k.f45862b);
                return null;
            } else if (obj instanceof p) {
                if (b.a(f45855h, this, obj, k.f45862b)) {
                    return (p) obj;
                }
            } else if (obj != k.f45862b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final void p(@NotNull CoroutineContext coroutineContext, T t10) {
        this.f45858f = t10;
        this.f43848c = 1;
        this.f45856d.Y0(coroutineContext, this);
    }

    public void resumeWith(@NotNull Object obj) {
        CoroutineContext context;
        Object c10;
        CoroutineContext context2 = this.f45857e.getContext();
        Object d10 = g0.d(obj, (Function1) null, 1, (Object) null);
        if (this.f45856d.Z0(context2)) {
            this.f45858f = d10;
            this.f43848c = 0;
            this.f45856d.X0(context2, this);
            return;
        }
        i1 b10 = x2.f43840a.b();
        if (b10.i1()) {
            this.f45858f = d10;
            this.f43848c = 0;
            b10.e1(this);
            return;
        }
        b10.g1(true);
        try {
            context = getContext();
            c10 = l0.c(context, this.f45859g);
            this.f45857e.resumeWith(obj);
            Unit unit = Unit.f39065a;
            l0.a(context, c10);
            do {
            } while (b10.l1());
        } catch (Throwable th2) {
            try {
                k(th2, (Throwable) null);
            } catch (Throwable th3) {
                b10.b1(true);
                throw th3;
            }
        }
        b10.b1(true);
    }

    public final boolean s() {
        return f45855h.get(this) != null;
    }

    public final boolean t(@NotNull Throwable th2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45855h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            h0 h0Var = k.f45862b;
            if (Intrinsics.a(obj, h0Var)) {
                if (b.a(f45855h, this, h0Var, th2)) {
                    return true;
                }
            } else if (obj instanceof Throwable) {
                return true;
            } else {
                if (b.a(f45855h, this, obj, (Object) null)) {
                    return false;
                }
            }
        }
    }

    @NotNull
    public String toString() {
        return "DispatchedContinuation[" + this.f45856d + ", " + q0.c(this.f45857e) + ']';
    }

    public final void u() {
        m();
        p<?> q10 = q();
        if (q10 != null) {
            q10.t();
        }
    }

    public final Throwable v(@NotNull o<?> oVar) {
        h0 h0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45855h;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            h0Var = k.f45862b;
            if (obj != h0Var) {
                if (!(obj instanceof Throwable)) {
                    throw new IllegalStateException(("Inconsistent state " + obj).toString());
                } else if (b.a(f45855h, this, obj, (Object) null)) {
                    return (Throwable) obj;
                } else {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
        } while (!b.a(f45855h, this, h0Var, oVar));
        return null;
    }
}
