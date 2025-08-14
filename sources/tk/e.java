package tk;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public final class e<K, V> extends a<Map.Entry<K, V>, K, V> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d<K, V> f40043a;

    public e(@NotNull d<K, V> dVar) {
        this.f40043a = dVar;
    }

    public boolean addAll(@NotNull Collection<? extends Map.Entry<K, V>> collection) {
        throw new UnsupportedOperationException();
    }

    public int b() {
        return this.f40043a.size();
    }

    public void clear() {
        this.f40043a.clear();
    }

    public boolean containsAll(@NotNull Collection<? extends Object> collection) {
        return this.f40043a.n(collection);
    }

    public boolean d(@NotNull Map.Entry<? extends K, ? extends V> entry) {
        return this.f40043a.o(entry);
    }

    public boolean e(@NotNull Map.Entry entry) {
        return this.f40043a.K(entry);
    }

    /* renamed from: f */
    public boolean add(@NotNull Map.Entry<K, V> entry) {
        throw new UnsupportedOperationException();
    }

    public boolean isEmpty() {
        return this.f40043a.isEmpty();
    }

    @NotNull
    public Iterator<Map.Entry<K, V>> iterator() {
        return this.f40043a.t();
    }

    public boolean removeAll(@NotNull Collection<? extends Object> collection) {
        this.f40043a.l();
        return super.removeAll(collection);
    }

    public boolean retainAll(@NotNull Collection<? extends Object> collection) {
        this.f40043a.l();
        return super.retainAll(collection);
    }
}
