package wf;

import java.util.HashSet;
import org.jetbrains.annotations.NotNull;

public final class f0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final f0 f40628a = new f0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final HashSet<String> f40629b = new HashSet<>();

    private f0() {
    }

    public final boolean a(@NotNull e0 e0Var) {
        return f40629b.contains(e0Var.getCategory());
    }

    public final void b(@NotNull e0 e0Var) {
        f40629b.add(e0Var.getCategory());
    }

    public final void c(@NotNull e0 e0Var) {
        f40629b.remove(e0Var.getCategory());
    }
}
