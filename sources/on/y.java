package on;

import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import ln.y1;
import nn.a;
import org.jetbrains.annotations.NotNull;
import pn.p;

final class y<T> implements b0<T>, f, p<T> {

    /* renamed from: a  reason: collision with root package name */
    private final y1 f44645a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ b0<T> f44646b;

    public y(@NotNull b0<? extends T> b0Var, y1 y1Var) {
        this.f44645a = y1Var;
        this.f44646b = b0Var;
    }

    @NotNull
    public List<T> b() {
        return this.f44646b.b();
    }

    public Object collect(@NotNull g<? super T> gVar, @NotNull d<?> dVar) {
        return this.f44646b.collect(gVar, dVar);
    }

    @NotNull
    public f<T> d(@NotNull CoroutineContext coroutineContext, int i10, @NotNull a aVar) {
        return d0.e(this, coroutineContext, i10, aVar);
    }
}
