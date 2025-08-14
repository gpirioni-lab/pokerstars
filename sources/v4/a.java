package v4;

import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import l4.k;
import r4.b;
import r4.e;
import r4.i;
import r4.m;
import w4.c;
import x4.l;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15822a = c.a.a("k", "x", "y");

    public static e a(c cVar, k kVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (cVar.u() == c.b.BEGIN_ARRAY) {
            cVar.b();
            while (cVar.hasNext()) {
                arrayList.add(z.a(cVar, kVar));
            }
            cVar.g();
            u.b(arrayList);
        } else {
            arrayList.add(new y4.a(s.e(cVar, l.e())));
        }
        return new e(arrayList);
    }

    static m<PointF, PointF> b(c cVar, k kVar) throws IOException {
        cVar.d();
        e eVar = null;
        b bVar = null;
        b bVar2 = null;
        boolean z10 = false;
        while (cVar.u() != c.b.END_OBJECT) {
            int D = cVar.D(f15822a);
            if (D != 0) {
                if (D != 1) {
                    if (D != 2) {
                        cVar.E();
                        cVar.skipValue();
                    } else if (cVar.u() == c.b.STRING) {
                        cVar.skipValue();
                    } else {
                        bVar2 = d.e(cVar, kVar);
                    }
                } else if (cVar.u() == c.b.STRING) {
                    cVar.skipValue();
                } else {
                    bVar = d.e(cVar, kVar);
                }
                z10 = true;
            } else {
                eVar = a(cVar, kVar);
            }
        }
        cVar.m();
        if (z10) {
            kVar.a("Lottie doesn't support expressions.");
        }
        if (eVar != null) {
            return eVar;
        }
        return new i(bVar, bVar2);
    }
}
