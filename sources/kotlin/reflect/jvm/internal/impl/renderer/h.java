package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Set;
import nm.c;
import org.jetbrains.annotations.NotNull;

public final class h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h f42858a = new h();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Set<c> f42859b = t0.i(new c("kotlin.internal.NoInfer"), new c("kotlin.internal.Exact"));

    private h() {
    }

    @NotNull
    public final Set<c> a() {
        return f42859b;
    }
}
