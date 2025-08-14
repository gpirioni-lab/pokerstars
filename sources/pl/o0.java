package pl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import nm.c;
import org.jetbrains.annotations.NotNull;

public final class o0 {
    public static final void a(@NotNull m0 m0Var, @NotNull c cVar, @NotNull Collection<l0> collection) {
        if (m0Var instanceof p0) {
            ((p0) m0Var).a(cVar, collection);
        } else {
            collection.addAll(m0Var.b(cVar));
        }
    }

    public static final boolean b(@NotNull m0 m0Var, @NotNull c cVar) {
        if (m0Var instanceof p0) {
            return ((p0) m0Var).c(cVar);
        }
        return c(m0Var, cVar).isEmpty();
    }

    @NotNull
    public static final List<l0> c(@NotNull m0 m0Var, @NotNull c cVar) {
        ArrayList arrayList = new ArrayList();
        a(m0Var, cVar, arrayList);
        return arrayList;
    }
}
