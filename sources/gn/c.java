package gn;

import dl.a;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public abstract class c<T> implements Iterable<T>, a {
    private c() {
    }

    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract int b();

    public abstract void c(int i10, @NotNull T t10);

    public abstract T get(int i10);

    public abstract Iterator<T> iterator();
}
