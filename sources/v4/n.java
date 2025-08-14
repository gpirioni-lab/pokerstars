package v4;

import java.io.IOException;
import w4.c;

class n {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15864a = c.a.a("fFamily", "fName", "fStyle", "ascent");

    static q4.c a(c cVar) throws IOException {
        cVar.d();
        String str = null;
        String str2 = null;
        String str3 = null;
        float f10 = 0.0f;
        while (cVar.hasNext()) {
            int D = cVar.D(f15864a);
            if (D == 0) {
                str = cVar.nextString();
            } else if (D == 1) {
                str2 = cVar.nextString();
            } else if (D == 2) {
                str3 = cVar.nextString();
            } else if (D != 3) {
                cVar.E();
                cVar.skipValue();
            } else {
                f10 = (float) cVar.nextDouble();
            }
        }
        cVar.m();
        return new q4.c(str, str2, str3, f10);
    }
}
