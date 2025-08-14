package o4;

import java.util.List;
import x4.k;
import y4.a;
import y4.c;

public class d extends g<Float> {
    public d(List<a<Float>> list) {
        super(list);
    }

    public float p() {
        return q(b(), d());
    }

    /* access modifiers changed from: package-private */
    public float q(a<Float> aVar, float f10) {
        if (aVar.f16220b == null || aVar.f16221c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        c<A> cVar = this.f13178e;
        if (cVar != null) {
            Float f11 = (Float) cVar.b(aVar.f16225g, aVar.f16226h.floatValue(), (Float) aVar.f16220b, (Float) aVar.f16221c, f10, e(), f());
            if (f11 != null) {
                return f11.floatValue();
            }
        }
        return k.i(aVar.g(), aVar.d(), f10);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: r */
    public Float i(a<Float> aVar, float f10) {
        return Float.valueOf(q(aVar, f10));
    }
}
