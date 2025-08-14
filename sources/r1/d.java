package r1;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.p;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public abstract class d extends n1.l {

    static class a extends d {
        a() {
        }

        public boolean i(View view, float f10, long j10, n1.d dVar) {
            view.setAlpha(f(f10, j10, view, dVar));
            return this.f12619h;
        }
    }

    public static class b extends d {

        /* renamed from: l  reason: collision with root package name */
        String f14198l;

        /* renamed from: m  reason: collision with root package name */
        SparseArray<androidx.constraintlayout.widget.a> f14199m;

        /* renamed from: n  reason: collision with root package name */
        SparseArray<float[]> f14200n = new SparseArray<>();

        /* renamed from: o  reason: collision with root package name */
        float[] f14201o;

        /* renamed from: p  reason: collision with root package name */
        float[] f14202p;

        public b(String str, SparseArray<androidx.constraintlayout.widget.a> sparseArray) {
            this.f14198l = str.split(",")[1];
            this.f14199m = sparseArray;
        }

        public void b(int i10, float f10, float f11, int i11, float f12) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        public void e(int i10) {
            int size = this.f14199m.size();
            int g10 = this.f14199m.valueAt(0).g();
            double[] dArr = new double[size];
            int i11 = g10 + 2;
            this.f14201o = new float[i11];
            this.f14202p = new float[g10];
            int[] iArr = new int[2];
            iArr[1] = i11;
            iArr[0] = size;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr);
            for (int i12 = 0; i12 < size; i12++) {
                int keyAt = this.f14199m.keyAt(i12);
                float[] valueAt = this.f14200n.valueAt(i12);
                dArr[i12] = ((double) keyAt) * 0.01d;
                this.f14199m.valueAt(i12).f(this.f14201o);
                int i13 = 0;
                while (true) {
                    float[] fArr = this.f14201o;
                    if (i13 >= fArr.length) {
                        break;
                    }
                    dArr2[i12][i13] = (double) fArr[i13];
                    i13++;
                }
                double[] dArr3 = dArr2[i12];
                dArr3[g10] = (double) valueAt[0];
                dArr3[g10 + 1] = (double) valueAt[1];
            }
            this.f12612a = n1.b.a(i10, dArr, dArr2);
        }

        public boolean i(View view, float f10, long j10, n1.d dVar) {
            boolean z10;
            View view2 = view;
            long j11 = j10;
            this.f12612a.e((double) f10, this.f14201o);
            float[] fArr = this.f14201o;
            float f11 = fArr[fArr.length - 2];
            float f12 = fArr[fArr.length - 1];
            long j12 = j11 - this.f12620i;
            if (Float.isNaN(this.f12621j)) {
                float a10 = dVar.a(view2, this.f14198l, 0);
                this.f12621j = a10;
                if (Float.isNaN(a10)) {
                    this.f12621j = 0.0f;
                }
            }
            float f13 = (float) ((((double) this.f12621j) + ((((double) j12) * 1.0E-9d) * ((double) f11))) % 1.0d);
            this.f12621j = f13;
            this.f12620i = j11;
            float a11 = a(f13);
            this.f12619h = false;
            int i10 = 0;
            while (true) {
                float[] fArr2 = this.f14202p;
                if (i10 >= fArr2.length) {
                    break;
                }
                boolean z11 = this.f12619h;
                float f14 = this.f14201o[i10];
                if (((double) f14) != 0.0d) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                this.f12619h = z11 | z10;
                fArr2[i10] = (f14 * a11) + f12;
                i10++;
            }
            a.b(this.f14199m.valueAt(0), view2, this.f14202p);
            if (f11 != 0.0f) {
                this.f12619h = true;
            }
            return this.f12619h;
        }

        public void j(int i10, androidx.constraintlayout.widget.a aVar, float f10, int i11, float f11) {
            this.f14199m.append(i10, aVar);
            this.f14200n.append(i10, new float[]{f10, f11});
            this.f12613b = Math.max(this.f12613b, i11);
        }
    }

    static class c extends d {
        c() {
        }

        public boolean i(View view, float f10, long j10, n1.d dVar) {
            view.setElevation(f(f10, j10, view, dVar));
            return this.f12619h;
        }
    }

    /* renamed from: r1.d$d  reason: collision with other inner class name */
    public static class C0196d extends d {
        public boolean i(View view, float f10, long j10, n1.d dVar) {
            return this.f12619h;
        }

        public boolean j(View view, n1.d dVar, float f10, long j10, double d10, double d11) {
            view.setRotation(f(f10, j10, view, dVar) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
            return this.f12619h;
        }
    }

    static class e extends d {

        /* renamed from: l  reason: collision with root package name */
        boolean f14203l = false;

        e() {
        }

        public boolean i(View view, float f10, long j10, n1.d dVar) {
            View view2 = view;
            if (view2 instanceof p) {
                ((p) view2).setProgress(f(f10, j10, view, dVar));
            } else if (this.f14203l) {
                return false;
            } else {
                Method method = null;
                try {
                    method = view.getClass().getMethod("setProgress", new Class[]{Float.TYPE});
                } catch (NoSuchMethodException unused) {
                    this.f14203l = true;
                }
                Method method2 = method;
                if (method2 != null) {
                    try {
                        method2.invoke(view, new Object[]{Float.valueOf(f(f10, j10, view, dVar))});
                    } catch (IllegalAccessException e10) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e10);
                    } catch (InvocationTargetException e11) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e11);
                    }
                }
            }
            return this.f12619h;
        }
    }

    static class f extends d {
        f() {
        }

        public boolean i(View view, float f10, long j10, n1.d dVar) {
            view.setRotation(f(f10, j10, view, dVar));
            return this.f12619h;
        }
    }

    static class g extends d {
        g() {
        }

        public boolean i(View view, float f10, long j10, n1.d dVar) {
            view.setRotationX(f(f10, j10, view, dVar));
            return this.f12619h;
        }
    }

    static class h extends d {
        h() {
        }

        public boolean i(View view, float f10, long j10, n1.d dVar) {
            view.setRotationY(f(f10, j10, view, dVar));
            return this.f12619h;
        }
    }

    static class i extends d {
        i() {
        }

        public boolean i(View view, float f10, long j10, n1.d dVar) {
            view.setScaleX(f(f10, j10, view, dVar));
            return this.f12619h;
        }
    }

    static class j extends d {
        j() {
        }

        public boolean i(View view, float f10, long j10, n1.d dVar) {
            view.setScaleY(f(f10, j10, view, dVar));
            return this.f12619h;
        }
    }

    static class k extends d {
        k() {
        }

        public boolean i(View view, float f10, long j10, n1.d dVar) {
            view.setTranslationX(f(f10, j10, view, dVar));
            return this.f12619h;
        }
    }

    static class l extends d {
        l() {
        }

        public boolean i(View view, float f10, long j10, n1.d dVar) {
            view.setTranslationY(f(f10, j10, view, dVar));
            return this.f12619h;
        }
    }

    static class m extends d {
        m() {
        }

        public boolean i(View view, float f10, long j10, n1.d dVar) {
            view.setTranslationZ(f(f10, j10, view, dVar));
            return this.f12619h;
        }
    }

    public static d g(String str, SparseArray<androidx.constraintlayout.widget.a> sparseArray) {
        return new b(str, sparseArray);
    }

    public static d h(String str, long j10) {
        d dVar;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c10 = 3;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c10 = 4;
                    break;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    c10 = 5;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c10 = 6;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c10 = 7;
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c10 = 8;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c10 = 9;
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c10 = 10;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c10 = 11;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                dVar = new g();
                break;
            case 1:
                dVar = new h();
                break;
            case 2:
                dVar = new k();
                break;
            case 3:
                dVar = new l();
                break;
            case 4:
                dVar = new m();
                break;
            case 5:
                dVar = new e();
                break;
            case 6:
                dVar = new i();
                break;
            case 7:
                dVar = new j();
                break;
            case 8:
                dVar = new f();
                break;
            case 9:
                dVar = new c();
                break;
            case 10:
                dVar = new C0196d();
                break;
            case 11:
                dVar = new a();
                break;
            default:
                return null;
        }
        dVar.c(j10);
        return dVar;
    }

    public float f(float f10, long j10, View view, n1.d dVar) {
        boolean z10;
        long j11 = j10;
        View view2 = view;
        n1.d dVar2 = dVar;
        this.f12612a.e((double) f10, this.f12618g);
        float[] fArr = this.f12618g;
        float f11 = fArr[1];
        int i10 = (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1));
        if (i10 == 0) {
            this.f12619h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f12621j)) {
            float a10 = dVar2.a(view2, this.f12617f, 0);
            this.f12621j = a10;
            if (Float.isNaN(a10)) {
                this.f12621j = 0.0f;
            }
        }
        float f12 = (float) ((((double) this.f12621j) + ((((double) (j11 - this.f12620i)) * 1.0E-9d) * ((double) f11))) % 1.0d);
        this.f12621j = f12;
        dVar2.b(view2, this.f12617f, 0, f12);
        this.f12620i = j11;
        float f13 = this.f12618g[0];
        float a11 = (a(this.f12621j) * f13) + this.f12618g[2];
        if (f13 == 0.0f && i10 == 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.f12619h = z10;
        return a11;
    }

    public abstract boolean i(View view, float f10, long j10, n1.d dVar);
}
