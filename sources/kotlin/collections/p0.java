package kotlin.collections;

import java.util.Map;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

class p0 extends o0 {
    @NotNull
    public static <K, V> Sequence<Map.Entry<K, V>> A(@NotNull Map<? extends K, ? extends V> map) {
        return z.V(map.entrySet());
    }
}
