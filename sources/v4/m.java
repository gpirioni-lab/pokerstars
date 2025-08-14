package v4;

import java.io.IOException;
import java.util.ArrayList;
import l4.k;
import q4.d;
import s4.p;
import w4.c;

class m {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15861a = c.a.a("ch", "size", "w", TtmlNode.TAG_STYLE, "fFamily", "data");

    /* renamed from: b  reason: collision with root package name */
    private static final c.a f15862b = c.a.a("shapes");

    static d a(c cVar, k kVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        cVar.d();
        String str = null;
        String str2 = null;
        double d10 = 0.0d;
        double d11 = 0.0d;
        char c10 = 0;
        while (cVar.hasNext()) {
            int D = cVar.D(f15861a);
            if (D == 0) {
                c10 = cVar.nextString().charAt(0);
            } else if (D == 1) {
                d10 = cVar.nextDouble();
            } else if (D == 2) {
                d11 = cVar.nextDouble();
            } else if (D == 3) {
                str = cVar.nextString();
            } else if (D == 4) {
                str2 = cVar.nextString();
            } else if (D != 5) {
                cVar.E();
                cVar.skipValue();
            } else {
                cVar.d();
                while (cVar.hasNext()) {
                    if (cVar.D(f15862b) != 0) {
                        cVar.E();
                        cVar.skipValue();
                    } else {
                        cVar.b();
                        while (cVar.hasNext()) {
                            arrayList.add((p) h.a(cVar, kVar));
                        }
                        cVar.g();
                    }
                }
                cVar.m();
            }
        }
        cVar.m();
        return new d(arrayList, c10, d10, d11, str, str2);
    }
}
