package v4;

import java.io.IOException;
import java.util.ArrayList;
import l4.k;
import s4.p;
import w4.c;

class j0 {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15849a = c.a.a("nm", "hd", "it");

    static p a(c cVar, k kVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String str = null;
        boolean z10 = false;
        while (cVar.hasNext()) {
            int D = cVar.D(f15849a);
            if (D == 0) {
                str = cVar.nextString();
            } else if (D == 1) {
                z10 = cVar.nextBoolean();
            } else if (D != 2) {
                cVar.skipValue();
            } else {
                cVar.b();
                while (cVar.hasNext()) {
                    s4.c a10 = h.a(cVar, kVar);
                    if (a10 != null) {
                        arrayList.add(a10);
                    }
                }
                cVar.g();
            }
        }
        return new p(str, arrayList, z10);
    }
}
