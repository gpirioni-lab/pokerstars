package gm;

import im.n;
import km.e;
import km.g;
import lm.a;
import mm.d;
import mm.i;
import org.jetbrains.annotations.NotNull;

public final class c {
    public static final v a(@NotNull n nVar, @NotNull km.c cVar, @NotNull g gVar, boolean z10, boolean z11, boolean z12) {
        a.d dVar = (a.d) e.a(nVar, a.f43633d);
        if (dVar == null) {
            return null;
        }
        if (z10) {
            d.a c10 = i.f44011a.c(nVar, cVar, gVar, z12);
            if (c10 == null) {
                return null;
            }
            return v.f41713b.b(c10);
        } else if (!z11 || !dVar.D()) {
            return null;
        } else {
            return v.f41713b.c(cVar, dVar.y());
        }
    }

    public static /* synthetic */ v b(n nVar, km.c cVar, g gVar, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        return a(nVar, cVar, gVar, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? false : z11, (i10 & 32) != 0 ? true : z12);
    }
}
