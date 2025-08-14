package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.CoroutineContext.Element;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public abstract class b<B extends CoroutineContext.Element, E extends B> implements CoroutineContext.b<E> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Function1<CoroutineContext.Element, E> f39104a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final CoroutineContext.b<?> f39105b;

    public b(@NotNull CoroutineContext.b<B> bVar, @NotNull Function1<? super CoroutineContext.Element, ? extends E> function1) {
        this.f39104a = function1;
        this.f39105b = bVar instanceof b ? ((b) bVar).f39105b : bVar;
    }

    public final boolean a(@NotNull CoroutineContext.b<?> bVar) {
        return bVar == this || this.f39105b == bVar;
    }

    public final E b(@NotNull CoroutineContext.Element element) {
        return (CoroutineContext.Element) this.f39104a.invoke(element);
    }
}
