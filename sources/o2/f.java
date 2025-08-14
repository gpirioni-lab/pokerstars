package o2;

import androidx.lifecycle.u0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public final class f<T extends u0> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Class<T> f13164a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function1<a, T> f13165b;

    public f(@NotNull Class<T> cls, @NotNull Function1<? super a, ? extends T> function1) {
        this.f13164a = cls;
        this.f13165b = function1;
    }

    @NotNull
    public final Class<T> a() {
        return this.f13164a;
    }

    @NotNull
    public final Function1<a, T> b() {
        return this.f13165b;
    }
}
