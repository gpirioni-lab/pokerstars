package kotlin.sequences;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.NotNull;

public final class a<T> implements Sequence<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final AtomicReference<Sequence<T>> f43299a;

    public a(@NotNull Sequence<? extends T> sequence) {
        this.f43299a = new AtomicReference<>(sequence);
    }

    @NotNull
    public Iterator<T> iterator() {
        Sequence andSet = this.f43299a.getAndSet((Object) null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
