package ul;

import em.a;
import em.g;
import em.u;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import nm.c;
import nm.f;
import org.jetbrains.annotations.NotNull;

public final class w extends p implements u {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c f46629a;

    public w(@NotNull c cVar) {
        this.f46629a = cVar;
    }

    public boolean C() {
        return false;
    }

    @NotNull
    public Collection<g> E(@NotNull Function1<? super f, Boolean> function1) {
        return r.j();
    }

    public a a(@NotNull c cVar) {
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof w) && Intrinsics.a(f(), ((w) obj).f());
    }

    @NotNull
    public c f() {
        return this.f46629a;
    }

    public int hashCode() {
        return f().hashCode();
    }

    @NotNull
    public String toString() {
        return w.class.getName() + ": " + f();
    }

    @NotNull
    public Collection<u> u() {
        return r.j();
    }

    @NotNull
    public List<a> getAnnotations() {
        return r.j();
    }
}
