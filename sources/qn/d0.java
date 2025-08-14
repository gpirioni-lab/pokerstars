package qn;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.e;
import kotlin.jvm.functions.Function1;
import ln.a;
import ln.g0;
import org.jetbrains.annotations.NotNull;

public class d0<T> extends a<T> implements e {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final d<T> f45843d;

    public d0(@NotNull CoroutineContext coroutineContext, @NotNull d<? super T> dVar) {
        super(coroutineContext, true, true);
        this.f45843d = dVar;
    }

    /* access modifiers changed from: protected */
    public void C(Object obj) {
        k.c(c.d(this.f45843d), g0.a(obj, this.f45843d), (Function1) null, 2, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void Q0(Object obj) {
        d<T> dVar = this.f45843d;
        dVar.resumeWith(g0.a(obj, dVar));
    }

    public final e getCallerFrame() {
        d<T> dVar = this.f45843d;
        if (dVar instanceof e) {
            return (e) dVar;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public final boolean n0() {
        return true;
    }
}
