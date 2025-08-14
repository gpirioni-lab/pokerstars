package androidx.lifecycle;

import ln.c1;
import ln.m0;
import ln.v2;
import ln.y1;
import org.jetbrains.annotations.NotNull;

public final class v0 {
    @NotNull
    public static final m0 a(@NotNull u0 u0Var) {
        m0 m0Var = (m0) u0Var.getTag("androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY");
        if (m0Var != null) {
            return m0Var;
        }
        return (m0) u0Var.setTagIfAbsent("androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY", new d(v2.b((y1) null, 1, (Object) null).plus(c1.c().b1())));
    }
}
