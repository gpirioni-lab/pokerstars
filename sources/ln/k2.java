package ln;

import org.jetbrains.annotations.NotNull;
import qn.p;

public abstract class k2 extends j0 {
    @NotNull
    public j0 a1(int i10) {
        p.a(i10);
        return this;
    }

    @NotNull
    public abstract k2 b1();

    /* access modifiers changed from: protected */
    public final String c1() {
        k2 k2Var;
        k2 c10 = c1.c();
        if (this == c10) {
            return "Dispatchers.Main";
        }
        try {
            k2Var = c10.b1();
        } catch (UnsupportedOperationException unused) {
            k2Var = null;
        }
        if (this == k2Var) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @NotNull
    public String toString() {
        String c12 = c1();
        if (c12 != null) {
            return c12;
        }
        return q0.a(this) + '@' + q0.b(this);
    }
}
