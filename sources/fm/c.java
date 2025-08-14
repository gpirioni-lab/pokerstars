package fm;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import org.jetbrains.annotations.NotNull;

final class c implements g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final nm.c f41515a;

    public c(@NotNull nm.c cVar) {
        this.f41515a = cVar;
    }

    /* renamed from: b */
    public b a(@NotNull nm.c cVar) {
        if (Intrinsics.a(cVar, this.f41515a)) {
            return b.f41514a;
        }
        return null;
    }

    public boolean isEmpty() {
        return false;
    }

    @NotNull
    public Iterator<kotlin.reflect.jvm.internal.impl.descriptors.annotations.c> iterator() {
        return r.j().iterator();
    }

    public boolean p(@NotNull nm.c cVar) {
        return g.b.b(this, cVar);
    }
}
