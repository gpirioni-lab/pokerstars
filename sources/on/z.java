package on;

import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import ln.y1;
import nn.a;
import org.jetbrains.annotations.NotNull;
import pn.p;

final class z<T> implements l0<T>, f, p<T> {

    /* renamed from: a  reason: collision with root package name */
    private final y1 f44647a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ l0<T> f44648b;

    public z(@NotNull l0<? extends T> l0Var, y1 y1Var) {
        this.f44647a = y1Var;
        this.f44648b = l0Var;
    }

    @NotNull
    public List<T> b() {
        return this.f44648b.b();
    }

    public Object collect(@NotNull g<? super T> gVar, @NotNull d<?> dVar) {
        return this.f44648b.collect(gVar, dVar);
    }

    @NotNull
    public f<T> d(@NotNull CoroutineContext coroutineContext, int i10, @NotNull a aVar) {
        return n0.d(this, coroutineContext, i10, aVar);
    }

    public T getValue() {
        return this.f44648b.getValue();
    }
}
