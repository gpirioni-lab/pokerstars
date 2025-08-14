package v4;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import androidx.collection.h;
import androidx.core.view.animation.a;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.io.IOException;
import java.lang.ref.WeakReference;
import l4.e;
import w4.c;
import x4.k;
import x4.l;

class t {

    /* renamed from: a  reason: collision with root package name */
    private static final Interpolator f15874a = new LinearInterpolator();

    /* renamed from: b  reason: collision with root package name */
    private static h<WeakReference<Interpolator>> f15875b;

    /* renamed from: c  reason: collision with root package name */
    static c.a f15876c = c.a.a("t", CmcdHeadersFactory.STREAMING_FORMAT_SS, "e", "o", CmcdHeadersFactory.OBJECT_TYPE_INIT_SEGMENT, CmcdHeadersFactory.STREAMING_FORMAT_HLS, "to", "ti");

    /* renamed from: d  reason: collision with root package name */
    static c.a f15877d = c.a.a("x", "y");

    t() {
    }

    @Nullable
    private static WeakReference<Interpolator> a(int i10) {
        WeakReference<Interpolator> f10;
        synchronized (t.class) {
            f10 = g().f(i10);
        }
        return f10;
    }

    private static Interpolator b(PointF pointF, PointF pointF2) {
        WeakReference<Interpolator> weakReference;
        Interpolator interpolator;
        pointF.x = k.b(pointF.x, -1.0f, 1.0f);
        pointF.y = k.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = k.b(pointF2.x, -1.0f, 1.0f);
        float b10 = k.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = b10;
        int i10 = l.i(pointF.x, pointF.y, pointF2.x, b10);
        Interpolator interpolator2 = null;
        if (e.d()) {
            weakReference = null;
        } else {
            weakReference = a(i10);
        }
        if (weakReference != null) {
            interpolator2 = weakReference.get();
        }
        if (weakReference == null || interpolator2 == null) {
            try {
                interpolator = a.a(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e10) {
                if ("The Path cannot loop back on itself.".equals(e10.getMessage())) {
                    interpolator = a.a(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y);
                } else {
                    interpolator = new LinearInterpolator();
                }
            }
            interpolator2 = interpolator;
            if (!e.d()) {
                try {
                    h(i10, new WeakReference(interpolator2));
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        return interpolator2;
    }

    static <T> y4.a<T> c(c cVar, l4.k kVar, float f10, n0<T> n0Var, boolean z10, boolean z11) throws IOException {
        if (z10 && z11) {
            return e(kVar, cVar, f10, n0Var);
        }
        if (z10) {
            return d(kVar, cVar, f10, n0Var);
        }
        return f(cVar, f10, n0Var);
    }

    private static <T> y4.a<T> d(l4.k kVar, c cVar, float f10, n0<T> n0Var) throws IOException {
        Interpolator interpolator;
        T t10;
        Interpolator interpolator2;
        cVar.d();
        PointF pointF = null;
        PointF pointF2 = null;
        T t11 = null;
        T t12 = null;
        PointF pointF3 = null;
        PointF pointF4 = null;
        boolean z10 = false;
        float f11 = 0.0f;
        while (cVar.hasNext()) {
            switch (cVar.D(f15876c)) {
                case 0:
                    f11 = (float) cVar.nextDouble();
                    break;
                case 1:
                    t12 = n0Var.a(cVar, f10);
                    break;
                case 2:
                    t11 = n0Var.a(cVar, f10);
                    break;
                case 3:
                    pointF = s.e(cVar, 1.0f);
                    break;
                case 4:
                    pointF2 = s.e(cVar, 1.0f);
                    break;
                case 5:
                    if (cVar.nextInt() != 1) {
                        z10 = false;
                        break;
                    } else {
                        z10 = true;
                        break;
                    }
                case 6:
                    pointF3 = s.e(cVar, f10);
                    break;
                case 7:
                    pointF4 = s.e(cVar, f10);
                    break;
                default:
                    cVar.skipValue();
                    break;
            }
        }
        cVar.m();
        if (z10) {
            interpolator = f15874a;
            t10 = t12;
        } else {
            if (pointF == null || pointF2 == null) {
                interpolator2 = f15874a;
            } else {
                interpolator2 = b(pointF, pointF2);
            }
            interpolator = interpolator2;
            t10 = t11;
        }
        y4.a aVar = new y4.a(kVar, t12, t10, interpolator, f11, (Float) null);
        aVar.f16233o = pointF3;
        aVar.f16234p = pointF4;
        return aVar;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x017d, code lost:
        r14 = r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static <T> y4.a<T> e(l4.k r21, w4.c r22, float r23, v4.n0<T> r24) throws java.io.IOException {
        /*
            r0 = r22
            r1 = r23
            r2 = r24
            r22.d()
            r3 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
        L_0x0016:
            boolean r17 = r22.hasNext()
            if (r17 == 0) goto L_0x01a8
            w4.c$a r4 = f15876c
            int r4 = r0.D(r4)
            r5 = 1
            switch(r4) {
                case 0: goto L_0x019b;
                case 1: goto L_0x0191;
                case 2: goto L_0x0187;
                case 3: goto L_0x00f3;
                case 4: goto L_0x0044;
                case 5: goto L_0x003a;
                case 6: goto L_0x0035;
                case 7: goto L_0x0030;
                default: goto L_0x0026;
            }
        L_0x0026:
            r19 = r3
            r3 = r14
            r18 = r15
            r22.skipValue()
            goto L_0x01a4
        L_0x0030:
            android.graphics.PointF r3 = v4.s.e(r22, r23)
            goto L_0x0016
        L_0x0035:
            android.graphics.PointF r15 = v4.s.e(r22, r23)
            goto L_0x0016
        L_0x003a:
            int r4 = r22.nextInt()
            if (r4 != r5) goto L_0x0042
            r6 = 1
            goto L_0x0016
        L_0x0042:
            r6 = 0
            goto L_0x0016
        L_0x0044:
            w4.c$b r4 = r22.u()
            w4.c$b r5 = w4.c.b.BEGIN_OBJECT
            if (r4 != r5) goto L_0x00e8
            r22.d()
            r4 = 0
            r5 = 0
            r12 = 0
            r13 = 0
        L_0x0053:
            boolean r18 = r22.hasNext()
            if (r18 == 0) goto L_0x00d2
            r18 = r15
            w4.c$a r15 = f15877d
            int r15 = r0.D(r15)
            if (r15 == 0) goto L_0x00a5
            r19 = r3
            r3 = 1
            if (r15 == r3) goto L_0x0070
            r22.skipValue()
        L_0x006b:
            r15 = r18
            r3 = r19
            goto L_0x0053
        L_0x0070:
            w4.c$b r3 = r22.u()
            w4.c$b r5 = w4.c.b.NUMBER
            if (r3 != r5) goto L_0x0081
            r3 = r14
            double r13 = r22.nextDouble()
            float r13 = (float) r13
            r14 = r3
            r5 = r13
            goto L_0x006b
        L_0x0081:
            r3 = r14
            r22.b()
            double r13 = r22.nextDouble()
            float r13 = (float) r13
            w4.c$b r14 = r22.u()
            if (r14 != r5) goto L_0x0096
            double r14 = r22.nextDouble()
            float r5 = (float) r14
            goto L_0x0097
        L_0x0096:
            r5 = r13
        L_0x0097:
            r22.g()
            r14 = r3
            r15 = r18
            r3 = r19
            r20 = r13
            r13 = r5
            r5 = r20
            goto L_0x0053
        L_0x00a5:
            r19 = r3
            r3 = r14
            w4.c$b r4 = r22.u()
            w4.c$b r12 = w4.c.b.NUMBER
            if (r4 != r12) goto L_0x00b8
            double r14 = r22.nextDouble()
            float r12 = (float) r14
            r14 = r3
            r4 = r12
            goto L_0x006b
        L_0x00b8:
            r22.b()
            double r14 = r22.nextDouble()
            float r4 = (float) r14
            w4.c$b r14 = r22.u()
            if (r14 != r12) goto L_0x00cc
            double r14 = r22.nextDouble()
            float r12 = (float) r14
            goto L_0x00cd
        L_0x00cc:
            r12 = r4
        L_0x00cd:
            r22.g()
            r14 = r3
            goto L_0x006b
        L_0x00d2:
            r19 = r3
            r3 = r14
            r18 = r15
            android.graphics.PointF r14 = new android.graphics.PointF
            r14.<init>(r4, r5)
            android.graphics.PointF r4 = new android.graphics.PointF
            r4.<init>(r12, r13)
            r22.m()
            r13 = r4
            r12 = r14
            goto L_0x017d
        L_0x00e8:
            r19 = r3
            r3 = r14
            r18 = r15
            android.graphics.PointF r8 = v4.s.e(r22, r23)
            goto L_0x01a4
        L_0x00f3:
            r19 = r3
            r3 = r14
            r18 = r15
            w4.c$b r4 = r22.u()
            w4.c$b r5 = w4.c.b.BEGIN_OBJECT
            if (r4 != r5) goto L_0x017f
            r22.d()
            r4 = 0
            r5 = 0
            r9 = 0
            r11 = 0
        L_0x0107:
            boolean r14 = r22.hasNext()
            if (r14 == 0) goto L_0x016c
            w4.c$a r14 = f15877d
            int r14 = r0.D(r14)
            if (r14 == 0) goto L_0x0144
            r15 = 1
            if (r14 == r15) goto L_0x011c
            r22.skipValue()
            goto L_0x0107
        L_0x011c:
            w4.c$b r5 = r22.u()
            w4.c$b r11 = w4.c.b.NUMBER
            if (r5 != r11) goto L_0x012b
            double r14 = r22.nextDouble()
            float r11 = (float) r14
            r5 = r11
            goto L_0x0107
        L_0x012b:
            r22.b()
            double r14 = r22.nextDouble()
            float r5 = (float) r14
            w4.c$b r14 = r22.u()
            if (r14 != r11) goto L_0x013f
            double r14 = r22.nextDouble()
            float r11 = (float) r14
            goto L_0x0140
        L_0x013f:
            r11 = r5
        L_0x0140:
            r22.g()
            goto L_0x0107
        L_0x0144:
            w4.c$b r4 = r22.u()
            w4.c$b r9 = w4.c.b.NUMBER
            if (r4 != r9) goto L_0x0153
            double r14 = r22.nextDouble()
            float r9 = (float) r14
            r4 = r9
            goto L_0x0107
        L_0x0153:
            r22.b()
            double r14 = r22.nextDouble()
            float r4 = (float) r14
            w4.c$b r14 = r22.u()
            if (r14 != r9) goto L_0x0167
            double r14 = r22.nextDouble()
            float r9 = (float) r14
            goto L_0x0168
        L_0x0167:
            r9 = r4
        L_0x0168:
            r22.g()
            goto L_0x0107
        L_0x016c:
            android.graphics.PointF r14 = new android.graphics.PointF
            r14.<init>(r4, r5)
            android.graphics.PointF r4 = new android.graphics.PointF
            r4.<init>(r9, r11)
            r22.m()
            r11 = r4
            r9 = r14
            r15 = r18
        L_0x017d:
            r14 = r3
            goto L_0x01a4
        L_0x017f:
            android.graphics.PointF r7 = v4.s.e(r22, r23)
            r14 = r3
            r15 = r18
            goto L_0x01a4
        L_0x0187:
            r19 = r3
            r3 = r14
            r18 = r15
            java.lang.Object r16 = r2.a(r0, r1)
            goto L_0x01a4
        L_0x0191:
            r19 = r3
            r3 = r14
            r18 = r15
            java.lang.Object r10 = r2.a(r0, r1)
            goto L_0x01a4
        L_0x019b:
            r19 = r3
            r18 = r15
            double r3 = r22.nextDouble()
            float r14 = (float) r3
        L_0x01a4:
            r3 = r19
            goto L_0x0016
        L_0x01a8:
            r19 = r3
            r3 = r14
            r18 = r15
            r22.m()
            if (r6 == 0) goto L_0x01b8
            android.view.animation.Interpolator r0 = f15874a
            r11 = r10
        L_0x01b5:
            r12 = 0
            r13 = 0
            goto L_0x01dc
        L_0x01b8:
            if (r7 == 0) goto L_0x01c1
            if (r8 == 0) goto L_0x01c1
            android.view.animation.Interpolator r0 = b(r7, r8)
            goto L_0x01d9
        L_0x01c1:
            if (r9 == 0) goto L_0x01d7
            if (r11 == 0) goto L_0x01d7
            if (r12 == 0) goto L_0x01d7
            if (r13 == 0) goto L_0x01d7
            android.view.animation.Interpolator r0 = b(r9, r12)
            android.view.animation.Interpolator r1 = b(r11, r13)
            r12 = r0
            r13 = r1
            r11 = r16
            r0 = 0
            goto L_0x01dc
        L_0x01d7:
            android.view.animation.Interpolator r0 = f15874a
        L_0x01d9:
            r11 = r16
            goto L_0x01b5
        L_0x01dc:
            if (r12 == 0) goto L_0x01ed
            if (r13 == 0) goto L_0x01ed
            y4.a r0 = new y4.a
            r15 = 0
            r8 = r0
            r9 = r21
            r14 = r3
            r5 = r18
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            goto L_0x01fb
        L_0x01ed:
            r5 = r18
            y4.a r1 = new y4.a
            r14 = 0
            r8 = r1
            r9 = r21
            r12 = r0
            r13 = r3
            r8.<init>(r9, r10, r11, r12, r13, r14)
            r0 = r1
        L_0x01fb:
            r0.f16233o = r5
            r3 = r19
            r0.f16234p = r3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v4.t.e(l4.k, w4.c, float, v4.n0):y4.a");
    }

    private static <T> y4.a<T> f(c cVar, float f10, n0<T> n0Var) throws IOException {
        return new y4.a<>(n0Var.a(cVar, f10));
    }

    private static h<WeakReference<Interpolator>> g() {
        if (f15875b == null) {
            f15875b = new h<>();
        }
        return f15875b;
    }

    private static void h(int i10, WeakReference<Interpolator> weakReference) {
        synchronized (t.class) {
            f15875b.k(i10, weakReference);
        }
    }
}
