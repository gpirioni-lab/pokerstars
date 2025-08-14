package ln;

import org.jetbrains.annotations.NotNull;

public abstract class f2 extends e0 implements e1, t1 {

    /* renamed from: d  reason: collision with root package name */
    public g2 f43751d;

    public l2 b() {
        return null;
    }

    public void dispose() {
        w().E0(this);
    }

    public boolean isActive() {
        return true;
    }

    @NotNull
    public String toString() {
        return q0.a(this) + '@' + q0.b(this) + "[job@" + q0.b(w()) + ']';
    }

    @NotNull
    public final g2 w() {
        g2 g2Var = this.f43751d;
        if (g2Var != null) {
            return g2Var;
        }
        return null;
    }

    public final void x(@NotNull g2 g2Var) {
        this.f43751d = g2Var;
    }
}
