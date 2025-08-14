package tk;

import java.util.Map;
import java.util.Map.Entry;
import kotlin.collections.f;
import org.jetbrains.annotations.NotNull;

public abstract class a<E extends Map.Entry<? extends K, ? extends V>, K, V> extends f<E> {
    public final boolean c(@NotNull E e10) {
        return d(e10);
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        return c((Map.Entry) obj);
    }

    public abstract boolean d(@NotNull Map.Entry<? extends K, ? extends V> entry);

    public /* bridge */ boolean e(Map.Entry<?, ?> entry) {
        return super.remove(entry);
    }

    public final /* bridge */ boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        return e((Map.Entry) obj);
    }
}
