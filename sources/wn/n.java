package wn;

import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.d;
import kotlin.reflect.p;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"wn/o", "wn/p"}, d2 = {}, k = 4, mv = {1, 7, 1})
public final class n {
    public static final c<? extends Object> a(@NotNull d<Object> dVar, @NotNull List<? extends p> list, @NotNull List<? extends c<Object>> list2) {
        return p.d(dVar, list, list2);
    }

    @NotNull
    public static final c<Object> b(@NotNull bo.d dVar, @NotNull Type type) {
        return o.d(dVar, type);
    }

    @NotNull
    public static final c<Object> c(@NotNull bo.d dVar, @NotNull p pVar) {
        return p.e(dVar, pVar);
    }

    @NotNull
    public static final c<Object> d(@NotNull Type type) {
        return o.e(type);
    }

    public static final c<Object> e(@NotNull bo.d dVar, @NotNull Type type) {
        return o.h(dVar, type);
    }

    public static final c<Object> f(@NotNull bo.d dVar, @NotNull p pVar) {
        return p.g(dVar, pVar);
    }

    public static final <T> c<T> g(@NotNull d<T> dVar) {
        return p.h(dVar);
    }

    public static final List<c<Object>> h(@NotNull bo.d dVar, @NotNull List<? extends p> list, boolean z10) {
        return p.i(dVar, list, z10);
    }
}
