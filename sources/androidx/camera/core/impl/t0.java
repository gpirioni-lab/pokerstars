package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.u0;

public final /* synthetic */ class t0 {
    public static boolean a(@NonNull u0.c cVar, @NonNull u0.c cVar2) {
        u0.c cVar3 = u0.c.ALWAYS_OVERRIDE;
        if (cVar == cVar3 && cVar2 == cVar3) {
            return true;
        }
        u0.c cVar4 = u0.c.REQUIRED;
        if (cVar == cVar4 && cVar2 == cVar4) {
            return true;
        }
        return false;
    }

    @NonNull
    public static u0 b(@Nullable u0 u0Var, @Nullable u0 u0Var2) {
        a2 a2Var;
        if (u0Var == null && u0Var2 == null) {
            return f2.I();
        }
        if (u0Var2 != null) {
            a2Var = a2.M(u0Var2);
        } else {
            a2Var = a2.L();
        }
        if (u0Var != null) {
            for (u0.a next : u0Var.c()) {
                a2Var.k(next, u0Var.e(next), u0Var.a(next));
            }
        }
        return f2.J(a2Var);
    }
}
