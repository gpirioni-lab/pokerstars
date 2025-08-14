package qn;

import androidx.concurrent.futures.b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import qn.e;

public abstract class e<N extends e<N>> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f45844a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f45845b;
    private volatile Object _next;
    private volatile Object _prev;

    static {
        Class<Object> cls = Object.class;
        Class<e> cls2 = e.class;
        f45844a = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "_next");
        f45845b = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "_prev");
    }

    public e(N n10) {
        this._prev = n10;
    }

    private final N c() {
        N g10 = g();
        while (g10 != null && g10.h()) {
            g10 = (e) f45845b.get(g10);
        }
        return g10;
    }

    private final N d() {
        N e10;
        N e11 = e();
        while (e11.h() && (e10 = e11.e()) != null) {
            e11 = e10;
        }
        return e11;
    }

    /* access modifiers changed from: private */
    public final Object f() {
        return f45844a.get(this);
    }

    public final void b() {
        f45845b.lazySet(this, (Object) null);
    }

    public final N e() {
        N a10 = f();
        if (a10 == d.f45842a) {
            return null;
        }
        return (e) a10;
    }

    public final N g() {
        return (e) f45845b.get(this);
    }

    public abstract boolean h();

    public final boolean i() {
        return e() == null;
    }

    public final boolean j() {
        return b.a(f45844a, this, (Object) null, d.f45842a);
    }

    public final void k() {
        Object obj;
        e eVar;
        if (!i()) {
            while (true) {
                e c10 = c();
                e d10 = d();
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45845b;
                do {
                    obj = atomicReferenceFieldUpdater.get(d10);
                    if (((e) obj) == null) {
                        eVar = null;
                    } else {
                        eVar = c10;
                    }
                } while (!b.a(atomicReferenceFieldUpdater, d10, obj, eVar));
                if (c10 != null) {
                    f45844a.set(c10, d10);
                }
                if ((!d10.h() || d10.i()) && (c10 == null || !c10.h())) {
                    return;
                }
            }
        }
    }

    public final boolean l(@NotNull N n10) {
        return b.a(f45844a, this, (Object) null, n10);
    }
}
