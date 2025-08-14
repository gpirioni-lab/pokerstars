package v4;

import java.io.IOException;
import w4.c;
import y4.d;

public class g0 implements n0<d> {

    /* renamed from: a  reason: collision with root package name */
    public static final g0 f15837a = new g0();

    private g0() {
    }

    /* renamed from: b */
    public d a(c cVar, float f10) throws IOException {
        boolean z10;
        if (cVar.u() == c.b.BEGIN_ARRAY) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            cVar.b();
        }
        float nextDouble = (float) cVar.nextDouble();
        float nextDouble2 = (float) cVar.nextDouble();
        while (cVar.hasNext()) {
            cVar.skipValue();
        }
        if (z10) {
            cVar.g();
        }
        return new d((nextDouble / 100.0f) * f10, (nextDouble2 / 100.0f) * f10);
    }
}
