package v4;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import l4.k;
import o4.i;
import w4.c;
import y4.a;

class u {

    /* renamed from: a  reason: collision with root package name */
    static c.a f15878a = c.a.a("k");

    static <T> List<a<T>> a(c cVar, k kVar, float f10, n0<T> n0Var, boolean z10) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (cVar.u() == c.b.STRING) {
            kVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        cVar.d();
        while (cVar.hasNext()) {
            if (cVar.D(f15878a) != 0) {
                cVar.skipValue();
            } else if (cVar.u() == c.b.BEGIN_ARRAY) {
                cVar.b();
                if (cVar.u() == c.b.NUMBER) {
                    arrayList.add(t.c(cVar, kVar, f10, n0Var, false, z10));
                } else {
                    while (cVar.hasNext()) {
                        arrayList.add(t.c(cVar, kVar, f10, n0Var, true, z10));
                    }
                }
                cVar.g();
            } else {
                arrayList.add(t.c(cVar, kVar, f10, n0Var, false, z10));
            }
        }
        cVar.m();
        b(arrayList);
        return arrayList;
    }

    public static <T> void b(List<? extends a<T>> list) {
        int i10;
        T t10;
        int size = list.size();
        int i11 = 0;
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            a aVar = (a) list.get(i11);
            i11++;
            a aVar2 = (a) list.get(i11);
            aVar.f16226h = Float.valueOf(aVar2.f16225g);
            if (aVar.f16221c == null && (t10 = aVar2.f16220b) != null) {
                aVar.f16221c = t10;
                if (aVar instanceof i) {
                    ((i) aVar).j();
                }
            }
        }
        a aVar3 = (a) list.get(i10);
        if ((aVar3.f16220b == null || aVar3.f16221c == null) && list.size() > 1) {
            list.remove(aVar3);
        }
    }
}
