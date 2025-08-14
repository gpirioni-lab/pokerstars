package kotlin.reflect;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;

public interface n<T, V> extends l<V>, Function1<T, V> {

    public interface a<T, V> extends l.b<V>, Function1<T, V> {
    }

    @NotNull
    a<T, V> d();

    V get(T t10);
}
