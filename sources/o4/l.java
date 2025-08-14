package o4;

import java.util.List;
import x4.k;
import y4.a;
import y4.c;
import y4.d;

public class l extends g<d> {

    /* renamed from: i  reason: collision with root package name */
    private final d f13208i = new d();

    public l(List<a<d>> list) {
        super(list);
    }

    /* renamed from: p */
    public d i(a<d> aVar, float f10) {
        T t10;
        T t11 = aVar.f16220b;
        if (t11 == null || (t10 = aVar.f16221c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        d dVar = (d) t11;
        d dVar2 = (d) t10;
        c<A> cVar = this.f13178e;
        if (cVar != null) {
            d dVar3 = (d) cVar.b(aVar.f16225g, aVar.f16226h.floatValue(), dVar, dVar2, f10, e(), f());
            if (dVar3 != null) {
                return dVar3;
            }
        }
        this.f13208i.d(k.i(dVar.b(), dVar2.b(), f10), k.i(dVar.c(), dVar2.c(), f10));
        return this.f13208i;
    }
}
