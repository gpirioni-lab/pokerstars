package we;

import java.util.HashMap;
import org.jetbrains.annotations.NotNull;

public class l<K, V> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<K, V> f28717a = new HashMap<>();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<V, K> f28718b = new HashMap<>();

    public final V a(K k10) {
        return this.f28717a.get(k10);
    }

    public final K b(V v10) {
        return this.f28718b.get(v10);
    }

    public final void c(K k10, V v10) {
        this.f28717a.put(k10, v10);
        this.f28718b.put(v10, k10);
    }
}
