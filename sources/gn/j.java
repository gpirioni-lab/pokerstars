package gn;

import en.a;
import gn.f;
import kotlin.reflect.jvm.internal.impl.types.g0;
import org.jetbrains.annotations.NotNull;
import pl.j1;
import pl.y;
import tm.c;

final class j implements f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final j f41739a = new j();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f41740b = "second parameter must be of type KProperty<*> or its supertype";

    private j() {
    }

    public String a(@NotNull y yVar) {
        return f.a.a(this, yVar);
    }

    public boolean b(@NotNull y yVar) {
        j1 j1Var = yVar.h().get(1);
        g0 a10 = ml.j.f43885k.a(c.p(j1Var));
        if (a10 != null) {
            return a.r(a10, a.v(j1Var.getType()));
        }
        return false;
    }

    @NotNull
    public String getDescription() {
        return f41740b;
    }
}
