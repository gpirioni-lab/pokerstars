package v4;

import java.io.IOException;
import s4.i;
import w4.c;

class y {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15887a = c.a.a("nm", "mm", "hd");

    static i a(c cVar) throws IOException {
        String str = null;
        i.a aVar = null;
        boolean z10 = false;
        while (cVar.hasNext()) {
            int D = cVar.D(f15887a);
            if (D == 0) {
                str = cVar.nextString();
            } else if (D == 1) {
                aVar = i.a.forId(cVar.nextInt());
            } else if (D != 2) {
                cVar.E();
                cVar.skipValue();
            } else {
                z10 = cVar.nextBoolean();
            }
        }
        return new i(str, aVar, z10);
    }
}
