package pl;

import org.jetbrains.annotations.NotNull;

public abstract class n1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f45528a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f45529b;

    protected n1(@NotNull String str, boolean z10) {
        this.f45528a = str;
        this.f45529b = z10;
    }

    public Integer a(@NotNull n1 n1Var) {
        return m1.f45513a.a(this, n1Var);
    }

    @NotNull
    public String b() {
        return this.f45528a;
    }

    public final boolean c() {
        return this.f45529b;
    }

    @NotNull
    public n1 d() {
        return this;
    }

    @NotNull
    public final String toString() {
        return b();
    }
}
