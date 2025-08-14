package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.b;
import com.bumptech.glide.request.c;
import com.bumptech.glide.request.d;
import com.bumptech.glide.request.e;
import com.bumptech.glide.request.f;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import k6.h;
import n6.k;
import u5.j;

public class i<TranscodeType> extends com.bumptech.glide.request.a<i<TranscodeType>> {
    protected static final f R = ((f) ((f) ((f) new f().f(j.f15483c)).T(f.LOW)).b0(true));
    private final Context A;
    private final j B;
    private final Class<TranscodeType> C;
    private final b D;
    private final d E;
    @NonNull
    private k<?, ? super TranscodeType> F;
    @Nullable
    private Object G;
    @Nullable
    private List<e<TranscodeType>> H;
    @Nullable
    private i<TranscodeType> I;
    @Nullable
    private i<TranscodeType> K;
    @Nullable
    private Float L;
    private boolean O = true;
    private boolean P;
    private boolean Q;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8881a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f8882b;

        /* JADX WARNING: Can't wrap try/catch for region: R(27:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|34) */
        /* JADX WARNING: Can't wrap try/catch for region: R(29:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|34) */
        /* JADX WARNING: Can't wrap try/catch for region: R(30:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|34) */
        /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0058 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0062 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x006d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0083 */
        static {
            /*
                com.bumptech.glide.f[] r0 = com.bumptech.glide.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f8882b = r0
                r1 = 1
                com.bumptech.glide.f r2 = com.bumptech.glide.f.LOW     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f8882b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.bumptech.glide.f r3 = com.bumptech.glide.f.NORMAL     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f8882b     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.bumptech.glide.f r4 = com.bumptech.glide.f.HIGH     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f8882b     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.bumptech.glide.f r5 = com.bumptech.glide.f.IMMEDIATE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                android.widget.ImageView$ScaleType[] r4 = android.widget.ImageView.ScaleType.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f8881a = r4
                android.widget.ImageView$ScaleType r5 = android.widget.ImageView.ScaleType.CENTER_CROP     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                int[] r1 = f8881a     // Catch:{ NoSuchFieldError -> 0x004e }
                android.widget.ImageView$ScaleType r4 = android.widget.ImageView.ScaleType.CENTER_INSIDE     // Catch:{ NoSuchFieldError -> 0x004e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r1[r4] = r0     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r0 = f8881a     // Catch:{ NoSuchFieldError -> 0x0058 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_CENTER     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                int[] r0 = f8881a     // Catch:{ NoSuchFieldError -> 0x0062 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_START     // Catch:{ NoSuchFieldError -> 0x0062 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0062 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0062 }
            L_0x0062:
                int[] r0 = f8881a     // Catch:{ NoSuchFieldError -> 0x006d }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_END     // Catch:{ NoSuchFieldError -> 0x006d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006d }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006d }
            L_0x006d:
                int[] r0 = f8881a     // Catch:{ NoSuchFieldError -> 0x0078 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_XY     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f8881a     // Catch:{ NoSuchFieldError -> 0x0083 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.CENTER     // Catch:{ NoSuchFieldError -> 0x0083 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0083 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0083 }
            L_0x0083:
                int[] r0 = f8881a     // Catch:{ NoSuchFieldError -> 0x008f }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.MATRIX     // Catch:{ NoSuchFieldError -> 0x008f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x008f }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x008f }
            L_0x008f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.i.a.<clinit>():void");
        }
    }

    @SuppressLint({"CheckResult"})
    protected i(@NonNull b bVar, j jVar, Class<TranscodeType> cls, Context context) {
        this.D = bVar;
        this.B = jVar;
        this.C = cls;
        this.A = context;
        this.F = jVar.n(cls);
        this.E = bVar.i();
        p0(jVar.l());
        a(jVar.m());
    }

    private c k0(h<TranscodeType> hVar, @Nullable e<TranscodeType> eVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        return l0(new Object(), hVar, eVar, (d) null, this.F, aVar.v(), aVar.s(), aVar.r(), aVar, executor);
    }

    private c l0(Object obj, h<TranscodeType> hVar, @Nullable e<TranscodeType> eVar, @Nullable d dVar, k<?, ? super TranscodeType> kVar, f fVar, int i10, int i11, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        b bVar;
        b bVar2;
        if (this.K != null) {
            bVar2 = new b(obj, dVar);
            bVar = bVar2;
        } else {
            Object obj2 = obj;
            bVar = null;
            bVar2 = dVar;
        }
        c m02 = m0(obj, hVar, eVar, bVar2, kVar, fVar, i10, i11, aVar, executor);
        if (bVar == null) {
            return m02;
        }
        int s10 = this.K.s();
        int r10 = this.K.r();
        if (k.r(i10, i11) && !this.K.L()) {
            s10 = aVar.s();
            r10 = aVar.r();
        }
        i<TranscodeType> iVar = this.K;
        b bVar3 = bVar;
        bVar3.p(m02, iVar.l0(obj, hVar, eVar, bVar3, iVar.F, iVar.v(), s10, r10, this.K, executor));
        return bVar3;
    }

    /* JADX WARNING: type inference failed for: r27v0, types: [com.bumptech.glide.request.a, com.bumptech.glide.request.a<?>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.bumptech.glide.request.c m0(java.lang.Object r19, k6.h<TranscodeType> r20, com.bumptech.glide.request.e<TranscodeType> r21, @androidx.annotation.Nullable com.bumptech.glide.request.d r22, com.bumptech.glide.k<?, ? super TranscodeType> r23, com.bumptech.glide.f r24, int r25, int r26, com.bumptech.glide.request.a<?> r27, java.util.concurrent.Executor r28) {
        /*
            r18 = this;
            r11 = r18
            r12 = r19
            r5 = r22
            r13 = r24
            com.bumptech.glide.i<TranscodeType> r0 = r11.I
            if (r0 == 0) goto L_0x0094
            boolean r1 = r11.Q
            if (r1 != 0) goto L_0x008c
            com.bumptech.glide.k<?, ? super TranscodeType> r1 = r0.F
            boolean r2 = r0.O
            if (r2 == 0) goto L_0x0019
            r14 = r23
            goto L_0x001a
        L_0x0019:
            r14 = r1
        L_0x001a:
            boolean r0 = r0.E()
            if (r0 == 0) goto L_0x0027
            com.bumptech.glide.i<TranscodeType> r0 = r11.I
            com.bumptech.glide.f r0 = r0.v()
            goto L_0x002b
        L_0x0027:
            com.bumptech.glide.f r0 = r11.o0(r13)
        L_0x002b:
            r15 = r0
            com.bumptech.glide.i<TranscodeType> r0 = r11.I
            int r0 = r0.s()
            com.bumptech.glide.i<TranscodeType> r1 = r11.I
            int r1 = r1.r()
            boolean r2 = n6.k.r(r25, r26)
            if (r2 == 0) goto L_0x004e
            com.bumptech.glide.i<TranscodeType> r2 = r11.I
            boolean r2 = r2.L()
            if (r2 != 0) goto L_0x004e
            int r0 = r27.s()
            int r1 = r27.r()
        L_0x004e:
            r16 = r0
            r17 = r1
            com.bumptech.glide.request.i r10 = new com.bumptech.glide.request.i
            r10.<init>(r12, r5)
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r27
            r5 = r10
            r6 = r23
            r7 = r24
            r8 = r25
            r9 = r26
            r13 = r10
            r10 = r28
            com.bumptech.glide.request.c r10 = r0.z0(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0 = 1
            r11.Q = r0
            com.bumptech.glide.i<TranscodeType> r9 = r11.I
            r0 = r9
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r12 = r10
            r10 = r28
            com.bumptech.glide.request.c r0 = r0.l0(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r1 = 0
            r11.Q = r1
            r13.p(r12, r0)
            return r13
        L_0x008c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()"
            r0.<init>(r1)
            throw r0
        L_0x0094:
            java.lang.Float r0 = r11.L
            if (r0 == 0) goto L_0x00d4
            com.bumptech.glide.request.i r14 = new com.bumptech.glide.request.i
            r14.<init>(r12, r5)
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r27
            r5 = r14
            r6 = r23
            r7 = r24
            r8 = r25
            r9 = r26
            r10 = r28
            com.bumptech.glide.request.c r15 = r0.z0(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            com.bumptech.glide.request.a r0 = r27.clone()
            java.lang.Float r1 = r11.L
            float r1 = r1.floatValue()
            com.bumptech.glide.request.a r4 = r0.a0(r1)
            com.bumptech.glide.f r7 = r11.o0(r13)
            r0 = r18
            r1 = r19
            com.bumptech.glide.request.c r0 = r0.z0(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r14.p(r15, r0)
            return r14
        L_0x00d4:
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r27
            r5 = r22
            r6 = r23
            r7 = r24
            r8 = r25
            r9 = r26
            r10 = r28
            com.bumptech.glide.request.c r0 = r0.z0(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.i.m0(java.lang.Object, k6.h, com.bumptech.glide.request.e, com.bumptech.glide.request.d, com.bumptech.glide.k, com.bumptech.glide.f, int, int, com.bumptech.glide.request.a, java.util.concurrent.Executor):com.bumptech.glide.request.c");
    }

    @NonNull
    private f o0(@NonNull f fVar) {
        int i10 = a.f8882b[fVar.ordinal()];
        if (i10 == 1) {
            return f.NORMAL;
        }
        if (i10 == 2) {
            return f.HIGH;
        }
        if (i10 == 3 || i10 == 4) {
            return f.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + v());
    }

    @SuppressLint({"CheckResult"})
    private void p0(List<e<Object>> list) {
        for (e<Object> i02 : list) {
            i0(i02);
        }
    }

    private <Y extends h<TranscodeType>> Y r0(@NonNull Y y10, @Nullable e<TranscodeType> eVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        n6.j.d(y10);
        if (this.P) {
            c k02 = k0(y10, eVar, aVar, executor);
            c request = y10.getRequest();
            if (!k02.g(request) || u0(aVar, request)) {
                this.B.k(y10);
                y10.e(k02);
                this.B.u(y10, k02);
                return y10;
            }
            if (!((c) n6.j.d(request)).isRunning()) {
                request.h();
            }
            return y10;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    private boolean u0(com.bumptech.glide.request.a<?> aVar, c cVar) {
        return !aVar.D() && cVar.f();
    }

    @NonNull
    private i<TranscodeType> y0(@Nullable Object obj) {
        this.G = obj;
        this.P = true;
        return this;
    }

    private c z0(Object obj, h<TranscodeType> hVar, e<TranscodeType> eVar, com.bumptech.glide.request.a<?> aVar, d dVar, k<?, ? super TranscodeType> kVar, f fVar, int i10, int i11, Executor executor) {
        Context context = this.A;
        d dVar2 = this.E;
        return com.bumptech.glide.request.h.w(context, dVar2, obj, this.G, this.C, aVar, i10, i11, fVar, hVar, eVar, this.H, dVar, dVar2.f(), kVar.b(), executor);
    }

    @NonNull
    public i<TranscodeType> i0(@Nullable e<TranscodeType> eVar) {
        if (eVar != null) {
            if (this.H == null) {
                this.H = new ArrayList();
            }
            this.H.add(eVar);
        }
        return this;
    }

    @NonNull
    /* renamed from: j0 */
    public i<TranscodeType> a(@NonNull com.bumptech.glide.request.a<?> aVar) {
        n6.j.d(aVar);
        return (i) super.a(aVar);
    }

    /* renamed from: n0 */
    public i<TranscodeType> clone() {
        i<TranscodeType> iVar = (i) super.clone();
        iVar.F = iVar.F.clone();
        return iVar;
    }

    @NonNull
    public <Y extends h<TranscodeType>> Y q0(@NonNull Y y10) {
        return s0(y10, (e) null, n6.e.b());
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public <Y extends h<TranscodeType>> Y s0(@NonNull Y y10, @Nullable e<TranscodeType> eVar, Executor executor) {
        return r0(y10, eVar, this, executor);
    }

    @NonNull
    public k6.i<ImageView, TranscodeType> t0(@NonNull ImageView imageView) {
        com.bumptech.glide.request.a aVar;
        k.a();
        n6.j.d(imageView);
        if (!K() && I() && imageView.getScaleType() != null) {
            switch (a.f8881a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVar = clone().N();
                    break;
                case 2:
                    aVar = clone().O();
                    break;
                case 3:
                case 4:
                case 5:
                    aVar = clone().P();
                    break;
                case 6:
                    aVar = clone().O();
                    break;
            }
        }
        aVar = this;
        return (k6.i) r0(this.E.a(imageView, this.C), (e) null, aVar, n6.e.b());
    }

    @NonNull
    public i<TranscodeType> v0(@Nullable e<TranscodeType> eVar) {
        this.H = null;
        return i0(eVar);
    }

    @NonNull
    public i<TranscodeType> w0(@Nullable Object obj) {
        return y0(obj);
    }

    @NonNull
    public i<TranscodeType> x0(@Nullable String str) {
        return y0(str);
    }
}
