package sl;

import org.jetbrains.annotations.NotNull;
import pl.m1;
import pl.n1;

public final class a extends n1 {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f46419c = new a();

    private a() {
        super("package", false);
    }

    public Integer a(@NotNull n1 n1Var) {
        if (this == n1Var) {
            return 0;
        }
        if (m1.f45513a.b(n1Var)) {
            return 1;
        }
        return -1;
    }

    @NotNull
    public String b() {
        return "public/*package*/";
    }

    @NotNull
    public n1 d() {
        return m1.g.f45522c;
    }
}
