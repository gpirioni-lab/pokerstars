package o2;

import kotlin.jvm.internal.DefaultConstructorMarker;
import o2.a;
import org.jetbrains.annotations.NotNull;

public final class d extends a {
    public d() {
        this((a) null, 1, (DefaultConstructorMarker) null);
    }

    public d(@NotNull a aVar) {
        b().putAll(aVar.b());
    }

    public <T> T a(@NotNull a.b<T> bVar) {
        return b().get(bVar);
    }

    public final <T> void c(@NotNull a.b<T> bVar, T t10) {
        b().put(bVar, t10);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? a.C0185a.f13160b : aVar);
    }
}
