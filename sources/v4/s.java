package v4;

import android.graphics.Color;
import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import w4.c;

class s {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15872a = c.a.a("x", "y");

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15873a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                w4.c$b[] r0 = w4.c.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f15873a = r0
                w4.c$b r1 = w4.c.b.NUMBER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15873a     // Catch:{ NoSuchFieldError -> 0x001d }
                w4.c$b r1 = w4.c.b.BEGIN_ARRAY     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15873a     // Catch:{ NoSuchFieldError -> 0x0028 }
                w4.c$b r1 = w4.c.b.BEGIN_OBJECT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: v4.s.a.<clinit>():void");
        }
    }

    private static PointF a(c cVar, float f10) throws IOException {
        cVar.b();
        float nextDouble = (float) cVar.nextDouble();
        float nextDouble2 = (float) cVar.nextDouble();
        while (cVar.u() != c.b.END_ARRAY) {
            cVar.skipValue();
        }
        cVar.g();
        return new PointF(nextDouble * f10, nextDouble2 * f10);
    }

    private static PointF b(c cVar, float f10) throws IOException {
        float nextDouble = (float) cVar.nextDouble();
        float nextDouble2 = (float) cVar.nextDouble();
        while (cVar.hasNext()) {
            cVar.skipValue();
        }
        return new PointF(nextDouble * f10, nextDouble2 * f10);
    }

    private static PointF c(c cVar, float f10) throws IOException {
        cVar.d();
        float f11 = 0.0f;
        float f12 = 0.0f;
        while (cVar.hasNext()) {
            int D = cVar.D(f15872a);
            if (D == 0) {
                f11 = g(cVar);
            } else if (D != 1) {
                cVar.E();
                cVar.skipValue();
            } else {
                f12 = g(cVar);
            }
        }
        cVar.m();
        return new PointF(f11 * f10, f12 * f10);
    }

    static int d(c cVar) throws IOException {
        cVar.b();
        int nextDouble = (int) (cVar.nextDouble() * 255.0d);
        int nextDouble2 = (int) (cVar.nextDouble() * 255.0d);
        int nextDouble3 = (int) (cVar.nextDouble() * 255.0d);
        while (cVar.hasNext()) {
            cVar.skipValue();
        }
        cVar.g();
        return Color.argb(255, nextDouble, nextDouble2, nextDouble3);
    }

    static PointF e(c cVar, float f10) throws IOException {
        int i10 = a.f15873a[cVar.u().ordinal()];
        if (i10 == 1) {
            return b(cVar, f10);
        }
        if (i10 == 2) {
            return a(cVar, f10);
        }
        if (i10 == 3) {
            return c(cVar, f10);
        }
        throw new IllegalArgumentException("Unknown point starts with " + cVar.u());
    }

    static List<PointF> f(c cVar, float f10) throws IOException {
        ArrayList arrayList = new ArrayList();
        cVar.b();
        while (cVar.u() == c.b.BEGIN_ARRAY) {
            cVar.b();
            arrayList.add(e(cVar, f10));
            cVar.g();
        }
        cVar.g();
        return arrayList;
    }

    static float g(c cVar) throws IOException {
        c.b u10 = cVar.u();
        int i10 = a.f15873a[u10.ordinal()];
        if (i10 == 1) {
            return (float) cVar.nextDouble();
        }
        if (i10 == 2) {
            cVar.b();
            float nextDouble = (float) cVar.nextDouble();
            while (cVar.hasNext()) {
                cVar.skipValue();
            }
            cVar.g();
            return nextDouble;
        }
        throw new IllegalArgumentException("Unknown value for token of type " + u10);
    }
}
