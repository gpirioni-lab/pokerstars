package sk;

import java.io.Serializable;
import org.jetbrains.annotations.NotNull;

public final class h<T> implements m<T>, Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final T f39773a;

    public h(T t10) {
        this.f39773a = t10;
    }

    public T getValue() {
        return this.f39773a;
    }

    public boolean isInitialized() {
        return true;
    }

    @NotNull
    public String toString() {
        return String.valueOf(getValue());
    }
}
