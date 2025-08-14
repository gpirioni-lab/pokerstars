package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.a1;
import org.jetbrains.annotations.NotNull;
import pl.m;

public final class c1 {
    @NotNull
    public static final b1 a(@NotNull b1 b1Var, @NotNull g gVar) {
        b1 j10;
        if (k.a(b1Var) == gVar) {
            return b1Var;
        }
        j b10 = k.b(b1Var);
        if (!(b10 == null || (j10 = b1Var.j(b10)) == null)) {
            b1Var = j10;
        }
        if (gVar.iterator().hasNext() || !gVar.isEmpty()) {
            return b1Var.i(new j(gVar));
        }
        return b1Var;
    }

    @NotNull
    public static final b1 b(@NotNull g gVar) {
        return a1.a.a(o.f43109a, gVar, (f1) null, (m) null, 6, (Object) null);
    }
}
