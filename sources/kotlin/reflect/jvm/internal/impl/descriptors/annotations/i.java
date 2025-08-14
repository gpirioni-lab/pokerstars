package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import org.jetbrains.annotations.NotNull;

public final class i {
    @NotNull
    public static final g a(@NotNull g gVar, @NotNull g gVar2) {
        if (gVar.isEmpty()) {
            return gVar2;
        }
        if (gVar2.isEmpty()) {
            return gVar;
        }
        return new k(gVar, gVar2);
    }
}
