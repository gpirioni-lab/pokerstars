package v4;

import androidx.annotation.Nullable;
import java.io.IOException;
import l4.k;
import r4.b;
import s4.m;
import w4.c;

public class f0 {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15835a = c.a.a("nm", "r", "hd");

    @Nullable
    static m a(c cVar, k kVar) throws IOException {
        boolean z10 = false;
        String str = null;
        b bVar = null;
        while (cVar.hasNext()) {
            int D = cVar.D(f15835a);
            if (D == 0) {
                str = cVar.nextString();
            } else if (D == 1) {
                bVar = d.f(cVar, kVar, true);
            } else if (D != 2) {
                cVar.skipValue();
            } else {
                z10 = cVar.nextBoolean();
            }
        }
        if (z10) {
            return null;
        }
        return new m(str, bVar);
    }
}
