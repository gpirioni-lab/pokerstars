package v4;

import androidx.annotation.Nullable;
import java.io.IOException;
import l4.k;
import s4.a;
import w4.c;

class e {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15831a = c.a.a("ef");

    /* renamed from: b  reason: collision with root package name */
    private static final c.a f15832b = c.a.a("ty", "v");

    @Nullable
    private static a a(c cVar, k kVar) throws IOException {
        cVar.d();
        a aVar = null;
        while (true) {
            boolean z10 = false;
            while (true) {
                if (cVar.hasNext()) {
                    int D = cVar.D(f15832b);
                    if (D != 0) {
                        if (D != 1) {
                            cVar.E();
                            cVar.skipValue();
                        } else if (z10) {
                            aVar = new a(d.e(cVar, kVar));
                        } else {
                            cVar.skipValue();
                        }
                    } else if (cVar.nextInt() == 0) {
                        z10 = true;
                    }
                } else {
                    cVar.m();
                    return aVar;
                }
            }
        }
    }

    @Nullable
    static a b(c cVar, k kVar) throws IOException {
        a aVar = null;
        while (cVar.hasNext()) {
            if (cVar.D(f15831a) != 0) {
                cVar.E();
                cVar.skipValue();
            } else {
                cVar.b();
                while (cVar.hasNext()) {
                    a a10 = a(cVar, kVar);
                    if (a10 != null) {
                        aVar = a10;
                    }
                }
                cVar.g();
            }
        }
        return aVar;
    }
}
