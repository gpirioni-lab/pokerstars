package kotlin.collections;

import dl.a;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

public final class f0<T> implements Iterable<IndexedValue<? extends T>>, a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Function0<Iterator<T>> f39083a;

    public f0(@NotNull Function0<? extends Iterator<? extends T>> function0) {
        this.f39083a = function0;
    }

    @NotNull
    public Iterator<IndexedValue<T>> iterator() {
        return new g0(this.f39083a.invoke());
    }
}
