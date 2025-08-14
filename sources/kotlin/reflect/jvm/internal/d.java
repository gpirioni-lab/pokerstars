package kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

final class d<V> extends a<V> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private volatile e<V> f42614a;

    public d(@NotNull Function1<? super Class<?>, ? extends V> function1) {
        this.f42614a = new e<>(function1);
    }

    public V a(@NotNull Class<?> cls) {
        e<V> eVar = this.f42614a;
        V v10 = ((SoftReference) eVar.get(cls)).get();
        if (v10 != null) {
            return v10;
        }
        eVar.remove(cls);
        V v11 = ((SoftReference) eVar.get(cls)).get();
        if (v11 != null) {
            return v11;
        }
        return eVar.f42616a.invoke(cls);
    }
}
