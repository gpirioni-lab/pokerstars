package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.a;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import n1.j;
import r1.b;
import r1.c;
import r1.d;

public class m {
    private ArrayList<d> A = new ArrayList<>();
    private HashMap<String, d> B;
    private HashMap<String, c> C;
    private HashMap<String, b> D;
    private k[] E;
    private int F;
    private int G;
    private View H;
    private int I;
    private float J;
    private Interpolator K;
    private boolean L;

    /* renamed from: a  reason: collision with root package name */
    Rect f3396a = new Rect();

    /* renamed from: b  reason: collision with root package name */
    View f3397b;

    /* renamed from: c  reason: collision with root package name */
    int f3398c;

    /* renamed from: d  reason: collision with root package name */
    boolean f3399d = false;

    /* renamed from: e  reason: collision with root package name */
    String f3400e;

    /* renamed from: f  reason: collision with root package name */
    private int f3401f = -1;

    /* renamed from: g  reason: collision with root package name */
    private q f3402g = new q();

    /* renamed from: h  reason: collision with root package name */
    private q f3403h = new q();

    /* renamed from: i  reason: collision with root package name */
    private l f3404i = new l();

    /* renamed from: j  reason: collision with root package name */
    private l f3405j = new l();

    /* renamed from: k  reason: collision with root package name */
    private n1.b[] f3406k;

    /* renamed from: l  reason: collision with root package name */
    private n1.b f3407l;

    /* renamed from: m  reason: collision with root package name */
    float f3408m = Float.NaN;

    /* renamed from: n  reason: collision with root package name */
    float f3409n = 0.0f;

    /* renamed from: o  reason: collision with root package name */
    float f3410o = 1.0f;

    /* renamed from: p  reason: collision with root package name */
    float f3411p;

    /* renamed from: q  reason: collision with root package name */
    float f3412q;

    /* renamed from: r  reason: collision with root package name */
    private int[] f3413r;

    /* renamed from: s  reason: collision with root package name */
    private double[] f3414s;

    /* renamed from: t  reason: collision with root package name */
    private double[] f3415t;

    /* renamed from: u  reason: collision with root package name */
    private String[] f3416u;

    /* renamed from: v  reason: collision with root package name */
    private int[] f3417v;

    /* renamed from: w  reason: collision with root package name */
    private int f3418w = 4;

    /* renamed from: x  reason: collision with root package name */
    private float[] f3419x = new float[4];

    /* renamed from: y  reason: collision with root package name */
    private ArrayList<q> f3420y = new ArrayList<>();

    /* renamed from: z  reason: collision with root package name */
    private float[] f3421z = new float[1];

    m(View view) {
        int i10 = d.f3269f;
        this.F = i10;
        this.G = i10;
        this.H = null;
        this.I = i10;
        this.J = Float.NaN;
        this.K = null;
        this.L = false;
        t(view);
    }

    private float f(float f10, float[] fArr) {
        float f11 = 0.0f;
        float f12 = 1.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f13 = this.f3410o;
            if (((double) f13) != 1.0d) {
                float f14 = this.f3409n;
                if (f10 < f14) {
                    f10 = 0.0f;
                }
                if (f10 > f14 && ((double) f10) < 1.0d) {
                    f10 = Math.min((f10 - f14) * f13, 1.0f);
                }
            }
        }
        n1.c cVar = this.f3402g.f3500a;
        float f15 = Float.NaN;
        Iterator<q> it = this.f3420y.iterator();
        while (it.hasNext()) {
            q next = it.next();
            n1.c cVar2 = next.f3500a;
            if (cVar2 != null) {
                float f16 = next.f3502c;
                if (f16 < f10) {
                    cVar = cVar2;
                    f11 = f16;
                } else if (Float.isNaN(f15)) {
                    f15 = next.f3502c;
                }
            }
        }
        if (cVar != null) {
            if (!Float.isNaN(f15)) {
                f12 = f15;
            }
            float f17 = f12 - f11;
            double d10 = (double) ((f10 - f11) / f17);
            f10 = (((float) cVar.a(d10)) * f17) + f11;
            if (fArr != null) {
                fArr[0] = (float) cVar.b(d10);
            }
        }
        return f10;
    }

    private float n() {
        char c10;
        float f10;
        float[] fArr = new float[2];
        float f11 = 1.0f / ((float) 99);
        double d10 = 0.0d;
        double d11 = 0.0d;
        float f12 = 0.0f;
        int i10 = 0;
        while (i10 < 100) {
            float f13 = ((float) i10) * f11;
            double d12 = (double) f13;
            n1.c cVar = this.f3402g.f3500a;
            Iterator<q> it = this.f3420y.iterator();
            float f14 = Float.NaN;
            float f15 = 0.0f;
            while (it.hasNext()) {
                q next = it.next();
                n1.c cVar2 = next.f3500a;
                if (cVar2 != null) {
                    float f16 = next.f3502c;
                    if (f16 < f13) {
                        cVar = cVar2;
                        f15 = f16;
                    } else if (Float.isNaN(f14)) {
                        f14 = next.f3502c;
                    }
                }
            }
            if (cVar != null) {
                if (Float.isNaN(f14)) {
                    f14 = 1.0f;
                }
                float f17 = f14 - f15;
                d12 = (double) ((((float) cVar.a((double) ((f13 - f15) / f17))) * f17) + f15);
            }
            this.f3406k[0].d(d12, this.f3414s);
            float f18 = f12;
            int i11 = i10;
            this.f3402g.l(d12, this.f3413r, this.f3414s, fArr, 0);
            if (i11 > 0) {
                c10 = 0;
                f10 = (float) (((double) f18) + Math.hypot(d11 - ((double) fArr[1]), d10 - ((double) fArr[0])));
            } else {
                c10 = 0;
                f10 = f18;
            }
            d10 = (double) fArr[c10];
            i10 = i11 + 1;
            f12 = f10;
            d11 = (double) fArr[1];
        }
        return f12;
    }

    private void p(q qVar) {
        int binarySearch = Collections.binarySearch(this.f3420y, qVar);
        if (binarySearch == 0) {
            Log.e("MotionController", " KeyPath position \"" + qVar.f3503d + "\" outside of range");
        }
        this.f3420y.add((-binarySearch) - 1, qVar);
    }

    /* access modifiers changed from: package-private */
    public void a(ArrayList<d> arrayList) {
        this.A.addAll(arrayList);
    }

    /* access modifiers changed from: package-private */
    public int b(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] g10 = this.f3406k[0].g();
        if (iArr != null) {
            Iterator<q> it = this.f3420y.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                iArr[i10] = it.next().f3515p;
                i10++;
            }
        }
        int i11 = 0;
        for (int i12 = 0; i12 < g10.length; i12++) {
            this.f3406k[0].d(g10[i12], this.f3414s);
            this.f3402g.l(g10[i12], this.f3413r, this.f3414s, fArr, i11);
            i11 += 2;
        }
        return i11 / 2;
    }

    /* access modifiers changed from: package-private */
    public void c(float[] fArr, int i10) {
        j jVar;
        j jVar2;
        b bVar;
        double d10;
        int i11 = i10;
        float f10 = 1.0f;
        float f11 = 1.0f / ((float) (i11 - 1));
        HashMap<String, c> hashMap = this.C;
        b bVar2 = null;
        if (hashMap == null) {
            jVar = null;
        } else {
            jVar = hashMap.get("translationX");
        }
        HashMap<String, c> hashMap2 = this.C;
        if (hashMap2 == null) {
            jVar2 = null;
        } else {
            jVar2 = hashMap2.get("translationY");
        }
        HashMap<String, b> hashMap3 = this.D;
        if (hashMap3 == null) {
            bVar = null;
        } else {
            bVar = hashMap3.get("translationX");
        }
        HashMap<String, b> hashMap4 = this.D;
        if (hashMap4 != null) {
            bVar2 = hashMap4.get("translationY");
        }
        b bVar3 = bVar2;
        int i12 = 0;
        while (i12 < i11) {
            float f12 = ((float) i12) * f11;
            float f13 = this.f3410o;
            if (f13 != f10) {
                float f14 = this.f3409n;
                if (f12 < f14) {
                    f12 = 0.0f;
                }
                if (f12 > f14 && ((double) f12) < 1.0d) {
                    f12 = Math.min((f12 - f14) * f13, f10);
                }
            }
            float f15 = f12;
            double d11 = (double) f15;
            n1.c cVar = this.f3402g.f3500a;
            float f16 = Float.NaN;
            Iterator<q> it = this.f3420y.iterator();
            float f17 = 0.0f;
            while (it.hasNext()) {
                q next = it.next();
                n1.c cVar2 = next.f3500a;
                double d12 = d11;
                if (cVar2 != null) {
                    float f18 = next.f3502c;
                    if (f18 < f15) {
                        f17 = f18;
                        cVar = cVar2;
                    } else if (Float.isNaN(f16)) {
                        f16 = next.f3502c;
                    }
                }
                d11 = d12;
            }
            double d13 = d11;
            if (cVar != null) {
                if (Float.isNaN(f16)) {
                    f16 = 1.0f;
                }
                float f19 = f16 - f17;
                d10 = (double) ((((float) cVar.a((double) ((f15 - f17) / f19))) * f19) + f17);
            } else {
                d10 = d13;
            }
            this.f3406k[0].d(d10, this.f3414s);
            n1.b bVar4 = this.f3407l;
            if (bVar4 != null) {
                double[] dArr = this.f3414s;
                if (dArr.length > 0) {
                    bVar4.d(d10, dArr);
                }
            }
            int i13 = i12 * 2;
            float f20 = f15;
            int i14 = i12;
            this.f3402g.l(d10, this.f3413r, this.f3414s, fArr, i13);
            if (bVar != null) {
                fArr[i13] = fArr[i13] + bVar.a(f20);
            } else if (jVar != null) {
                fArr[i13] = fArr[i13] + jVar.a(f20);
            }
            if (bVar3 != null) {
                int i15 = i13 + 1;
                fArr[i15] = fArr[i15] + bVar3.a(f20);
            } else if (jVar2 != null) {
                int i16 = i13 + 1;
                fArr[i16] = fArr[i16] + jVar2.a(f20);
            }
            i12 = i14 + 1;
            f10 = 1.0f;
        }
    }

    /* access modifiers changed from: package-private */
    public void d(float f10, float[] fArr, int i10) {
        this.f3406k[0].d((double) f(f10, (float[]) null), this.f3414s);
        this.f3402g.p(this.f3413r, this.f3414s, fArr, i10);
    }

    /* access modifiers changed from: package-private */
    public void e(boolean z10) {
        float f10;
        if ("button".equals(a.c(this.f3397b)) && this.E != null) {
            int i10 = 0;
            while (true) {
                k[] kVarArr = this.E;
                if (i10 < kVarArr.length) {
                    k kVar = kVarArr[i10];
                    if (z10) {
                        f10 = -100.0f;
                    } else {
                        f10 = 100.0f;
                    }
                    kVar.t(f10, this.f3397b);
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    public int g() {
        return this.f3402g.f3511l;
    }

    public void h(double d10, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f3406k[0].d(d10, dArr);
        this.f3406k[0].f(d10, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f3402g.m(d10, this.f3413r, dArr, fArr, dArr2, fArr2);
    }

    public float i() {
        return this.f3411p;
    }

    public float j() {
        return this.f3412q;
    }

    /* access modifiers changed from: package-private */
    public void k(float f10, float f11, float f12, float[] fArr) {
        double[] dArr;
        float f13 = f(f10, this.f3421z);
        n1.b[] bVarArr = this.f3406k;
        int i10 = 0;
        if (bVarArr != null) {
            double d10 = (double) f13;
            bVarArr[0].f(d10, this.f3415t);
            this.f3406k[0].d(d10, this.f3414s);
            float f14 = this.f3421z[0];
            while (true) {
                dArr = this.f3415t;
                if (i10 >= dArr.length) {
                    break;
                }
                dArr[i10] = dArr[i10] * ((double) f14);
                i10++;
            }
            n1.b bVar = this.f3407l;
            if (bVar != null) {
                double[] dArr2 = this.f3414s;
                if (dArr2.length > 0) {
                    bVar.d(d10, dArr2);
                    this.f3407l.f(d10, this.f3415t);
                    this.f3402g.w(f11, f12, fArr, this.f3413r, this.f3415t, this.f3414s);
                    return;
                }
                return;
            }
            this.f3402g.w(f11, f12, fArr, this.f3413r, dArr, this.f3414s);
            return;
        }
        q qVar = this.f3403h;
        float f15 = qVar.f3504e;
        q qVar2 = this.f3402g;
        float f16 = f15 - qVar2.f3504e;
        float f17 = qVar.f3505f - qVar2.f3505f;
        float f18 = (qVar.f3506g - qVar2.f3506g) + f16;
        float f19 = (qVar.f3507h - qVar2.f3507h) + f17;
        fArr[0] = (f16 * (1.0f - f11)) + (f18 * f11);
        fArr[1] = (f17 * (1.0f - f12)) + (f19 * f12);
    }

    public int l() {
        int i10 = this.f3402g.f3501b;
        Iterator<q> it = this.f3420y.iterator();
        while (it.hasNext()) {
            i10 = Math.max(i10, it.next().f3501b);
        }
        return Math.max(i10, this.f3403h.f3501b);
    }

    /* access modifiers changed from: package-private */
    public q m(int i10) {
        return this.f3420y.get(i10);
    }

    public View o() {
        return this.f3397b;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v59, resolved type: r1.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v10, resolved type: r1.d$d} */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean q(android.view.View r21, float r22, long r23, n1.d r25) {
        /*
            r20 = this;
            r0 = r20
            r11 = r21
            r1 = 0
            r2 = r22
            float r2 = r0.f(r2, r1)
            int r3 = r0.I
            int r4 = androidx.constraintlayout.motion.widget.d.f3269f
            r13 = 1065353216(0x3f800000, float:1.0)
            if (r3 == r4) goto L_0x0045
            float r3 = (float) r3
            float r3 = r13 / r3
            float r4 = r2 / r3
            double r4 = (double) r4
            double r4 = java.lang.Math.floor(r4)
            float r4 = (float) r4
            float r4 = r4 * r3
            float r2 = r2 % r3
            float r2 = r2 / r3
            float r5 = r0.J
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L_0x002e
            float r5 = r0.J
            float r2 = r2 + r5
            float r2 = r2 % r13
        L_0x002e:
            android.view.animation.Interpolator r5 = r0.K
            if (r5 == 0) goto L_0x0037
            float r2 = r5.getInterpolation(r2)
            goto L_0x0042
        L_0x0037:
            double r5 = (double) r2
            r7 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 <= 0) goto L_0x0041
            r2 = 1065353216(0x3f800000, float:1.0)
            goto L_0x0042
        L_0x0041:
            r2 = 0
        L_0x0042:
            float r2 = r2 * r3
            float r2 = r2 + r4
        L_0x0045:
            r14 = r2
            java.util.HashMap<java.lang.String, r1.c> r2 = r0.C
            if (r2 == 0) goto L_0x0062
            java.util.Collection r2 = r2.values()
            java.util.Iterator r2 = r2.iterator()
        L_0x0052:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0062
            java.lang.Object r3 = r2.next()
            r1.c r3 = (r1.c) r3
            r3.g(r11, r14)
            goto L_0x0052
        L_0x0062:
            java.util.HashMap<java.lang.String, r1.d> r2 = r0.B
            r15 = 0
            if (r2 == 0) goto L_0x0096
            java.util.Collection r2 = r2.values()
            java.util.Iterator r7 = r2.iterator()
            r8 = r1
            r9 = 0
        L_0x0071:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L_0x0092
            java.lang.Object r1 = r7.next()
            r1.d r1 = (r1.d) r1
            boolean r2 = r1 instanceof r1.d.C0196d
            if (r2 == 0) goto L_0x0085
            r8 = r1
            r1.d$d r8 = (r1.d.C0196d) r8
            goto L_0x0071
        L_0x0085:
            r2 = r21
            r3 = r14
            r4 = r23
            r6 = r25
            boolean r1 = r1.i(r2, r3, r4, r6)
            r9 = r9 | r1
            goto L_0x0071
        L_0x0092:
            r16 = r9
            r9 = r8
            goto L_0x0099
        L_0x0096:
            r9 = r1
            r16 = 0
        L_0x0099:
            n1.b[] r1 = r0.f3406k
            r10 = 1
            if (r1 == 0) goto L_0x01f3
            r1 = r1[r15]
            double r7 = (double) r14
            double[] r2 = r0.f3414s
            r1.d(r7, r2)
            n1.b[] r1 = r0.f3406k
            r1 = r1[r15]
            double[] r2 = r0.f3415t
            r1.f(r7, r2)
            n1.b r1 = r0.f3407l
            if (r1 == 0) goto L_0x00c2
            double[] r2 = r0.f3414s
            int r3 = r2.length
            if (r3 <= 0) goto L_0x00c2
            r1.d(r7, r2)
            n1.b r1 = r0.f3407l
            double[] r2 = r0.f3415t
            r1.f(r7, r2)
        L_0x00c2:
            boolean r1 = r0.L
            if (r1 != 0) goto L_0x00e2
            androidx.constraintlayout.motion.widget.q r1 = r0.f3402g
            int[] r4 = r0.f3413r
            double[] r5 = r0.f3414s
            double[] r6 = r0.f3415t
            r17 = 0
            boolean r3 = r0.f3399d
            r2 = r14
            r18 = r3
            r3 = r21
            r12 = r7
            r7 = r17
            r8 = r18
            r1.x(r2, r3, r4, r5, r6, r7, r8)
            r0.f3399d = r15
            goto L_0x00e3
        L_0x00e2:
            r12 = r7
        L_0x00e3:
            int r1 = r0.G
            int r2 = androidx.constraintlayout.motion.widget.d.f3269f
            if (r1 == r2) goto L_0x0145
            android.view.View r1 = r0.H
            if (r1 != 0) goto L_0x00fb
            android.view.ViewParent r1 = r21.getParent()
            android.view.View r1 = (android.view.View) r1
            int r2 = r0.G
            android.view.View r1 = r1.findViewById(r2)
            r0.H = r1
        L_0x00fb:
            android.view.View r1 = r0.H
            if (r1 == 0) goto L_0x0145
            int r1 = r1.getTop()
            android.view.View r2 = r0.H
            int r2 = r2.getBottom()
            int r1 = r1 + r2
            float r1 = (float) r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            android.view.View r3 = r0.H
            int r3 = r3.getLeft()
            android.view.View r4 = r0.H
            int r4 = r4.getRight()
            int r3 = r3 + r4
            float r3 = (float) r3
            float r3 = r3 / r2
            int r2 = r21.getRight()
            int r4 = r21.getLeft()
            int r2 = r2 - r4
            if (r2 <= 0) goto L_0x0145
            int r2 = r21.getBottom()
            int r4 = r21.getTop()
            int r2 = r2 - r4
            if (r2 <= 0) goto L_0x0145
            int r2 = r21.getLeft()
            float r2 = (float) r2
            float r3 = r3 - r2
            int r2 = r21.getTop()
            float r2 = (float) r2
            float r1 = r1 - r2
            r11.setPivotX(r3)
            r11.setPivotY(r1)
        L_0x0145:
            java.util.HashMap<java.lang.String, r1.c> r1 = r0.C
            if (r1 == 0) goto L_0x0173
            java.util.Collection r1 = r1.values()
            java.util.Iterator r8 = r1.iterator()
        L_0x0151:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L_0x0173
            java.lang.Object r1 = r8.next()
            n1.j r1 = (n1.j) r1
            boolean r2 = r1 instanceof r1.c.d
            if (r2 == 0) goto L_0x0151
            double[] r2 = r0.f3415t
            int r3 = r2.length
            if (r3 <= r10) goto L_0x0151
            r1.c$d r1 = (r1.c.d) r1
            r4 = r2[r15]
            r6 = r2[r10]
            r2 = r21
            r3 = r14
            r1.h(r2, r3, r4, r6)
            goto L_0x0151
        L_0x0173:
            if (r9 == 0) goto L_0x0190
            double[] r1 = r0.f3415t
            r7 = r1[r15]
            r17 = r1[r10]
            r1 = r9
            r2 = r21
            r3 = r25
            r4 = r14
            r5 = r23
            r19 = 1
            r9 = r17
            boolean r1 = r1.j(r2, r3, r4, r5, r7, r9)
            r1 = r16 | r1
            r16 = r1
            goto L_0x0192
        L_0x0190:
            r19 = 1
        L_0x0192:
            r10 = 1
        L_0x0193:
            n1.b[] r1 = r0.f3406k
            int r2 = r1.length
            if (r10 >= r2) goto L_0x01b7
            r1 = r1[r10]
            float[] r2 = r0.f3419x
            r1.e(r12, r2)
            androidx.constraintlayout.motion.widget.q r1 = r0.f3402g
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.a> r1 = r1.f3514o
            java.lang.String[] r2 = r0.f3416u
            int r3 = r10 + -1
            r2 = r2[r3]
            java.lang.Object r1 = r1.get(r2)
            androidx.constraintlayout.widget.a r1 = (androidx.constraintlayout.widget.a) r1
            float[] r2 = r0.f3419x
            r1.a.b(r1, r11, r2)
            int r10 = r10 + 1
            goto L_0x0193
        L_0x01b7:
            androidx.constraintlayout.motion.widget.l r1 = r0.f3404i
            int r2 = r1.f3371b
            if (r2 != 0) goto L_0x01e1
            r2 = 0
            int r2 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r2 > 0) goto L_0x01c8
            int r1 = r1.f3372c
            r11.setVisibility(r1)
            goto L_0x01e1
        L_0x01c8:
            r2 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r2 < 0) goto L_0x01d6
            androidx.constraintlayout.motion.widget.l r1 = r0.f3405j
            int r1 = r1.f3372c
            r11.setVisibility(r1)
            goto L_0x01e1
        L_0x01d6:
            androidx.constraintlayout.motion.widget.l r2 = r0.f3405j
            int r2 = r2.f3372c
            int r1 = r1.f3372c
            if (r2 == r1) goto L_0x01e1
            r11.setVisibility(r15)
        L_0x01e1:
            androidx.constraintlayout.motion.widget.k[] r1 = r0.E
            if (r1 == 0) goto L_0x0247
            r1 = 0
        L_0x01e6:
            androidx.constraintlayout.motion.widget.k[] r2 = r0.E
            int r3 = r2.length
            if (r1 >= r3) goto L_0x0247
            r2 = r2[r1]
            r2.t(r14, r11)
            int r1 = r1 + 1
            goto L_0x01e6
        L_0x01f3:
            r19 = 1
            androidx.constraintlayout.motion.widget.q r1 = r0.f3402g
            float r2 = r1.f3504e
            androidx.constraintlayout.motion.widget.q r3 = r0.f3403h
            float r4 = r3.f3504e
            float r4 = r4 - r2
            float r4 = r4 * r14
            float r2 = r2 + r4
            float r4 = r1.f3505f
            float r5 = r3.f3505f
            float r5 = r5 - r4
            float r5 = r5 * r14
            float r4 = r4 + r5
            float r5 = r1.f3506g
            float r6 = r3.f3506g
            float r7 = r6 - r5
            float r7 = r7 * r14
            float r7 = r7 + r5
            float r1 = r1.f3507h
            float r3 = r3.f3507h
            float r8 = r3 - r1
            float r8 = r8 * r14
            float r8 = r8 + r1
            r9 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 + r9
            int r10 = (int) r2
            float r4 = r4 + r9
            int r9 = (int) r4
            float r2 = r2 + r7
            int r2 = (int) r2
            float r4 = r4 + r8
            int r4 = (int) r4
            int r7 = r2 - r10
            int r8 = r4 - r9
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x0235
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x0235
            boolean r1 = r0.f3399d
            if (r1 == 0) goto L_0x0244
        L_0x0235:
            r1 = 1073741824(0x40000000, float:2.0)
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r1)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r1)
            r11.measure(r3, r1)
            r0.f3399d = r15
        L_0x0244:
            r11.layout(r10, r9, r2, r4)
        L_0x0247:
            java.util.HashMap<java.lang.String, r1.b> r1 = r0.D
            if (r1 == 0) goto L_0x0276
            java.util.Collection r1 = r1.values()
            java.util.Iterator r8 = r1.iterator()
        L_0x0253:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L_0x0276
            java.lang.Object r1 = r8.next()
            r1.b r1 = (r1.b) r1
            boolean r2 = r1 instanceof r1.b.d
            if (r2 == 0) goto L_0x0272
            r1.b$d r1 = (r1.b.d) r1
            double[] r2 = r0.f3415t
            r4 = r2[r15]
            r6 = r2[r19]
            r2 = r21
            r3 = r14
            r1.j(r2, r3, r4, r6)
            goto L_0x0253
        L_0x0272:
            r1.i(r11, r14)
            goto L_0x0253
        L_0x0276:
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.m.q(android.view.View, float, long, n1.d):boolean");
    }

    public void r() {
        this.f3399d = true;
    }

    /* access modifiers changed from: package-private */
    public void s(View view) {
        q qVar = this.f3402g;
        qVar.f3502c = 0.0f;
        qVar.f3503d = 0.0f;
        this.L = true;
        qVar.v(view.getX(), view.getY(), (float) view.getWidth(), (float) view.getHeight());
        this.f3403h.v(view.getX(), view.getY(), (float) view.getWidth(), (float) view.getHeight());
        this.f3404i.n(view);
        this.f3405j.n(view);
    }

    public void t(View view) {
        this.f3397b = view;
        this.f3398c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            this.f3400e = ((ConstraintLayout.b) layoutParams).a();
        }
    }

    public String toString() {
        return " start: x: " + this.f3402g.f3504e + " y: " + this.f3402g.f3505f + " end: x: " + this.f3403h.f3504e + " y: " + this.f3403h.f3505f;
    }

    public void u(int i10, int i11, float f10, long j10) {
        ArrayList arrayList;
        String[] strArr;
        boolean z10;
        a aVar;
        int i12;
        d dVar;
        a aVar2;
        int i13;
        Integer num;
        c cVar;
        a aVar3;
        new HashSet();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashMap hashMap = new HashMap();
        int i14 = this.F;
        if (i14 != d.f3269f) {
            this.f3402g.f3510k = i14;
        }
        this.f3404i.l(this.f3405j, hashSet2);
        ArrayList<d> arrayList2 = this.A;
        if (arrayList2 != null) {
            Iterator<d> it = arrayList2.iterator();
            arrayList = null;
            while (it.hasNext()) {
                d next = it.next();
                if (next instanceof h) {
                    h hVar = (h) next;
                    p(new q(i10, i11, hVar, this.f3402g, this.f3403h));
                    int i15 = hVar.f3329g;
                    if (i15 != d.f3269f) {
                        this.f3401f = i15;
                    }
                } else if (next instanceof f) {
                    next.d(hashSet3);
                } else if (next instanceof j) {
                    next.d(hashSet);
                } else if (next instanceof k) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((k) next);
                } else {
                    next.f(hashMap);
                    next.d(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        char c10 = 0;
        if (arrayList != null) {
            this.E = (k[]) arrayList.toArray(new k[0]);
        }
        char c11 = 1;
        if (!hashSet2.isEmpty()) {
            this.C = new HashMap<>();
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (str.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str2 = str.split(",")[1];
                    Iterator<d> it3 = this.A.iterator();
                    while (it3.hasNext()) {
                        d next2 = it3.next();
                        HashMap<String, a> hashMap2 = next2.f3274e;
                        if (!(hashMap2 == null || (aVar3 = hashMap2.get(str2)) == null)) {
                            sparseArray.append(next2.f3270a, aVar3);
                        }
                    }
                    cVar = c.e(str, sparseArray);
                } else {
                    cVar = c.f(str);
                }
                if (cVar != null) {
                    cVar.c(str);
                    this.C.put(str, cVar);
                }
            }
            ArrayList<d> arrayList3 = this.A;
            if (arrayList3 != null) {
                Iterator<d> it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    d next3 = it4.next();
                    if (next3 instanceof e) {
                        next3.a(this.C);
                    }
                }
            }
            this.f3404i.a(this.C, 0);
            this.f3405j.a(this.C, 100);
            for (String next4 : this.C.keySet()) {
                if (!hashMap.containsKey(next4) || (num = (Integer) hashMap.get(next4)) == null) {
                    i13 = 0;
                } else {
                    i13 = num.intValue();
                }
                j jVar = this.C.get(next4);
                if (jVar != null) {
                    jVar.d(i13);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.B == null) {
                this.B = new HashMap<>();
            }
            Iterator it5 = hashSet.iterator();
            while (it5.hasNext()) {
                String str3 = (String) it5.next();
                if (!this.B.containsKey(str3)) {
                    if (str3.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str4 = str3.split(",")[1];
                        Iterator<d> it6 = this.A.iterator();
                        while (it6.hasNext()) {
                            d next5 = it6.next();
                            HashMap<String, a> hashMap3 = next5.f3274e;
                            if (!(hashMap3 == null || (aVar2 = hashMap3.get(str4)) == null)) {
                                sparseArray2.append(next5.f3270a, aVar2);
                            }
                        }
                        dVar = d.g(str3, sparseArray2);
                        long j11 = j10;
                    } else {
                        dVar = d.h(str3, j10);
                    }
                    if (dVar != null) {
                        dVar.d(str3);
                        this.B.put(str3, dVar);
                    }
                }
            }
            ArrayList<d> arrayList4 = this.A;
            if (arrayList4 != null) {
                Iterator<d> it7 = arrayList4.iterator();
                while (it7.hasNext()) {
                    d next6 = it7.next();
                    if (next6 instanceof j) {
                        ((j) next6).P(this.B);
                    }
                }
            }
            for (String next7 : this.B.keySet()) {
                if (hashMap.containsKey(next7)) {
                    i12 = ((Integer) hashMap.get(next7)).intValue();
                } else {
                    i12 = 0;
                }
                this.B.get(next7).e(i12);
            }
        }
        int i16 = 2;
        int size = this.f3420y.size() + 2;
        q[] qVarArr = new q[size];
        qVarArr[0] = this.f3402g;
        qVarArr[size - 1] = this.f3403h;
        if (this.f3420y.size() > 0 && this.f3401f == -1) {
            this.f3401f = 0;
        }
        Iterator<q> it8 = this.f3420y.iterator();
        int i17 = 1;
        while (it8.hasNext()) {
            qVarArr[i17] = it8.next();
            i17++;
        }
        HashSet hashSet4 = new HashSet();
        for (String next8 : this.f3403h.f3514o.keySet()) {
            if (this.f3402g.f3514o.containsKey(next8)) {
                if (!hashSet2.contains("CUSTOM," + next8)) {
                    hashSet4.add(next8);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.f3416u = strArr2;
        this.f3417v = new int[strArr2.length];
        int i18 = 0;
        while (true) {
            strArr = this.f3416u;
            if (i18 >= strArr.length) {
                break;
            }
            String str5 = strArr[i18];
            this.f3417v[i18] = 0;
            int i19 = 0;
            while (true) {
                if (i19 < size) {
                    if (qVarArr[i19].f3514o.containsKey(str5) && (aVar = qVarArr[i19].f3514o.get(str5)) != null) {
                        int[] iArr = this.f3417v;
                        iArr[i18] = iArr[i18] + aVar.g();
                        break;
                    }
                    i19++;
                } else {
                    break;
                }
            }
            i18++;
        }
        if (qVarArr[0].f3510k != d.f3269f) {
            z10 = true;
        } else {
            z10 = false;
        }
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i20 = 1; i20 < size; i20++) {
            qVarArr[i20].d(qVarArr[i20 - 1], zArr, this.f3416u, z10);
        }
        int i21 = 0;
        for (int i22 = 1; i22 < length; i22++) {
            if (zArr[i22]) {
                i21++;
            }
        }
        this.f3413r = new int[i21];
        int max = Math.max(2, i21);
        this.f3414s = new double[max];
        this.f3415t = new double[max];
        int i23 = 0;
        for (int i24 = 1; i24 < length; i24++) {
            if (zArr[i24]) {
                this.f3413r[i23] = i24;
                i23++;
            }
        }
        int[] iArr2 = new int[2];
        iArr2[1] = this.f3413r.length;
        iArr2[0] = size;
        double[][] dArr = (double[][]) Array.newInstance(Double.TYPE, iArr2);
        double[] dArr2 = new double[size];
        for (int i25 = 0; i25 < size; i25++) {
            qVarArr[i25].g(dArr[i25], this.f3413r);
            dArr2[i25] = (double) qVarArr[i25].f3502c;
        }
        int i26 = 0;
        while (true) {
            int[] iArr3 = this.f3413r;
            if (i26 >= iArr3.length) {
                break;
            }
            if (iArr3[i26] < q.f3499s.length) {
                String str6 = q.f3499s[this.f3413r[i26]] + " [";
                for (int i27 = 0; i27 < size; i27++) {
                    str6 = str6 + dArr[i27][i26];
                }
            }
            i26++;
        }
        this.f3406k = new n1.b[(this.f3416u.length + 1)];
        int i28 = 0;
        while (true) {
            String[] strArr3 = this.f3416u;
            if (i28 >= strArr3.length) {
                break;
            }
            String str7 = strArr3[i28];
            int i29 = 0;
            double[] dArr3 = null;
            int i30 = 0;
            double[][] dArr4 = null;
            while (i29 < size) {
                if (qVarArr[i29].q(str7)) {
                    if (dArr4 == null) {
                        dArr3 = new double[size];
                        int[] iArr4 = new int[i16];
                        iArr4[c11] = qVarArr[i29].o(str7);
                        iArr4[c10] = size;
                        dArr4 = (double[][]) Array.newInstance(Double.TYPE, iArr4);
                    }
                    q qVar = qVarArr[i29];
                    dArr3[i30] = (double) qVar.f3502c;
                    qVar.n(str7, dArr4[i30], 0);
                    i30++;
                }
                i29++;
                i16 = 2;
                c10 = 0;
                c11 = 1;
            }
            i28++;
            this.f3406k[i28] = n1.b.a(this.f3401f, Arrays.copyOf(dArr3, i30), (double[][]) Arrays.copyOf(dArr4, i30));
            i16 = 2;
            c10 = 0;
            c11 = 1;
        }
        this.f3406k[0] = n1.b.a(this.f3401f, dArr2, dArr);
        if (qVarArr[0].f3510k != d.f3269f) {
            int[] iArr5 = new int[size];
            double[] dArr5 = new double[size];
            int[] iArr6 = new int[2];
            iArr6[1] = 2;
            iArr6[0] = size;
            double[][] dArr6 = (double[][]) Array.newInstance(Double.TYPE, iArr6);
            for (int i31 = 0; i31 < size; i31++) {
                q qVar2 = qVarArr[i31];
                iArr5[i31] = qVar2.f3510k;
                dArr5[i31] = (double) qVar2.f3502c;
                double[] dArr7 = dArr6[i31];
                dArr7[0] = (double) qVar2.f3504e;
                dArr7[1] = (double) qVar2.f3505f;
            }
            this.f3407l = n1.b.b(iArr5, dArr5, dArr6);
        }
        float f11 = Float.NaN;
        this.D = new HashMap<>();
        if (this.A != null) {
            Iterator it9 = hashSet3.iterator();
            while (it9.hasNext()) {
                String str8 = (String) it9.next();
                b h10 = b.h(str8);
                if (h10 != null) {
                    if (h10.g() && Float.isNaN(f11)) {
                        f11 = n();
                    }
                    h10.e(str8);
                    this.D.put(str8, h10);
                }
            }
            Iterator<d> it10 = this.A.iterator();
            while (it10.hasNext()) {
                d next9 = it10.next();
                if (next9 instanceof f) {
                    ((f) next9).T(this.D);
                }
            }
            for (b f12 : this.D.values()) {
                f12.f(f11);
            }
        }
    }
}
