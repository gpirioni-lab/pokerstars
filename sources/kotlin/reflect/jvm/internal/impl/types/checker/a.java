package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.checker.f;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.e1;
import org.jetbrains.annotations.NotNull;

public final class a {
    @NotNull
    public static final e1 a(boolean z10, boolean z11, @NotNull b bVar, @NotNull f fVar, @NotNull g gVar) {
        return new e1(z10, z11, true, bVar, fVar, gVar);
    }

    public static /* synthetic */ e1 b(boolean z10, boolean z11, b bVar, f fVar, g gVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            bVar = p.f42970a;
        }
        if ((i10 & 8) != 0) {
            fVar = f.a.f42953a;
        }
        if ((i10 & 16) != 0) {
            gVar = g.a.f42954a;
        }
        return a(z10, z11, bVar, fVar, gVar);
    }
}
