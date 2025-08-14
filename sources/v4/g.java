package v4;

import android.graphics.Color;
import java.io.IOException;
import w4.c;

public class g implements n0<Integer> {

    /* renamed from: a  reason: collision with root package name */
    public static final g f15836a = new g();

    private g() {
    }

    /* renamed from: b */
    public Integer a(c cVar, float f10) throws IOException {
        boolean z10;
        double d10;
        if (cVar.u() == c.b.BEGIN_ARRAY) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            cVar.b();
        }
        double nextDouble = cVar.nextDouble();
        double nextDouble2 = cVar.nextDouble();
        double nextDouble3 = cVar.nextDouble();
        if (cVar.u() == c.b.NUMBER) {
            d10 = cVar.nextDouble();
        } else {
            d10 = 1.0d;
        }
        if (z10) {
            cVar.g();
        }
        if (nextDouble <= 1.0d && nextDouble2 <= 1.0d && nextDouble3 <= 1.0d) {
            nextDouble *= 255.0d;
            nextDouble2 *= 255.0d;
            nextDouble3 *= 255.0d;
            if (d10 <= 1.0d) {
                d10 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) d10, (int) nextDouble, (int) nextDouble2, (int) nextDouble3));
    }
}
