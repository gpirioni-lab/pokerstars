package i0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import i0.b;
import java.util.HashMap;
import java.util.Map;

public class a<K, V> extends b<K, V> {

    /* renamed from: e  reason: collision with root package name */
    private final HashMap<K, b.c<K, V>> f11629e = new HashMap<>();

    /* access modifiers changed from: protected */
    @Nullable
    public b.c<K, V> c(K k10) {
        return this.f11629e.get(k10);
    }

    public boolean contains(K k10) {
        return this.f11629e.containsKey(k10);
    }

    public V g(@NonNull K k10, @NonNull V v10) {
        b.c c10 = c(k10);
        if (c10 != null) {
            return c10.f11635b;
        }
        this.f11629e.put(k10, f(k10, v10));
        return null;
    }

    public V h(@NonNull K k10) {
        V h10 = super.h(k10);
        this.f11629e.remove(k10);
        return h10;
    }

    @Nullable
    public Map.Entry<K, V> i(K k10) {
        if (contains(k10)) {
            return this.f11629e.get(k10).f11637d;
        }
        return null;
    }
}
