package ln;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import qn.d0;
import qn.k;

public final class y0<T> extends d0<T> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f43842e = AtomicIntegerFieldUpdater.newUpdater(y0.class, "_decision");
    private volatile int _decision;

    public y0(@NotNull CoroutineContext coroutineContext, @NotNull d<? super T> dVar) {
        super(coroutineContext, dVar);
    }

    private final boolean W0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f43842e;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f43842e.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean X0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f43842e;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f43842e.compareAndSet(this, 0, 1));
        return true;
    }

    /* access modifiers changed from: protected */
    public void C(Object obj) {
        Q0(obj);
    }

    /* access modifiers changed from: protected */
    public void Q0(Object obj) {
        if (!W0()) {
            k.c(c.d(this.f45843d), g0.a(obj, this.f45843d), (Function1) null, 2, (Object) null);
        }
    }

    public final Object V0() {
        if (X0()) {
            return d.f();
        }
        Object h10 = h2.h(j0());
        if (!(h10 instanceof c0)) {
            return h10;
        }
        throw ((c0) h10).f43726a;
    }
}
