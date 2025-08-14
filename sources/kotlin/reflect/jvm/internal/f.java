package kotlin.reflect.jvm.internal;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

final class f<V> extends a<V> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Function1<Class<?>, V> f42617a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap<Class<?>, V> f42618b = new ConcurrentHashMap<>();

    public f(@NotNull Function1<? super Class<?>, ? extends V> function1) {
        this.f42617a = function1;
    }

    public V a(@NotNull Class<?> cls) {
        ConcurrentHashMap<Class<?>, V> concurrentHashMap = this.f42618b;
        V v10 = concurrentHashMap.get(cls);
        if (v10 != null) {
            return v10;
        }
        V invoke = this.f42617a.invoke(cls);
        V putIfAbsent = concurrentHashMap.putIfAbsent(cls, invoke);
        if (putIfAbsent == null) {
            return invoke;
        }
        return putIfAbsent;
    }
}
