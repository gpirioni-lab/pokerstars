package tk;

import java.util.Collection;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

public final class f<E> extends kotlin.collections.f<E> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d<E, ?> f40044a;

    public f(@NotNull d<E, ?> dVar) {
        this.f40044a = dVar;
    }

    public boolean add(E e10) {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(@NotNull Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    public int b() {
        return this.f40044a.size();
    }

    public void clear() {
        this.f40044a.clear();
    }

    public boolean contains(Object obj) {
        return this.f40044a.containsKey(obj);
    }

    public boolean isEmpty() {
        return this.f40044a.isEmpty();
    }

    @NotNull
    public Iterator<E> iterator() {
        return this.f40044a.F();
    }

    public boolean remove(Object obj) {
        return this.f40044a.M(obj) >= 0;
    }

    public boolean removeAll(@NotNull Collection<? extends Object> collection) {
        this.f40044a.l();
        return super.removeAll(collection);
    }

    public boolean retainAll(@NotNull Collection<? extends Object> collection) {
        this.f40044a.l();
        return super.retainAll(collection);
    }
}
