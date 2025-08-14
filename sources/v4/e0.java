package v4;

import java.io.IOException;
import l4.k;
import r4.b;
import s4.l;
import w4.c;

class e0 {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15833a = c.a.a("nm", p9.c.f27618a, "o", "tr", "hd");

    static l a(c cVar, k kVar) throws IOException {
        String str = null;
        b bVar = null;
        b bVar2 = null;
        r4.l lVar = null;
        boolean z10 = false;
        while (cVar.hasNext()) {
            int D = cVar.D(f15833a);
            if (D == 0) {
                str = cVar.nextString();
            } else if (D == 1) {
                bVar = d.f(cVar, kVar, false);
            } else if (D == 2) {
                bVar2 = d.f(cVar, kVar, false);
            } else if (D == 3) {
                lVar = c.g(cVar, kVar);
            } else if (D != 4) {
                cVar.skipValue();
            } else {
                z10 = cVar.nextBoolean();
            }
        }
        return new l(str, bVar, bVar2, lVar, z10);
    }
}
