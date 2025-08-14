package pn;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

public final class l implements CoroutineContext {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Throwable f45662a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ CoroutineContext f45663b;

    public l(@NotNull Throwable th2, @NotNull CoroutineContext coroutineContext) {
        this.f45662a = th2;
        this.f45663b = coroutineContext;
    }

    public <R> R fold(R r10, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return this.f45663b.fold(r10, function2);
    }

    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.b<E> bVar) {
        return this.f45663b.get(bVar);
    }

    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.b<?> bVar) {
        return this.f45663b.minusKey(bVar);
    }

    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
        return this.f45663b.plus(coroutineContext);
    }
}
