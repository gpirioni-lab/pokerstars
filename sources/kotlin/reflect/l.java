package kotlin.reflect;

import org.jetbrains.annotations.NotNull;

public interface l<V> extends c<V> {

    public interface a<V> {
        @NotNull
        l<V> j();
    }

    public interface b<V> extends a<V>, g<V> {
    }

    @NotNull
    b<V> d();
}
