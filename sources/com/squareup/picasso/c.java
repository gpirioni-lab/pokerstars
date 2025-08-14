package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.net.NetworkInfo;
import com.squareup.picasso.s;
import com.squareup.picasso.u;
import com.squareup.picasso.z;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import okio.c0;
import okio.g;
import okio.p;

class c implements Runnable {

    /* renamed from: t  reason: collision with root package name */
    private static final Object f32228t = new Object();

    /* renamed from: u  reason: collision with root package name */
    private static final ThreadLocal<StringBuilder> f32229u = new a();

    /* renamed from: v  reason: collision with root package name */
    private static final AtomicInteger f32230v = new AtomicInteger();

    /* renamed from: w  reason: collision with root package name */
    private static final z f32231w = new b();

    /* renamed from: a  reason: collision with root package name */
    final int f32232a = f32230v.incrementAndGet();

    /* renamed from: b  reason: collision with root package name */
    final u f32233b;

    /* renamed from: c  reason: collision with root package name */
    final i f32234c;

    /* renamed from: d  reason: collision with root package name */
    final d f32235d;

    /* renamed from: e  reason: collision with root package name */
    final b0 f32236e;

    /* renamed from: f  reason: collision with root package name */
    final String f32237f;

    /* renamed from: g  reason: collision with root package name */
    final x f32238g;

    /* renamed from: h  reason: collision with root package name */
    final int f32239h;

    /* renamed from: i  reason: collision with root package name */
    int f32240i;

    /* renamed from: j  reason: collision with root package name */
    final z f32241j;

    /* renamed from: k  reason: collision with root package name */
    a f32242k;

    /* renamed from: l  reason: collision with root package name */
    List<a> f32243l;

    /* renamed from: m  reason: collision with root package name */
    Bitmap f32244m;

    /* renamed from: n  reason: collision with root package name */
    Future<?> f32245n;

    /* renamed from: o  reason: collision with root package name */
    u.e f32246o;

    /* renamed from: p  reason: collision with root package name */
    Exception f32247p;

    /* renamed from: q  reason: collision with root package name */
    int f32248q;

    /* renamed from: r  reason: collision with root package name */
    int f32249r;

    /* renamed from: s  reason: collision with root package name */
    u.f f32250s;

    static class a extends ThreadLocal<StringBuilder> {
        a() {
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public StringBuilder initialValue() {
            return new StringBuilder("Picasso-");
        }
    }

    static class b extends z {
        b() {
        }

        public boolean c(x xVar) {
            return true;
        }

        public z.a f(x xVar, int i10) throws IOException {
            throw new IllegalStateException("Unrecognized type of request: " + xVar);
        }
    }

    /* renamed from: com.squareup.picasso.c$c  reason: collision with other inner class name */
    static class C0494c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f0 f32251a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RuntimeException f32252b;

        C0494c(f0 f0Var, RuntimeException runtimeException) {
            this.f32251a = f0Var;
            this.f32252b = runtimeException;
        }

        public void run() {
            throw new RuntimeException("Transformation " + this.f32251a.a() + " crashed with exception.", this.f32252b);
        }
    }

    static class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ StringBuilder f32253a;

        d(StringBuilder sb2) {
            this.f32253a = sb2;
        }

        public void run() {
            throw new NullPointerException(this.f32253a.toString());
        }
    }

    static class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f0 f32254a;

        e(f0 f0Var) {
            this.f32254a = f0Var;
        }

        public void run() {
            throw new IllegalStateException("Transformation " + this.f32254a.a() + " returned input Bitmap but recycled it.");
        }
    }

    static class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f0 f32255a;

        f(f0 f0Var) {
            this.f32255a = f0Var;
        }

        public void run() {
            throw new IllegalStateException("Transformation " + this.f32255a.a() + " mutated input Bitmap but failed to recycle the original.");
        }
    }

    c(u uVar, i iVar, d dVar, b0 b0Var, a aVar, z zVar) {
        this.f32233b = uVar;
        this.f32234c = iVar;
        this.f32235d = dVar;
        this.f32236e = b0Var;
        this.f32242k = aVar;
        this.f32237f = aVar.d();
        this.f32238g = aVar.i();
        this.f32250s = aVar.h();
        this.f32239h = aVar.e();
        this.f32240i = aVar.f();
        this.f32241j = zVar;
        this.f32249r = zVar.e();
    }

    static Bitmap a(List<f0> list, Bitmap bitmap) {
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            f0 f0Var = list.get(i10);
            try {
                Bitmap b10 = f0Var.b(bitmap);
                if (b10 == null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Transformation ");
                    sb2.append(f0Var.a());
                    sb2.append(" returned null after ");
                    sb2.append(i10);
                    sb2.append(" previous transformation(s).\n\nTransformation list:\n");
                    for (f0 a10 : list) {
                        sb2.append(a10.a());
                        sb2.append(10);
                    }
                    u.f32319p.post(new d(sb2));
                    return null;
                } else if (b10 == bitmap && bitmap.isRecycled()) {
                    u.f32319p.post(new e(f0Var));
                    return null;
                } else if (b10 == bitmap || bitmap.isRecycled()) {
                    i10++;
                    bitmap = b10;
                } else {
                    u.f32319p.post(new f(f0Var));
                    return null;
                }
            } catch (RuntimeException e10) {
                u.f32319p.post(new C0494c(f0Var, e10));
                return null;
            }
        }
        return bitmap;
    }

    private u.f d() {
        boolean z10;
        u.f fVar = u.f.LOW;
        List<a> list = this.f32243l;
        boolean z11 = true;
        if (list == null || list.isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        a aVar = this.f32242k;
        if (aVar == null && !z10) {
            z11 = false;
        }
        if (!z11) {
            return fVar;
        }
        if (aVar != null) {
            fVar = aVar.h();
        }
        if (z10) {
            int size = this.f32243l.size();
            for (int i10 = 0; i10 < size; i10++) {
                u.f h10 = this.f32243l.get(i10).h();
                if (h10.ordinal() > fVar.ordinal()) {
                    fVar = h10;
                }
            }
        }
        return fVar;
    }

    static Bitmap e(c0 c0Var, x xVar) throws IOException {
        g d10 = p.d(c0Var);
        boolean s10 = g0.s(d10);
        boolean z10 = xVar.f32378r;
        BitmapFactory.Options d11 = z.d(xVar);
        boolean g10 = z.g(d11);
        if (!s10) {
            InputStream V0 = d10.V0();
            if (g10) {
                o oVar = new o(V0);
                oVar.a(false);
                long d12 = oVar.d(1024);
                BitmapFactory.decodeStream(oVar, (Rect) null, d11);
                z.b(xVar.f32368h, xVar.f32369i, d11, xVar);
                oVar.b(d12);
                oVar.a(true);
                V0 = oVar;
            }
            Bitmap decodeStream = BitmapFactory.decodeStream(V0, (Rect) null, d11);
            if (decodeStream != null) {
                return decodeStream;
            }
            throw new IOException("Failed to decode stream.");
        }
        byte[] r02 = d10.r0();
        if (g10) {
            BitmapFactory.decodeByteArray(r02, 0, r02.length, d11);
            z.b(xVar.f32368h, xVar.f32369i, d11, xVar);
        }
        return BitmapFactory.decodeByteArray(r02, 0, r02.length, d11);
    }

    static c g(u uVar, i iVar, d dVar, b0 b0Var, a aVar) {
        x i10 = aVar.i();
        List<z> j10 = uVar.j();
        int size = j10.size();
        for (int i11 = 0; i11 < size; i11++) {
            z zVar = j10.get(i11);
            if (zVar.c(i10)) {
                return new c(uVar, iVar, dVar, b0Var, aVar, zVar);
            }
        }
        return new c(uVar, iVar, dVar, b0Var, aVar, f32231w);
    }

    static int l(int i10) {
        switch (i10) {
            case 3:
            case 4:
                return com.plaid.internal.f.SDK_ASSET_HEADER_NOT_LISTED_ERROR_VALUE;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    static int m(int i10) {
        return (i10 == 2 || i10 == 7 || i10 == 4 || i10 == 5) ? -1 : 1;
    }

    private static boolean v(boolean z10, int i10, int i11, int i12, int i13) {
        return !z10 || (i12 != 0 && i10 > i12) || (i13 != 0 && i11 > i13);
    }

    /* JADX WARNING: Removed duplicated region for block: B:87:0x0261  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0265  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static android.graphics.Bitmap y(com.squareup.picasso.x r26, android.graphics.Bitmap r27, int r28) {
        /*
            r0 = r26
            int r1 = r27.getWidth()
            int r2 = r27.getHeight()
            boolean r3 = r0.f32373m
            android.graphics.Matrix r9 = new android.graphics.Matrix
            r9.<init>()
            boolean r4 = r26.e()
            if (r4 != 0) goto L_0x001f
            if (r28 == 0) goto L_0x001a
            goto L_0x001f
        L_0x001a:
            r3 = r1
            r5 = r2
            r0 = r9
            goto L_0x0251
        L_0x001f:
            int r4 = r0.f32368h
            int r6 = r0.f32369i
            float r7 = r0.f32374n
            r8 = 0
            int r8 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r8 == 0) goto L_0x0144
            double r10 = (double) r7
            double r12 = java.lang.Math.toRadians(r10)
            double r12 = java.lang.Math.cos(r12)
            double r10 = java.lang.Math.toRadians(r10)
            double r10 = java.lang.Math.sin(r10)
            boolean r4 = r0.f32377q
            if (r4 == 0) goto L_0x00d5
            float r4 = r0.f32375o
            float r6 = r0.f32376p
            r9.setRotate(r7, r4, r6)
            float r4 = r0.f32375o
            double r6 = (double) r4
            r14 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r14 = r14 - r12
            double r6 = r6 * r14
            float r8 = r0.f32376p
            r16 = r2
            r17 = r3
            double r2 = (double) r8
            double r2 = r2 * r10
            double r6 = r6 + r2
            double r2 = (double) r8
            double r2 = r2 * r14
            double r14 = (double) r4
            double r14 = r14 * r10
            double r2 = r2 - r14
            int r4 = r0.f32368h
            double r14 = (double) r4
            double r14 = r14 * r12
            double r14 = r14 + r6
            r18 = r6
            double r5 = (double) r4
            double r5 = r5 * r10
            double r5 = r5 + r2
            r20 = r9
            double r8 = (double) r4
            double r8 = r8 * r12
            double r7 = r18 + r8
            int r9 = r0.f32369i
            r22 = r1
            double r0 = (double) r9
            double r0 = r0 * r10
            double r7 = r7 - r0
            double r0 = (double) r4
            double r0 = r0 * r10
            double r0 = r0 + r2
            r23 = r5
            double r4 = (double) r9
            double r4 = r4 * r12
            double r0 = r0 + r4
            double r4 = (double) r9
            double r4 = r4 * r10
            double r4 = r18 - r4
            double r9 = (double) r9
            double r9 = r9 * r12
            double r9 = r9 + r2
            r11 = r18
            r18 = r9
            double r9 = java.lang.Math.max(r11, r14)
            double r9 = java.lang.Math.max(r7, r9)
            double r9 = java.lang.Math.max(r4, r9)
            double r11 = java.lang.Math.min(r11, r14)
            double r6 = java.lang.Math.min(r7, r11)
            double r4 = java.lang.Math.min(r4, r6)
            r6 = r23
            double r11 = java.lang.Math.max(r2, r6)
            double r11 = java.lang.Math.max(r0, r11)
            r13 = r18
            double r11 = java.lang.Math.max(r13, r11)
            double r2 = java.lang.Math.min(r2, r6)
            double r0 = java.lang.Math.min(r0, r2)
            double r0 = java.lang.Math.min(r13, r0)
            double r9 = r9 - r4
            double r2 = java.lang.Math.floor(r9)
            int r4 = (int) r2
            double r11 = r11 - r0
            double r0 = java.lang.Math.floor(r11)
            int r6 = (int) r0
            r0 = r20
            goto L_0x014b
        L_0x00d5:
            r22 = r1
            r16 = r2
            r17 = r3
            r0 = r9
            r0.setRotate(r7)
            r1 = r26
            int r2 = r1.f32368h
            double r3 = (double) r2
            double r3 = r3 * r12
            double r5 = (double) r2
            double r5 = r5 * r10
            double r7 = (double) r2
            double r7 = r7 * r12
            int r9 = r1.f32369i
            double r14 = (double) r9
            double r14 = r14 * r10
            double r7 = r7 - r14
            double r14 = (double) r2
            double r14 = r14 * r10
            double r1 = (double) r9
            double r1 = r1 * r12
            double r14 = r14 + r1
            double r1 = (double) r9
            double r1 = r1 * r10
            double r1 = -r1
            double r9 = (double) r9
            double r9 = r9 * r12
            r11 = 0
            r18 = r9
            double r9 = java.lang.Math.max(r11, r3)
            double r9 = java.lang.Math.max(r7, r9)
            double r9 = java.lang.Math.max(r1, r9)
            double r3 = java.lang.Math.min(r11, r3)
            double r3 = java.lang.Math.min(r7, r3)
            double r1 = java.lang.Math.min(r1, r3)
            double r3 = java.lang.Math.max(r11, r5)
            double r3 = java.lang.Math.max(r14, r3)
            r7 = r18
            double r3 = java.lang.Math.max(r7, r3)
            double r5 = java.lang.Math.min(r11, r5)
            double r5 = java.lang.Math.min(r14, r5)
            double r5 = java.lang.Math.min(r7, r5)
            double r9 = r9 - r1
            double r1 = java.lang.Math.floor(r9)
            int r1 = (int) r1
            double r3 = r3 - r5
            double r2 = java.lang.Math.floor(r3)
            int r6 = (int) r2
            r4 = r1
            goto L_0x014b
        L_0x0144:
            r22 = r1
            r16 = r2
            r17 = r3
            r0 = r9
        L_0x014b:
            if (r28 == 0) goto L_0x0171
            int r1 = l(r28)
            int r2 = m(r28)
            if (r1 == 0) goto L_0x0168
            float r3 = (float) r1
            r0.preRotate(r3)
            r3 = 90
            if (r1 == r3) goto L_0x0163
            r3 = 270(0x10e, float:3.78E-43)
            if (r1 != r3) goto L_0x0168
        L_0x0163:
            r25 = r6
            r6 = r4
            r4 = r25
        L_0x0168:
            r1 = 1
            if (r2 == r1) goto L_0x0171
            float r1 = (float) r2
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.postScale(r1, r2)
        L_0x0171:
            r1 = r26
            boolean r2 = r1.f32370j
            if (r2 == 0) goto L_0x0206
            if (r4 == 0) goto L_0x0181
            float r2 = (float) r4
            r3 = r22
            float r5 = (float) r3
            float r2 = r2 / r5
            r5 = r16
            goto L_0x0188
        L_0x0181:
            r3 = r22
            float r2 = (float) r6
            r5 = r16
            float r7 = (float) r5
            float r2 = r2 / r7
        L_0x0188:
            if (r6 == 0) goto L_0x018d
            float r7 = (float) r6
            float r8 = (float) r5
            goto L_0x018f
        L_0x018d:
            float r7 = (float) r4
            float r8 = (float) r3
        L_0x018f:
            float r7 = r7 / r8
            int r8 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r8 <= 0) goto L_0x01bf
            float r8 = (float) r5
            float r7 = r7 / r2
            float r8 = r8 * r7
            double r7 = (double) r8
            double r7 = java.lang.Math.ceil(r7)
            int r7 = (int) r7
            int r1 = r1.f32371k
            r8 = r1 & 48
            r9 = 48
            if (r8 != r9) goto L_0x01a8
            r1 = 0
            goto L_0x01b4
        L_0x01a8:
            r8 = 80
            r1 = r1 & r8
            if (r1 != r8) goto L_0x01b0
            int r1 = r5 - r7
            goto L_0x01b4
        L_0x01b0:
            int r1 = r5 - r7
            int r1 = r1 / 2
        L_0x01b4:
            float r8 = (float) r6
            float r9 = (float) r7
            float r8 = r8 / r9
            r9 = r7
            r10 = r17
            r21 = 0
            r7 = r1
            r1 = r3
            goto L_0x01f7
        L_0x01bf:
            int r8 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r8 >= 0) goto L_0x01ee
            float r8 = (float) r3
            float r2 = r2 / r7
            float r8 = r8 * r2
            double r8 = (double) r8
            double r8 = java.lang.Math.ceil(r8)
            int r2 = (int) r8
            int r1 = r1.f32371k
            r8 = r1 & 3
            r9 = 3
            if (r8 != r9) goto L_0x01d6
            r1 = 0
            goto L_0x01e1
        L_0x01d6:
            r8 = 5
            r1 = r1 & r8
            if (r1 != r8) goto L_0x01dd
            int r1 = r3 - r2
            goto L_0x01e1
        L_0x01dd:
            int r1 = r3 - r2
            int r1 = r1 / 2
        L_0x01e1:
            float r8 = (float) r4
            float r9 = (float) r2
            float r8 = r8 / r9
            r21 = r1
            r1 = r2
            r9 = r5
            r2 = r8
            r10 = r17
            r8 = r7
            r7 = 0
            goto L_0x01f7
        L_0x01ee:
            r1 = r3
            r9 = r5
            r2 = r7
            r8 = r2
            r10 = r17
            r7 = 0
            r21 = 0
        L_0x01f7:
            boolean r3 = v(r10, r3, r5, r4, r6)
            if (r3 == 0) goto L_0x0200
            r0.preScale(r2, r8)
        L_0x0200:
            r6 = r7
            r8 = r9
            r5 = r21
            r7 = r1
            goto L_0x0255
        L_0x0206:
            r5 = r16
            r10 = r17
            r3 = r22
            boolean r1 = r1.f32372l
            if (r1 == 0) goto L_0x0230
            if (r4 == 0) goto L_0x0215
            float r1 = (float) r4
            float r2 = (float) r3
            goto L_0x0217
        L_0x0215:
            float r1 = (float) r6
            float r2 = (float) r5
        L_0x0217:
            float r1 = r1 / r2
            if (r6 == 0) goto L_0x021d
            float r2 = (float) r6
            float r7 = (float) r5
            goto L_0x021f
        L_0x021d:
            float r2 = (float) r4
            float r7 = (float) r3
        L_0x021f:
            float r2 = r2 / r7
            int r7 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r7 >= 0) goto L_0x0225
            goto L_0x0226
        L_0x0225:
            r1 = r2
        L_0x0226:
            boolean r2 = v(r10, r3, r5, r4, r6)
            if (r2 == 0) goto L_0x0251
            r0.preScale(r1, r1)
            goto L_0x0251
        L_0x0230:
            if (r4 != 0) goto L_0x0234
            if (r6 == 0) goto L_0x0251
        L_0x0234:
            if (r4 != r3) goto L_0x0238
            if (r6 == r5) goto L_0x0251
        L_0x0238:
            if (r4 == 0) goto L_0x023d
            float r1 = (float) r4
            float r2 = (float) r3
            goto L_0x023f
        L_0x023d:
            float r1 = (float) r6
            float r2 = (float) r5
        L_0x023f:
            float r1 = r1 / r2
            if (r6 == 0) goto L_0x0245
            float r2 = (float) r6
            float r7 = (float) r5
            goto L_0x0247
        L_0x0245:
            float r2 = (float) r4
            float r7 = (float) r3
        L_0x0247:
            float r2 = r2 / r7
            boolean r4 = v(r10, r3, r5, r4, r6)
            if (r4 == 0) goto L_0x0251
            r0.preScale(r1, r2)
        L_0x0251:
            r7 = r3
            r8 = r5
            r5 = 0
            r6 = 0
        L_0x0255:
            r10 = 1
            r4 = r27
            r9 = r0
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r4, r5, r6, r7, r8, r9, r10)
            r1 = r27
            if (r0 == r1) goto L_0x0265
            r27.recycle()
            goto L_0x0266
        L_0x0265:
            r0 = r1
        L_0x0266:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.picasso.c.y(com.squareup.picasso.x, android.graphics.Bitmap, int):android.graphics.Bitmap");
    }

    static void z(x xVar) {
        String a10 = xVar.a();
        StringBuilder sb2 = f32229u.get();
        sb2.ensureCapacity(a10.length() + 8);
        sb2.replace(8, sb2.length(), a10);
        Thread.currentThread().setName(sb2.toString());
    }

    /* access modifiers changed from: package-private */
    public void b(a aVar) {
        boolean z10 = this.f32233b.f32334n;
        x xVar = aVar.f32194b;
        if (this.f32242k == null) {
            this.f32242k = aVar;
            if (z10) {
                List<a> list = this.f32243l;
                if (list == null || list.isEmpty()) {
                    g0.u("Hunter", "joined", xVar.d(), "to empty hunter");
                } else {
                    g0.u("Hunter", "joined", xVar.d(), g0.l(this, "to "));
                }
            }
        } else {
            if (this.f32243l == null) {
                this.f32243l = new ArrayList(3);
            }
            this.f32243l.add(aVar);
            if (z10) {
                g0.u("Hunter", "joined", xVar.d(), g0.l(this, "to "));
            }
            u.f h10 = aVar.h();
            if (h10.ordinal() > this.f32250s.ordinal()) {
                this.f32250s = h10;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean c() {
        Future<?> future;
        if (this.f32242k != null) {
            return false;
        }
        List<a> list = this.f32243l;
        if ((list == null || list.isEmpty()) && (future = this.f32245n) != null && future.cancel(false)) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void f(a aVar) {
        boolean z10;
        if (this.f32242k == aVar) {
            this.f32242k = null;
            z10 = true;
        } else {
            List<a> list = this.f32243l;
            if (list != null) {
                z10 = list.remove(aVar);
            } else {
                z10 = false;
            }
        }
        if (z10 && aVar.h() == this.f32250s) {
            this.f32250s = d();
        }
        if (this.f32233b.f32334n) {
            g0.u("Hunter", "removed", aVar.f32194b.d(), g0.l(this, "from "));
        }
    }

    /* access modifiers changed from: package-private */
    public a h() {
        return this.f32242k;
    }

    /* access modifiers changed from: package-private */
    public List<a> i() {
        return this.f32243l;
    }

    /* access modifiers changed from: package-private */
    public x j() {
        return this.f32238g;
    }

    /* access modifiers changed from: package-private */
    public Exception k() {
        return this.f32247p;
    }

    /* access modifiers changed from: package-private */
    public String n() {
        return this.f32237f;
    }

    /* access modifiers changed from: package-private */
    public u.e o() {
        return this.f32246o;
    }

    /* access modifiers changed from: package-private */
    public int p() {
        return this.f32239h;
    }

    /* access modifiers changed from: package-private */
    public u q() {
        return this.f32233b;
    }

    /* access modifiers changed from: package-private */
    public u.f r() {
        return this.f32250s;
    }

    public void run() {
        try {
            z(this.f32238g);
            if (this.f32233b.f32334n) {
                g0.t("Hunter", "executing", g0.k(this));
            }
            Bitmap t10 = t();
            this.f32244m = t10;
            if (t10 == null) {
                this.f32234c.e(this);
            } else {
                this.f32234c.d(this);
            }
        } catch (s.b e10) {
            if (!r.isOfflineOnly(e10.f32315b) || e10.f32314a != 504) {
                this.f32247p = e10;
            }
            this.f32234c.e(this);
        } catch (IOException e11) {
            this.f32247p = e11;
            this.f32234c.g(this);
        } catch (OutOfMemoryError e12) {
            StringWriter stringWriter = new StringWriter();
            this.f32236e.a().a(new PrintWriter(stringWriter));
            this.f32247p = new RuntimeException(stringWriter.toString(), e12);
            this.f32234c.e(this);
        } catch (Exception e13) {
            this.f32247p = e13;
            this.f32234c.e(this);
        } catch (Throwable th2) {
            Thread.currentThread().setName("Picasso-Idle");
            throw th2;
        }
        Thread.currentThread().setName("Picasso-Idle");
    }

    /* access modifiers changed from: package-private */
    public Bitmap s() {
        return this.f32244m;
    }

    /* access modifiers changed from: package-private */
    public Bitmap t() throws IOException {
        Bitmap bitmap;
        int i10;
        if (q.shouldReadFromMemoryCache(this.f32239h)) {
            bitmap = this.f32235d.get(this.f32237f);
            if (bitmap != null) {
                this.f32236e.d();
                this.f32246o = u.e.MEMORY;
                if (this.f32233b.f32334n) {
                    g0.u("Hunter", "decoded", this.f32238g.d(), "from cache");
                }
                return bitmap;
            }
        } else {
            bitmap = null;
        }
        if (this.f32249r == 0) {
            i10 = r.OFFLINE.index;
        } else {
            i10 = this.f32240i;
        }
        this.f32240i = i10;
        z.a f10 = this.f32241j.f(this.f32238g, i10);
        if (f10 != null) {
            this.f32246o = f10.c();
            this.f32248q = f10.b();
            bitmap = f10.a();
            if (bitmap == null) {
                c0 d10 = f10.d();
                try {
                    bitmap = e(d10, this.f32238g);
                } finally {
                    try {
                        d10.close();
                    } catch (IOException unused) {
                    }
                }
            }
        }
        if (bitmap != null) {
            if (this.f32233b.f32334n) {
                g0.t("Hunter", "decoded", this.f32238g.d());
            }
            this.f32236e.b(bitmap);
            if (this.f32238g.f() || this.f32248q != 0) {
                synchronized (f32228t) {
                    if (this.f32238g.e() || this.f32248q != 0) {
                        bitmap = y(this.f32238g, bitmap, this.f32248q);
                        if (this.f32233b.f32334n) {
                            g0.t("Hunter", "transformed", this.f32238g.d());
                        }
                    }
                    if (this.f32238g.b()) {
                        bitmap = a(this.f32238g.f32367g, bitmap);
                        if (this.f32233b.f32334n) {
                            g0.u("Hunter", "transformed", this.f32238g.d(), "from custom transformations");
                        }
                    }
                }
                if (bitmap != null) {
                    this.f32236e.c(bitmap);
                }
            }
        }
        return bitmap;
    }

    /* access modifiers changed from: package-private */
    public boolean u() {
        Future<?> future = this.f32245n;
        return future != null && future.isCancelled();
    }

    /* access modifiers changed from: package-private */
    public boolean w(boolean z10, NetworkInfo networkInfo) {
        boolean z11;
        int i10 = this.f32249r;
        if (i10 > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            return false;
        }
        this.f32249r = i10 - 1;
        return this.f32241j.h(z10, networkInfo);
    }

    /* access modifiers changed from: package-private */
    public boolean x() {
        return this.f32241j.i();
    }
}
