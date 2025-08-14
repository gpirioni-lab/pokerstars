package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.a;
import java.util.Arrays;
import java.util.LinkedHashMap;
import n1.c;

class q implements Comparable<q> {

    /* renamed from: s  reason: collision with root package name */
    static String[] f3499s = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: a  reason: collision with root package name */
    c f3500a;

    /* renamed from: b  reason: collision with root package name */
    int f3501b = 0;

    /* renamed from: c  reason: collision with root package name */
    float f3502c;

    /* renamed from: d  reason: collision with root package name */
    float f3503d;

    /* renamed from: e  reason: collision with root package name */
    float f3504e;

    /* renamed from: f  reason: collision with root package name */
    float f3505f;

    /* renamed from: g  reason: collision with root package name */
    float f3506g;

    /* renamed from: h  reason: collision with root package name */
    float f3507h;

    /* renamed from: i  reason: collision with root package name */
    float f3508i = Float.NaN;

    /* renamed from: j  reason: collision with root package name */
    float f3509j = Float.NaN;

    /* renamed from: k  reason: collision with root package name */
    int f3510k;

    /* renamed from: l  reason: collision with root package name */
    int f3511l;

    /* renamed from: m  reason: collision with root package name */
    float f3512m;

    /* renamed from: n  reason: collision with root package name */
    m f3513n;

    /* renamed from: o  reason: collision with root package name */
    LinkedHashMap<String, a> f3514o;

    /* renamed from: p  reason: collision with root package name */
    int f3515p;

    /* renamed from: q  reason: collision with root package name */
    double[] f3516q;

    /* renamed from: r  reason: collision with root package name */
    double[] f3517r;

    public q() {
        int i10 = d.f3269f;
        this.f3510k = i10;
        this.f3511l = i10;
        this.f3512m = Float.NaN;
        this.f3513n = null;
        this.f3514o = new LinkedHashMap<>();
        this.f3515p = 0;
        this.f3516q = new double[18];
        this.f3517r = new double[18];
    }

    private boolean c(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            if (Float.isNaN(f10) != Float.isNaN(f11)) {
                return true;
            }
            return false;
        } else if (Math.abs(f10 - f11) > 1.0E-6f) {
            return true;
        } else {
            return false;
        }
    }

    /* renamed from: a */
    public int compareTo(@NonNull q qVar) {
        return Float.compare(this.f3503d, qVar.f3503d);
    }

    /* access modifiers changed from: package-private */
    public void d(q qVar, boolean[] zArr, String[] strArr, boolean z10) {
        boolean c10 = c(this.f3504e, qVar.f3504e);
        boolean c11 = c(this.f3505f, qVar.f3505f);
        zArr[0] = zArr[0] | c(this.f3503d, qVar.f3503d);
        boolean z11 = c10 | c11 | z10;
        zArr[1] = zArr[1] | z11;
        zArr[2] = z11 | zArr[2];
        zArr[3] = zArr[3] | c(this.f3506g, qVar.f3506g);
        zArr[4] = c(this.f3507h, qVar.f3507h) | zArr[4];
    }

    /* access modifiers changed from: package-private */
    public void g(double[] dArr, int[] iArr) {
        float[] fArr = {this.f3503d, this.f3504e, this.f3505f, this.f3506g, this.f3507h, this.f3508i};
        int i10 = 0;
        for (int i11 : iArr) {
            if (i11 < 6) {
                dArr[i10] = (double) fArr[i11];
                i10++;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void l(double d10, int[] iArr, double[] dArr, float[] fArr, int i10) {
        int[] iArr2 = iArr;
        float f10 = this.f3504e;
        float f11 = this.f3505f;
        float f12 = this.f3506g;
        float f13 = this.f3507h;
        for (int i11 = 0; i11 < iArr2.length; i11++) {
            float f14 = (float) dArr[i11];
            int i12 = iArr2[i11];
            if (i12 == 1) {
                f10 = f14;
            } else if (i12 == 2) {
                f11 = f14;
            } else if (i12 == 3) {
                f12 = f14;
            } else if (i12 == 4) {
                f13 = f14;
            }
        }
        m mVar = this.f3513n;
        if (mVar != null) {
            float[] fArr2 = new float[2];
            mVar.h(d10, fArr2, new float[2]);
            float f15 = fArr2[0];
            float f16 = fArr2[1];
            double d11 = (double) f15;
            double d12 = (double) f10;
            double d13 = (double) f11;
            f10 = (float) ((d11 + (Math.sin(d13) * d12)) - ((double) (f12 / 2.0f)));
            f11 = (float) ((((double) f16) - (d12 * Math.cos(d13))) - ((double) (f13 / 2.0f)));
        }
        fArr[i10] = f10 + (f12 / 2.0f) + 0.0f;
        fArr[i10 + 1] = f11 + (f13 / 2.0f) + 0.0f;
    }

    /* access modifiers changed from: package-private */
    public void m(double d10, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f10;
        int[] iArr2 = iArr;
        float f11 = this.f3504e;
        float f12 = this.f3505f;
        float f13 = this.f3506g;
        float f14 = this.f3507h;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        for (int i10 = 0; i10 < iArr2.length; i10++) {
            float f19 = (float) dArr[i10];
            float f20 = (float) dArr2[i10];
            int i11 = iArr2[i10];
            if (i11 == 1) {
                f11 = f19;
                f15 = f20;
            } else if (i11 == 2) {
                f12 = f19;
                f17 = f20;
            } else if (i11 == 3) {
                f13 = f19;
                f16 = f20;
            } else if (i11 == 4) {
                f14 = f19;
                f18 = f20;
            }
        }
        float f21 = 2.0f;
        float f22 = (f16 / 2.0f) + f15;
        float f23 = (f18 / 2.0f) + f17;
        m mVar = this.f3513n;
        if (mVar != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            mVar.h(d10, fArr3, fArr4);
            float f24 = fArr3[0];
            float f25 = fArr3[1];
            float f26 = fArr4[0];
            double d11 = (double) f11;
            float f27 = fArr4[1];
            double d12 = (double) f12;
            f10 = f13;
            double d13 = (double) f15;
            double d14 = (double) f17;
            float sin = (float) (((double) f26) + (Math.sin(d12) * d13) + (Math.cos(d12) * d14));
            f23 = (float) ((((double) f27) - (d13 * Math.cos(d12))) + (Math.sin(d12) * d14));
            f22 = sin;
            f11 = (float) ((((double) f24) + (Math.sin(d12) * d11)) - ((double) (f13 / 2.0f)));
            f12 = (float) ((((double) f25) - (d11 * Math.cos(d12))) - ((double) (f14 / 2.0f)));
            f21 = 2.0f;
        } else {
            f10 = f13;
        }
        fArr[0] = f11 + (f10 / f21) + 0.0f;
        fArr[1] = f12 + (f14 / f21) + 0.0f;
        fArr2[0] = f22;
        fArr2[1] = f23;
    }

    /* access modifiers changed from: package-private */
    public int n(String str, double[] dArr, int i10) {
        a aVar = this.f3514o.get(str);
        int i11 = 0;
        if (aVar == null) {
            return 0;
        }
        if (aVar.g() == 1) {
            dArr[i10] = (double) aVar.e();
            return 1;
        }
        int g10 = aVar.g();
        float[] fArr = new float[g10];
        aVar.f(fArr);
        while (i11 < g10) {
            dArr[i10] = (double) fArr[i11];
            i11++;
            i10++;
        }
        return g10;
    }

    /* access modifiers changed from: package-private */
    public int o(String str) {
        a aVar = this.f3514o.get(str);
        if (aVar == null) {
            return 0;
        }
        return aVar.g();
    }

    /* access modifiers changed from: package-private */
    public void p(int[] iArr, double[] dArr, float[] fArr, int i10) {
        float f10 = this.f3504e;
        float f11 = this.f3505f;
        float f12 = this.f3506g;
        float f13 = this.f3507h;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f14 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                f10 = f14;
            } else if (i12 == 2) {
                f11 = f14;
            } else if (i12 == 3) {
                f12 = f14;
            } else if (i12 == 4) {
                f13 = f14;
            }
        }
        m mVar = this.f3513n;
        if (mVar != null) {
            float i13 = mVar.i();
            double d10 = (double) f10;
            double d11 = (double) f11;
            f11 = (float) ((((double) this.f3513n.j()) - (d10 * Math.cos(d11))) - ((double) (f13 / 2.0f)));
            f10 = (float) ((((double) i13) + (Math.sin(d11) * d10)) - ((double) (f12 / 2.0f)));
        }
        float f15 = f12 + f10;
        float f16 = f13 + f11;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        int i14 = i10 + 1;
        fArr[i10] = f10 + 0.0f;
        int i15 = i14 + 1;
        fArr[i14] = f11 + 0.0f;
        int i16 = i15 + 1;
        fArr[i15] = f15 + 0.0f;
        int i17 = i16 + 1;
        fArr[i16] = f11 + 0.0f;
        int i18 = i17 + 1;
        fArr[i17] = f15 + 0.0f;
        int i19 = i18 + 1;
        fArr[i18] = f16 + 0.0f;
        fArr[i19] = f10 + 0.0f;
        fArr[i19 + 1] = f16 + 0.0f;
    }

    /* access modifiers changed from: package-private */
    public boolean q(String str) {
        return this.f3514o.containsKey(str);
    }

    /* access modifiers changed from: package-private */
    public void r(h hVar, q qVar, q qVar2) {
        float f10;
        float f11;
        float f12;
        float f13;
        h hVar2 = hVar;
        q qVar3 = qVar;
        q qVar4 = qVar2;
        float f14 = ((float) hVar2.f3270a) / 100.0f;
        this.f3502c = f14;
        this.f3501b = hVar2.f3318j;
        if (Float.isNaN(hVar2.f3319k)) {
            f10 = f14;
        } else {
            f10 = hVar2.f3319k;
        }
        if (Float.isNaN(hVar2.f3320l)) {
            f11 = f14;
        } else {
            f11 = hVar2.f3320l;
        }
        float f15 = qVar4.f3506g;
        float f16 = qVar3.f3506g;
        float f17 = qVar4.f3507h;
        float f18 = qVar3.f3507h;
        this.f3503d = this.f3502c;
        float f19 = qVar3.f3504e;
        float f20 = qVar3.f3505f;
        float f21 = qVar4.f3504e + (f15 / 2.0f);
        float f22 = f21 - ((f16 / 2.0f) + f19);
        float f23 = (qVar4.f3505f + (f17 / 2.0f)) - (f20 + (f18 / 2.0f));
        float f24 = (f15 - f16) * f10;
        float f25 = f24 / 2.0f;
        this.f3504e = (float) ((int) ((f19 + (f22 * f14)) - f25));
        float f26 = (f17 - f18) * f11;
        float f27 = f26 / 2.0f;
        this.f3505f = (float) ((int) ((f20 + (f23 * f14)) - f27));
        this.f3506g = (float) ((int) (f16 + f24));
        this.f3507h = (float) ((int) (f18 + f26));
        h hVar3 = hVar;
        if (Float.isNaN(hVar3.f3321m)) {
            f12 = f14;
        } else {
            f12 = hVar3.f3321m;
        }
        float f28 = 0.0f;
        if (Float.isNaN(hVar3.f3324p)) {
            f13 = 0.0f;
        } else {
            f13 = hVar3.f3324p;
        }
        if (!Float.isNaN(hVar3.f3322n)) {
            f14 = hVar3.f3322n;
        }
        if (!Float.isNaN(hVar3.f3323o)) {
            f28 = hVar3.f3323o;
        }
        this.f3515p = 0;
        q qVar5 = qVar;
        this.f3504e = (float) ((int) (((qVar5.f3504e + (f12 * f22)) + (f28 * f23)) - f25));
        this.f3505f = (float) ((int) (((qVar5.f3505f + (f22 * f13)) + (f23 * f14)) - f27));
        this.f3500a = c.c(hVar3.f3316h);
        this.f3510k = hVar3.f3317i;
    }

    /* access modifiers changed from: package-private */
    public void s(h hVar, q qVar, q qVar2) {
        float f10;
        float f11;
        float f12;
        h hVar2 = hVar;
        q qVar3 = qVar;
        q qVar4 = qVar2;
        float f13 = ((float) hVar2.f3270a) / 100.0f;
        this.f3502c = f13;
        this.f3501b = hVar2.f3318j;
        if (Float.isNaN(hVar2.f3319k)) {
            f10 = f13;
        } else {
            f10 = hVar2.f3319k;
        }
        if (Float.isNaN(hVar2.f3320l)) {
            f11 = f13;
        } else {
            f11 = hVar2.f3320l;
        }
        float f14 = qVar4.f3506g - qVar3.f3506g;
        float f15 = qVar4.f3507h - qVar3.f3507h;
        this.f3503d = this.f3502c;
        if (!Float.isNaN(hVar2.f3321m)) {
            f13 = hVar2.f3321m;
        }
        float f16 = qVar3.f3504e;
        float f17 = qVar3.f3506g;
        float f18 = qVar3.f3505f;
        float f19 = qVar3.f3507h;
        float f20 = qVar4.f3504e + (qVar4.f3506g / 2.0f);
        float f21 = f20 - ((f17 / 2.0f) + f16);
        float f22 = (qVar4.f3505f + (qVar4.f3507h / 2.0f)) - ((f19 / 2.0f) + f18);
        float f23 = f21 * f13;
        float f24 = f14 * f10;
        float f25 = f24 / 2.0f;
        this.f3504e = (float) ((int) ((f16 + f23) - f25));
        float f26 = f13 * f22;
        float f27 = f15 * f11;
        float f28 = f27 / 2.0f;
        this.f3505f = (float) ((int) ((f18 + f26) - f28));
        this.f3506g = (float) ((int) (f17 + f24));
        this.f3507h = (float) ((int) (f19 + f27));
        h hVar3 = hVar;
        if (Float.isNaN(hVar3.f3322n)) {
            f12 = 0.0f;
        } else {
            f12 = hVar3.f3322n;
        }
        float f29 = (-f22) * f12;
        float f30 = f21 * f12;
        this.f3515p = 1;
        q qVar5 = qVar;
        this.f3504e = ((float) ((int) ((qVar5.f3504e + f23) - f25))) + f29;
        this.f3505f = ((float) ((int) ((qVar5.f3505f + f26) - f28))) + f30;
        this.f3511l = this.f3511l;
        this.f3500a = c.c(hVar3.f3316h);
        this.f3510k = hVar3.f3317i;
    }

    /* access modifiers changed from: package-private */
    public void t(int i10, int i11, h hVar, q qVar, q qVar2) {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16 = ((float) hVar.f3270a) / 100.0f;
        this.f3502c = f16;
        this.f3501b = hVar.f3318j;
        this.f3515p = hVar.f3325q;
        if (Float.isNaN(hVar.f3319k)) {
            f10 = f16;
        } else {
            f10 = hVar.f3319k;
        }
        if (Float.isNaN(hVar.f3320l)) {
            f11 = f16;
        } else {
            f11 = hVar.f3320l;
        }
        float f17 = qVar2.f3506g;
        float f18 = qVar.f3506g;
        float f19 = qVar2.f3507h;
        float f20 = qVar.f3507h;
        this.f3503d = this.f3502c;
        this.f3506g = (float) ((int) (f18 + ((f17 - f18) * f10)));
        this.f3507h = (float) ((int) (f20 + ((f19 - f20) * f11)));
        int i12 = hVar.f3325q;
        if (i12 == 1) {
            if (Float.isNaN(hVar.f3321m)) {
                f12 = f16;
            } else {
                f12 = hVar.f3321m;
            }
            float f21 = qVar2.f3504e;
            float f22 = qVar.f3504e;
            this.f3504e = (f12 * (f21 - f22)) + f22;
            if (!Float.isNaN(hVar.f3322n)) {
                f16 = hVar.f3322n;
            }
            float f23 = qVar2.f3505f;
            float f24 = qVar.f3505f;
            this.f3505f = (f16 * (f23 - f24)) + f24;
        } else if (i12 != 2) {
            if (Float.isNaN(hVar.f3321m)) {
                f15 = f16;
            } else {
                f15 = hVar.f3321m;
            }
            float f25 = qVar2.f3504e;
            float f26 = qVar.f3504e;
            this.f3504e = (f15 * (f25 - f26)) + f26;
            if (!Float.isNaN(hVar.f3322n)) {
                f16 = hVar.f3322n;
            }
            float f27 = qVar2.f3505f;
            float f28 = qVar.f3505f;
            this.f3505f = (f16 * (f27 - f28)) + f28;
        } else {
            if (Float.isNaN(hVar.f3321m)) {
                float f29 = qVar2.f3504e;
                float f30 = qVar.f3504e;
                f13 = ((f29 - f30) * f16) + f30;
            } else {
                f13 = Math.min(f11, f10) * hVar.f3321m;
            }
            this.f3504e = f13;
            if (Float.isNaN(hVar.f3322n)) {
                float f31 = qVar2.f3505f;
                float f32 = qVar.f3505f;
                f14 = (f16 * (f31 - f32)) + f32;
            } else {
                f14 = hVar.f3322n;
            }
            this.f3505f = f14;
        }
        this.f3511l = qVar.f3511l;
        this.f3500a = c.c(hVar.f3316h);
        this.f3510k = hVar.f3317i;
    }

    /* access modifiers changed from: package-private */
    public void u(int i10, int i11, h hVar, q qVar, q qVar2) {
        float f10;
        float f11;
        h hVar2 = hVar;
        q qVar3 = qVar;
        q qVar4 = qVar2;
        float f12 = ((float) hVar2.f3270a) / 100.0f;
        this.f3502c = f12;
        this.f3501b = hVar2.f3318j;
        if (Float.isNaN(hVar2.f3319k)) {
            f10 = f12;
        } else {
            f10 = hVar2.f3319k;
        }
        if (Float.isNaN(hVar2.f3320l)) {
            f11 = f12;
        } else {
            f11 = hVar2.f3320l;
        }
        float f13 = qVar4.f3506g;
        float f14 = qVar3.f3506g;
        float f15 = qVar4.f3507h;
        float f16 = qVar3.f3507h;
        this.f3503d = this.f3502c;
        float f17 = qVar3.f3504e;
        float f18 = qVar3.f3505f;
        float f19 = qVar4.f3504e + (f13 / 2.0f);
        float f20 = qVar4.f3505f + (f15 / 2.0f);
        float f21 = (f13 - f14) * f10;
        this.f3504e = (float) ((int) ((f17 + ((f19 - ((f14 / 2.0f) + f17)) * f12)) - (f21 / 2.0f)));
        float f22 = (f15 - f16) * f11;
        this.f3505f = (float) ((int) ((f18 + ((f20 - (f18 + (f16 / 2.0f))) * f12)) - (f22 / 2.0f)));
        this.f3506g = (float) ((int) (f14 + f21));
        this.f3507h = (float) ((int) (f16 + f22));
        this.f3515p = 2;
        h hVar3 = hVar;
        if (!Float.isNaN(hVar3.f3321m)) {
            this.f3504e = (float) ((int) (hVar3.f3321m * ((float) ((int) (((float) i10) - this.f3506g)))));
        }
        if (!Float.isNaN(hVar3.f3322n)) {
            this.f3505f = (float) ((int) (hVar3.f3322n * ((float) ((int) (((float) i11) - this.f3507h)))));
        }
        this.f3511l = this.f3511l;
        this.f3500a = c.c(hVar3.f3316h);
        this.f3510k = hVar3.f3317i;
    }

    /* access modifiers changed from: package-private */
    public void v(float f10, float f11, float f12, float f13) {
        this.f3504e = f10;
        this.f3505f = f11;
        this.f3506g = f12;
        this.f3507h = f13;
    }

    /* access modifiers changed from: package-private */
    public void w(float f10, float f11, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        int[] iArr2 = iArr;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i10 = 0; i10 < iArr2.length; i10++) {
            float f16 = (float) dArr[i10];
            double d10 = dArr2[i10];
            int i11 = iArr2[i10];
            if (i11 == 1) {
                f12 = f16;
            } else if (i11 == 2) {
                f14 = f16;
            } else if (i11 == 3) {
                f13 = f16;
            } else if (i11 == 4) {
                f15 = f16;
            }
        }
        float f17 = f12 - ((0.0f * f13) / 2.0f);
        float f18 = f14 - ((0.0f * f15) / 2.0f);
        fArr[0] = (f17 * (1.0f - f10)) + (((f13 * 1.0f) + f17) * f10) + 0.0f;
        fArr[1] = (f18 * (1.0f - f11)) + (((f15 * 1.0f) + f18) * f11) + 0.0f;
    }

    /* access modifiers changed from: package-private */
    public void x(float f10, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z10) {
        float f11;
        boolean z11;
        float f12;
        View view2 = view;
        int[] iArr2 = iArr;
        double[] dArr4 = dArr2;
        float f13 = this.f3504e;
        float f14 = this.f3505f;
        float f15 = this.f3506g;
        float f16 = this.f3507h;
        if (iArr2.length != 0 && this.f3516q.length <= iArr2[iArr2.length - 1]) {
            int i10 = iArr2[iArr2.length - 1] + 1;
            this.f3516q = new double[i10];
            this.f3517r = new double[i10];
        }
        Arrays.fill(this.f3516q, Double.NaN);
        for (int i11 = 0; i11 < iArr2.length; i11++) {
            double[] dArr5 = this.f3516q;
            int i12 = iArr2[i11];
            dArr5[i12] = dArr[i11];
            this.f3517r[i12] = dArr4[i11];
        }
        float f17 = Float.NaN;
        int i13 = 0;
        float f18 = 0.0f;
        float f19 = 0.0f;
        float f20 = 0.0f;
        float f21 = 0.0f;
        while (true) {
            double[] dArr6 = this.f3516q;
            if (i13 >= dArr6.length) {
                break;
            }
            double d10 = 0.0d;
            if (!Double.isNaN(dArr6[i13]) || !(dArr3 == null || dArr3[i13] == 0.0d)) {
                if (dArr3 != null) {
                    d10 = dArr3[i13];
                }
                if (!Double.isNaN(this.f3516q[i13])) {
                    d10 = this.f3516q[i13] + d10;
                }
                f12 = f17;
                float f22 = (float) d10;
                float f23 = (float) this.f3517r[i13];
                if (i13 == 1) {
                    f17 = f12;
                    f18 = f23;
                    f13 = f22;
                } else if (i13 == 2) {
                    f17 = f12;
                    f19 = f23;
                    f14 = f22;
                } else if (i13 == 3) {
                    f17 = f12;
                    f20 = f23;
                    f15 = f22;
                } else if (i13 == 4) {
                    f17 = f12;
                    f21 = f23;
                    f16 = f22;
                } else if (i13 == 5) {
                    f17 = f22;
                }
                i13++;
                double[] dArr7 = dArr2;
            } else {
                f12 = f17;
            }
            f17 = f12;
            i13++;
            double[] dArr72 = dArr2;
        }
        float f24 = f17;
        m mVar = this.f3513n;
        if (mVar != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            mVar.h((double) f10, fArr, fArr2);
            float f25 = fArr[0];
            float f26 = fArr[1];
            float f27 = fArr2[0];
            float f28 = fArr2[1];
            double d11 = (double) f13;
            double d12 = (double) f14;
            double sin = ((double) f25) + (Math.sin(d12) * d11);
            f11 = f16;
            float f29 = (float) (sin - ((double) (f15 / 2.0f)));
            float cos = (float) ((((double) f26) - (Math.cos(d12) * d11)) - ((double) (f16 / 2.0f)));
            double d13 = (double) f18;
            double d14 = (double) f19;
            float sin2 = (float) (((double) f27) + (Math.sin(d12) * d13) + (Math.cos(d12) * d11 * d14));
            float f30 = f29;
            float cos2 = (float) ((((double) f28) - (d13 * Math.cos(d12))) + (d11 * Math.sin(d12) * d14));
            double[] dArr8 = dArr2;
            if (dArr8.length >= 2) {
                z11 = false;
                dArr8[0] = (double) sin2;
                dArr8[1] = (double) cos2;
            } else {
                z11 = false;
            }
            if (!Float.isNaN(f24)) {
                view2.setRotation((float) (((double) f24) + Math.toDegrees(Math.atan2((double) cos2, (double) sin2))));
            }
            f13 = f30;
            f14 = cos;
        } else {
            float f31 = f24;
            f11 = f16;
            z11 = false;
            if (!Float.isNaN(f31)) {
                view2.setRotation((float) (((double) 0.0f) + ((double) f31) + Math.toDegrees(Math.atan2((double) (f19 + (f21 / 2.0f)), (double) (f18 + (f20 / 2.0f))))));
            }
        }
        if (view2 instanceof c) {
            ((c) view2).a(f13, f14, f15 + f13, f14 + f11);
            return;
        }
        float f32 = f13 + 0.5f;
        int i14 = (int) f32;
        float f33 = f14 + 0.5f;
        int i15 = (int) f33;
        int i16 = (int) (f32 + f15);
        int i17 = (int) (f33 + f11);
        int i18 = i16 - i14;
        int i19 = i17 - i15;
        if (!(i18 == view.getMeasuredWidth() && i19 == view.getMeasuredHeight())) {
            z11 = true;
        }
        if (z11 || z10) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(i18, 1073741824), View.MeasureSpec.makeMeasureSpec(i19, 1073741824));
        }
        view2.layout(i14, i15, i16, i17);
    }

    public q(int i10, int i11, h hVar, q qVar, q qVar2) {
        int i12 = d.f3269f;
        this.f3510k = i12;
        this.f3511l = i12;
        this.f3512m = Float.NaN;
        this.f3513n = null;
        this.f3514o = new LinkedHashMap<>();
        this.f3515p = 0;
        this.f3516q = new double[18];
        this.f3517r = new double[18];
        if (qVar.f3511l != d.f3269f) {
            t(i10, i11, hVar, qVar, qVar2);
            return;
        }
        int i13 = hVar.f3325q;
        if (i13 == 1) {
            s(hVar, qVar, qVar2);
        } else if (i13 != 2) {
            r(hVar, qVar, qVar2);
        } else {
            u(i10, i11, hVar, qVar, qVar2);
        }
    }
}
