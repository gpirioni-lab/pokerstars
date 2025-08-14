package ln;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

final class f3 implements CoroutineContext.Element, CoroutineContext.b<f3> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final f3 f43752a = new f3();

    private f3() {
    }

    public <R> R fold(R r10, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return CoroutineContext.Element.a.a(this, r10, function2);
    }

    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.b<E> bVar) {
        return CoroutineContext.Element.a.b(this, bVar);
    }

    @NotNull
    public CoroutineContext.b<?> getKey() {
        return this;
    }

    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.b<?> bVar) {
        return CoroutineContext.Element.a.c(this, bVar);
    }

    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
        return CoroutineContext.Element.a.d(this, coroutineContext);
    }
}
