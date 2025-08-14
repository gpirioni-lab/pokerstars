package o4;

import java.util.List;
import x4.d;
import x4.k;
import y4.a;
import y4.c;

public class b extends g<Integer> {
    public b(List<a<Integer>> list) {
        super(list);
    }

    public int p() {
        return q(b(), d());
    }

    public int q(a<Integer> aVar, float f10) {
        if (aVar.f16220b == null || aVar.f16221c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        c<A> cVar = this.f13178e;
        if (cVar != null) {
            Integer num = (Integer) cVar.b(aVar.f16225g, aVar.f16226h.floatValue(), (Integer) aVar.f16220b, (Integer) aVar.f16221c, f10, e(), f());
            if (num != null) {
                return num.intValue();
            }
        }
        return d.c(k.b(f10, 0.0f, 1.0f), ((Integer) aVar.f16220b).intValue(), ((Integer) aVar.f16221c).intValue());
    }

    /* access modifiers changed from: package-private */
    /* renamed from: r */
    public Integer i(a<Integer> aVar, float f10) {
        return Integer.valueOf(q(aVar, f10));
    }
}
