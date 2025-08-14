package nn;

import com.google.common.util.concurrent.r;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import ln.g3;
import org.jetbrains.annotations.NotNull;
import qn.e0;
import qn.h0;
import qn.z;

public final class i<E> extends e0<i<E>> {

    /* renamed from: e  reason: collision with root package name */
    private final b<E> f44196e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final AtomicReferenceArray f44197f = new AtomicReferenceArray(c.f44169b * 2);

    public i(long j10, i<E> iVar, b<E> bVar, int i10) {
        super(j10, iVar, i10);
        this.f44196e = bVar;
    }

    private final void z(int i10, Object obj) {
        this.f44197f.lazySet(i10 * 2, obj);
    }

    public final void A(int i10, Object obj) {
        this.f44197f.set((i10 * 2) + 1, obj);
    }

    public final void B(int i10, E e10) {
        z(i10, e10);
    }

    public int n() {
        return c.f44169b;
    }

    public void o(int i10, Throwable th2, @NotNull CoroutineContext coroutineContext) {
        boolean z10;
        h0 h0Var;
        Function1<E, Unit> function1;
        Function1<E, Unit> function12;
        int i11 = c.f44169b;
        if (i10 >= i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i10 -= i11;
        }
        Object v10 = v(i10);
        while (true) {
            Object w10 = w(i10);
            if ((w10 instanceof g3) || (w10 instanceof v)) {
                if (z10) {
                    h0Var = c.f44177j;
                } else {
                    h0Var = c.f44178k;
                }
                if (r(i10, w10, h0Var)) {
                    s(i10);
                    x(i10, !z10);
                    if (z10 && (function1 = u().f44145b) != null) {
                        z.b(function1, v10, coroutineContext);
                        return;
                    }
                    return;
                }
            } else if (w10 == c.f44177j || w10 == c.f44178k) {
                s(i10);
            } else if (!(w10 == c.f44174g || w10 == c.f44173f)) {
                if (w10 != c.f44176i && w10 != c.f44171d && w10 != c.z()) {
                    throw new IllegalStateException(("unexpected state: " + w10).toString());
                }
                return;
            }
        }
        s(i10);
        if (z10 && (function12 = u().f44145b) != null) {
            z.b(function12, v10, coroutineContext);
        }
    }

    public final boolean r(int i10, Object obj, Object obj2) {
        return r.a(this.f44197f, (i10 * 2) + 1, obj, obj2);
    }

    public final void s(int i10) {
        z(i10, (Object) null);
    }

    public final Object t(int i10, Object obj) {
        return this.f44197f.getAndSet((i10 * 2) + 1, obj);
    }

    @NotNull
    public final b<E> u() {
        return this.f44196e;
    }

    public final E v(int i10) {
        return this.f44197f.get(i10 * 2);
    }

    public final Object w(int i10) {
        return this.f44197f.get((i10 * 2) + 1);
    }

    public final void x(int i10, boolean z10) {
        if (z10) {
            u().T0((this.f45847c * ((long) c.f44169b)) + ((long) i10));
        }
        p();
    }

    public final E y(int i10) {
        E v10 = v(i10);
        s(i10);
        return v10;
    }
}
