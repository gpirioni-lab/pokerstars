package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;

public final class a0 implements h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f39126a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f39127b;

    public a0(@NotNull Class<?> cls, @NotNull String str) {
        this.f39126a = cls;
        this.f39127b = str;
    }

    public boolean equals(Object obj) {
        return (obj instanceof a0) && Intrinsics.a(j(), ((a0) obj).j());
    }

    public int hashCode() {
        return j().hashCode();
    }

    @NotNull
    public Class<?> j() {
        return this.f39126a;
    }

    @NotNull
    public String toString() {
        return j().toString() + " (Kotlin reflection is not available)";
    }
}
