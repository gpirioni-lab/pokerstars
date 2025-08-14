package vl;

import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.l0;
import wl.b;
import wl.c;

public final class a {
    public static final void a(@NotNull c cVar, @NotNull b bVar, @NotNull e eVar, @NotNull f fVar) {
        wl.a location;
        wl.e eVar2;
        if (cVar != c.a.f46690a && (location = bVar.getLocation()) != null) {
            if (cVar.a()) {
                eVar2 = location.getPosition();
            } else {
                eVar2 = wl.e.f46691c.a();
            }
            c cVar2 = cVar;
            cVar2.b(location.a(), eVar2, pm.e.m(eVar).b(), wl.f.CLASSIFIER, fVar.c());
        }
    }

    public static final void b(@NotNull c cVar, @NotNull b bVar, @NotNull l0 l0Var, @NotNull f fVar) {
        c(cVar, bVar, l0Var.f().b(), fVar.c());
    }

    public static final void c(@NotNull c cVar, @NotNull b bVar, @NotNull String str, @NotNull String str2) {
        wl.a location;
        wl.e eVar;
        if (cVar != c.a.f46690a && (location = bVar.getLocation()) != null) {
            if (cVar.a()) {
                eVar = location.getPosition();
            } else {
                eVar = wl.e.f46691c.a();
            }
            c cVar2 = cVar;
            cVar2.b(location.a(), eVar, str, wl.f.PACKAGE, str2);
        }
    }
}
