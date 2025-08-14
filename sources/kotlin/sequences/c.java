package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public final class c<T, K> implements Sequence<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Sequence<T> f43303a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function1<T, K> f43304b;

    public c(@NotNull Sequence<? extends T> sequence, @NotNull Function1<? super T, ? extends K> function1) {
        this.f43303a = sequence;
        this.f43304b = function1;
    }

    @NotNull
    public Iterator<T> iterator() {
        return new b(this.f43303a.iterator(), this.f43304b);
    }
}
