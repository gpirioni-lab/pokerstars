package v4;

import java.io.IOException;
import l4.k;
import r4.h;
import s4.q;
import w4.c;

class k0 {

    /* renamed from: a  reason: collision with root package name */
    static c.a f15857a = c.a.a("nm", "ind", "ks", "hd");

    static q a(c cVar, k kVar) throws IOException {
        int i10 = 0;
        String str = null;
        h hVar = null;
        boolean z10 = false;
        while (cVar.hasNext()) {
            int D = cVar.D(f15857a);
            if (D == 0) {
                str = cVar.nextString();
            } else if (D == 1) {
                i10 = cVar.nextInt();
            } else if (D == 2) {
                hVar = d.k(cVar, kVar);
            } else if (D != 3) {
                cVar.skipValue();
            } else {
                z10 = cVar.nextBoolean();
            }
        }
        return new q(str, i10, hVar, z10);
    }
}
