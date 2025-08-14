package gn;

import gn.f;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import pl.j1;
import pl.y;
import tm.c;

final class m implements f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final m f41745a = new m();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f41746b = "should not have varargs or parameters with default values";

    private m() {
    }

    public String a(@NotNull y yVar) {
        return f.a.a(this, yVar);
    }

    public boolean b(@NotNull y yVar) {
        boolean z10;
        List<j1> h10 = yVar.h();
        if (!(h10 instanceof Collection) || !h10.isEmpty()) {
            for (j1 j1Var : h10) {
                if (c.c(j1Var) || j1Var.t0() != null) {
                    z10 = false;
                    continue;
                } else {
                    z10 = true;
                    continue;
                }
                if (!z10) {
                    return false;
                }
            }
        }
        return true;
    }

    @NotNull
    public String getDescription() {
        return f41746b;
    }
}
