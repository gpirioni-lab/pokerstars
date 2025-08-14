package v4;

import android.graphics.PointF;
import java.io.IOException;
import w4.c;

public class b0 implements n0<PointF> {

    /* renamed from: a  reason: collision with root package name */
    public static final b0 f15826a = new b0();

    private b0() {
    }

    /* renamed from: b */
    public PointF a(c cVar, float f10) throws IOException {
        c.b u10 = cVar.u();
        if (u10 == c.b.BEGIN_ARRAY) {
            return s.e(cVar, f10);
        }
        if (u10 == c.b.BEGIN_OBJECT) {
            return s.e(cVar, f10);
        }
        if (u10 == c.b.NUMBER) {
            PointF pointF = new PointF(((float) cVar.nextDouble()) * f10, ((float) cVar.nextDouble()) * f10);
            while (cVar.hasNext()) {
                cVar.skipValue();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + u10);
    }
}
