package um;

import am.f;
import bm.h;
import em.d0;
import org.jetbrains.annotations.NotNull;
import pl.e;
import wl.d;
import yl.g;

public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final f f46636a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final g f46637b;

    public c(@NotNull f fVar, @NotNull g gVar) {
        this.f46636a = fVar;
        this.f46637b = gVar;
    }

    @NotNull
    public final f a() {
        return this.f46636a;
    }

    public final e b(@NotNull em.g gVar) {
        h hVar;
        kotlin.reflect.jvm.internal.impl.resolve.scopes.h hVar2;
        pl.h hVar3;
        nm.c f10 = gVar.f();
        if (f10 != null && gVar.J() == d0.SOURCE) {
            return this.f46637b.c(f10);
        }
        em.g l10 = gVar.l();
        if (l10 != null) {
            e b10 = b(l10);
            if (b10 != null) {
                hVar2 = b10.R();
            } else {
                hVar2 = null;
            }
            if (hVar2 != null) {
                hVar3 = hVar2.e(gVar.getName(), d.FROM_JAVA_LOADER);
            } else {
                hVar3 = null;
            }
            if (hVar3 instanceof e) {
                return (e) hVar3;
            }
            return null;
        } else if (f10 == null || (hVar = (h) z.j0(this.f46636a.b(f10.e()))) == null) {
            return null;
        } else {
            return hVar.K0(gVar);
        }
    }
}
