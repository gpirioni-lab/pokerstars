package tk;

import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.d;
import org.jetbrains.annotations.NotNull;

public final class g<V> extends d<V> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d<?, V> f40045a;

    public g(@NotNull d<?, V> dVar) {
        this.f40045a = dVar;
    }

    public boolean add(V v10) {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(@NotNull Collection<? extends V> collection) {
        throw new UnsupportedOperationException();
    }

    public int b() {
        return this.f40045a.size();
    }

    public void clear() {
        this.f40045a.clear();
    }

    public boolean contains(Object obj) {
        return this.f40045a.containsValue(obj);
    }

    public boolean isEmpty() {
        return this.f40045a.isEmpty();
    }

    @NotNull
    public Iterator<V> iterator() {
        return this.f40045a.Q();
    }

    public boolean remove(Object obj) {
        return this.f40045a.O(obj);
    }

    public boolean removeAll(@NotNull Collection<? extends Object> collection) {
        this.f40045a.l();
        return super.removeAll(collection);
    }

    public boolean retainAll(@NotNull Collection<? extends Object> collection) {
        this.f40045a.l();
        return super.retainAll(collection);
    }
}
