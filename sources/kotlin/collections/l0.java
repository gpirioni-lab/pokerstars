package kotlin.collections;

import java.util.Map;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

class l0 {
    public static final <K, V> V a(@NotNull Map<K, ? extends V> map, K k10) {
        if (map instanceof j0) {
            return ((j0) map).u(k10);
        }
        V v10 = map.get(k10);
        if (v10 != null || map.containsKey(k10)) {
            return v10;
        }
        throw new NoSuchElementException("Key " + k10 + " is missing in the map.");
    }
}
