package v4;

import android.graphics.Path;
import java.io.IOException;
import java.util.Collections;
import l4.k;
import r4.a;
import r4.d;
import s4.o;
import w4.c;

class i0 {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15843a = c.a.a("nm", p9.c.f27618a, "o", "fillEnabled", "r", "hd");

    static o a(c cVar, k kVar) throws IOException {
        d dVar;
        Path.FillType fillType;
        d dVar2 = null;
        String str = null;
        a aVar = null;
        int i10 = 1;
        boolean z10 = false;
        boolean z11 = false;
        while (cVar.hasNext()) {
            int D = cVar.D(f15843a);
            if (D == 0) {
                str = cVar.nextString();
            } else if (D == 1) {
                aVar = d.c(cVar, kVar);
            } else if (D == 2) {
                dVar2 = d.h(cVar, kVar);
            } else if (D == 3) {
                z10 = cVar.nextBoolean();
            } else if (D == 4) {
                i10 = cVar.nextInt();
            } else if (D != 5) {
                cVar.E();
                cVar.skipValue();
            } else {
                z11 = cVar.nextBoolean();
            }
        }
        if (dVar2 == null) {
            dVar = new d(Collections.singletonList(new y4.a(100)));
        } else {
            dVar = dVar2;
        }
        if (i10 == 1) {
            fillType = Path.FillType.WINDING;
        } else {
            fillType = Path.FillType.EVEN_ODD;
        }
        return new o(str, z10, fillType, aVar, dVar, z11);
    }
}
