package sl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pl.m1;
import pl.n1;

public final class b extends n1 {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final b f46420c = new b();

    private b() {
        super("protected_and_package", true);
    }

    public Integer a(@NotNull n1 n1Var) {
        int i10;
        if (Intrinsics.a(this, n1Var)) {
            return 0;
        }
        if (n1Var == m1.b.f45517c) {
            return null;
        }
        if (m1.f45513a.b(n1Var)) {
            i10 = 1;
        } else {
            i10 = -1;
        }
        return Integer.valueOf(i10);
    }

    @NotNull
    public String b() {
        return "protected/*protected and package*/";
    }

    @NotNull
    public n1 d() {
        return m1.g.f45522c;
    }
}
