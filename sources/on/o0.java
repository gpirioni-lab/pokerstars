package on;

import androidx.concurrent.futures.b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.h;
import ln.p;
import org.jetbrains.annotations.NotNull;
import pn.c;
import pn.d;
import sk.t;

final class o0 extends d<m0<?>> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f44499a = AtomicReferenceFieldUpdater.newUpdater(o0.class, Object.class, "_state");
    private volatile Object _state;

    /* renamed from: d */
    public boolean a(@NotNull m0<?> m0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f44499a;
        if (atomicReferenceFieldUpdater.get(this) != null) {
            return false;
        }
        atomicReferenceFieldUpdater.set(this, n0.f44479a);
        return true;
    }

    public final Object e(@NotNull kotlin.coroutines.d<? super Unit> dVar) {
        p pVar = new p(c.d(dVar), 1);
        pVar.C();
        if (!b.a(f44499a, this, n0.f44479a, pVar)) {
            t.a aVar = t.f39789b;
            pVar.resumeWith(t.b(Unit.f39065a));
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

    @NotNull
    /* renamed from: f */
    public kotlin.coroutines.d<Unit>[] b(@NotNull m0<?> m0Var) {
        f44499a.set(this, (Object) null);
        return c.f45608a;
    }

    public final void g() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f44499a;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null && obj != n0.f44480b) {
                if (obj == n0.f44479a) {
                    if (b.a(f44499a, this, obj, n0.f44480b)) {
                        return;
                    }
                } else if (b.a(f44499a, this, obj, n0.f44479a)) {
                    t.a aVar = t.f39789b;
                    ((p) obj).resumeWith(t.b(Unit.f39065a));
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final boolean h() {
        if (f44499a.getAndSet(this, n0.f44479a) == n0.f44480b) {
            return true;
        }
        return false;
    }
}
