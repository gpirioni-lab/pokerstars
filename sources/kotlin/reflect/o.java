package kotlin.reflect;

import kotlin.jvm.functions.Function2;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;

public interface o<D, E, V> extends l<V>, Function2<D, E, V> {

    public interface a<D, E, V> extends l.b<V>, Function2<D, E, V> {
    }

    @NotNull
    a<D, E, V> d();

    V get(D d10, E e10);
}
