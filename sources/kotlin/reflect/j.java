package kotlin.reflect;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.h;
import org.jetbrains.annotations.NotNull;

public interface j<T, V> extends n<T, V>, h<V> {

    public interface a<T, V> extends h.a<V>, Function2<T, V, Unit> {
    }

    @NotNull
    a<T, V> g();
}
