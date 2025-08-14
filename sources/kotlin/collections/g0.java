package kotlin.collections;

import dl.a;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

public final class g0<T> implements Iterator<IndexedValue<? extends T>>, a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Iterator<T> f39086a;

    /* renamed from: b  reason: collision with root package name */
    private int f39087b;

    public g0(@NotNull Iterator<? extends T> it) {
        this.f39086a = it;
    }

    @NotNull
    /* renamed from: b */
    public final IndexedValue<T> next() {
        int i10 = this.f39087b;
        this.f39087b = i10 + 1;
        if (i10 < 0) {
            r.t();
        }
        return new IndexedValue<>(i10, this.f39086a.next());
    }

    public final boolean hasNext() {
        return this.f39086a.hasNext();
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
