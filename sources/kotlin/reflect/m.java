package kotlin.reflect;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;

public interface m<V> extends l<V>, Function0<V> {

    public interface a<V> extends l.b<V>, Function0<V> {
    }

    @NotNull
    a<V> d();

    V get();
}
