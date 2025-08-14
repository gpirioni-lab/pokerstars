package sk;

import cl.n;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.g;
import kotlin.coroutines.jvm.internal.a;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t0;
import org.jetbrains.annotations.NotNull;
import sk.t;

final class d<T, R> extends c<T, R> implements kotlin.coroutines.d<R> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private n<? super c<?, ?>, Object, ? super kotlin.coroutines.d<Object>, ? extends Object> f39760a;

    /* renamed from: b  reason: collision with root package name */
    private Object f39761b;

    /* renamed from: c  reason: collision with root package name */
    private kotlin.coroutines.d<Object> f39762c = this;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private Object f39763d = b.f39754a;

    public d(@NotNull n<? super c<T, R>, ? super T, ? super kotlin.coroutines.d<? super R>, ? extends Object> nVar, T t10) {
        super((DefaultConstructorMarker) null);
        this.f39760a = nVar;
        this.f39761b = t10;
    }

    public Object a(T t10, @NotNull kotlin.coroutines.d<? super R> dVar) {
        this.f39762c = dVar;
        this.f39761b = t10;
        Object f10 = d.f();
        if (f10 == d.f()) {
            h.c(dVar);
        }
        return f10;
    }

    public final R c() {
        Object obj;
        while (true) {
            R r10 = this.f39763d;
            kotlin.coroutines.d<Object> dVar = this.f39762c;
            if (dVar == null) {
                u.b(r10);
                return r10;
            } else if (t.d(b.f39754a, r10)) {
                try {
                    n<? super c<?, ?>, Object, ? super kotlin.coroutines.d<Object>, ? extends Object> nVar = this.f39760a;
                    Object obj2 = this.f39761b;
                    if (!(nVar instanceof a)) {
                        obj = c.e(nVar, this, obj2, dVar);
                    } else {
                        obj = ((n) t0.f(nVar, 3)).invoke(this, obj2, dVar);
                    }
                    if (obj != d.f()) {
                        dVar.resumeWith(t.b(obj));
                    }
                } catch (Throwable th2) {
                    t.a aVar = t.f39789b;
                    dVar.resumeWith(t.b(u.a(th2)));
                }
            } else {
                this.f39763d = b.f39754a;
                dVar.resumeWith(r10);
            }
        }
    }

    @NotNull
    public CoroutineContext getContext() {
        return g.f39114a;
    }

    public void resumeWith(@NotNull Object obj) {
        this.f39762c = null;
        this.f39763d = obj;
    }
}
