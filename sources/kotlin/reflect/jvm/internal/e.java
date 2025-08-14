package kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

final class e<V> extends ClassValue<SoftReference<V>> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Function1<Class<?>, V> f42616a;

    public e(@NotNull Function1<? super Class<?>, ? extends V> function1) {
        this.f42616a = function1;
    }
}
