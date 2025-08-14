package sk;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

public final class j0<T> implements m<T>, Serializable {

    /* renamed from: a  reason: collision with root package name */
    private Function0<? extends T> f39779a;

    /* renamed from: b  reason: collision with root package name */
    private Object f39780b = g0.f39772a;

    public j0(@NotNull Function0<? extends T> function0) {
        this.f39779a = function0;
    }

    private final Object writeReplace() {
        return new h(getValue());
    }

    public T getValue() {
        if (this.f39780b == g0.f39772a) {
            this.f39780b = this.f39779a.invoke();
            this.f39779a = null;
        }
        return this.f39780b;
    }

    public boolean isInitialized() {
        return this.f39780b != g0.f39772a;
    }

    @NotNull
    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
