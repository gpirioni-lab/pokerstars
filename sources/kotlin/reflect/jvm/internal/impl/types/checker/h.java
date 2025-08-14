package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import pl.g0;

public final class h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final g0<o<w>> f42955a = new g0<>("KotlinTypeRefiner");

    @NotNull
    public static final g0<o<w>> a() {
        return f42955a;
    }

    @NotNull
    public static final List<kotlin.reflect.jvm.internal.impl.types.g0> b(@NotNull g gVar, @NotNull Iterable<? extends kotlin.reflect.jvm.internal.impl.types.g0> iterable) {
        ArrayList arrayList = new ArrayList(s.u(iterable, 10));
        for (kotlin.reflect.jvm.internal.impl.types.g0 h10 : iterable) {
            arrayList.add(gVar.h(h10));
        }
        return arrayList;
    }
}
