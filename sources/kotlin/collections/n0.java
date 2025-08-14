package kotlin.collections;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

class n0 extends m0 {
    @NotNull
    public static <K, V> Map<K, V> i() {
        return c0.f39081a;
    }

    public static <K, V> V j(@NotNull Map<K, ? extends V> map, K k10) {
        return l0.a(map, k10);
    }

    @NotNull
    public static <K, V> HashMap<K, V> k(@NotNull Pair<? extends K, ? extends V>... pairArr) {
        HashMap<K, V> hashMap = new HashMap<>(m0.e(pairArr.length));
        s(hashMap, pairArr);
        return hashMap;
    }

    @NotNull
    public static <K, V> Map<K, V> l(@NotNull Pair<? extends K, ? extends V>... pairArr) {
        return pairArr.length > 0 ? y(pairArr, new LinkedHashMap(m0.e(pairArr.length))) : i();
    }

    @NotNull
    public static <K, V> Map<K, V> m(@NotNull Pair<? extends K, ? extends V>... pairArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(m0.e(pairArr.length));
        s(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    @NotNull
    public static final <K, V> Map<K, V> n(@NotNull Map<K, ? extends V> map) {
        int size = map.size();
        if (size == 0) {
            return i();
        }
        if (size != 1) {
            return map;
        }
        return m0.g(map);
    }

    @NotNull
    public static <K, V> Map<K, V> o(@NotNull Map<? extends K, ? extends V> map, @NotNull Map<? extends K, ? extends V> map2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    @NotNull
    public static <K, V> Map<K, V> p(@NotNull Map<? extends K, ? extends V> map, @NotNull Pair<? extends K, ? extends V> pair) {
        if (map.isEmpty()) {
            return m0.f(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(pair.c(), pair.d());
        return linkedHashMap;
    }

    public static final <K, V> void q(@NotNull Map<? super K, ? super V> map, @NotNull Iterable<? extends Pair<? extends K, ? extends V>> iterable) {
        for (Pair pair : iterable) {
            map.put(pair.a(), pair.b());
        }
    }

    public static final <K, V> void r(@NotNull Map<? super K, ? super V> map, @NotNull Sequence<? extends Pair<? extends K, ? extends V>> sequence) {
        for (Pair pair : sequence) {
            map.put(pair.a(), pair.b());
        }
    }

    public static final <K, V> void s(@NotNull Map<? super K, ? super V> map, @NotNull Pair<? extends K, ? extends V>[] pairArr) {
        for (Pair<? extends K, ? extends V> pair : pairArr) {
            map.put(pair.a(), pair.b());
        }
    }

    @NotNull
    public static <K, V> Map<K, V> t(@NotNull Iterable<? extends Pair<? extends K, ? extends V>> iterable) {
        Object obj;
        if (!(iterable instanceof Collection)) {
            return n(u(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return i();
        }
        if (size != 1) {
            return u(iterable, new LinkedHashMap(m0.e(collection.size())));
        }
        if (iterable instanceof List) {
            obj = ((List) iterable).get(0);
        } else {
            obj = iterable.iterator().next();
        }
        return m0.f((Pair) obj);
    }

    @NotNull
    public static <K, V, M extends Map<? super K, ? super V>> M u(@NotNull Iterable<? extends Pair<? extends K, ? extends V>> iterable, @NotNull M m10) {
        q(m10, iterable);
        return m10;
    }

    @NotNull
    public static <K, V> Map<K, V> v(@NotNull Map<? extends K, ? extends V> map) {
        int size = map.size();
        if (size == 0) {
            return i();
        }
        if (size != 1) {
            return z(map);
        }
        return m0.g(map);
    }

    @NotNull
    public static <K, V, M extends Map<? super K, ? super V>> M w(@NotNull Sequence<? extends Pair<? extends K, ? extends V>> sequence, @NotNull M m10) {
        r(m10, sequence);
        return m10;
    }

    @NotNull
    public static <K, V> Map<K, V> x(@NotNull Pair<? extends K, ? extends V>[] pairArr) {
        int length = pairArr.length;
        if (length == 0) {
            return i();
        }
        if (length != 1) {
            return y(pairArr, new LinkedHashMap(m0.e(pairArr.length)));
        }
        return m0.f(pairArr[0]);
    }

    @NotNull
    public static final <K, V, M extends Map<? super K, ? super V>> M y(@NotNull Pair<? extends K, ? extends V>[] pairArr, @NotNull M m10) {
        s(m10, pairArr);
        return m10;
    }

    @NotNull
    public static <K, V> Map<K, V> z(@NotNull Map<? extends K, ? extends V> map) {
        return new LinkedHashMap(map);
    }
}
