package n1;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    private b f12556a;

    /* renamed from: b  reason: collision with root package name */
    private b f12557b;

    /* renamed from: c  reason: collision with root package name */
    private String f12558c;

    /* renamed from: d  reason: collision with root package name */
    private int f12559d = 0;

    /* renamed from: e  reason: collision with root package name */
    private String f12560e = null;

    /* renamed from: f  reason: collision with root package name */
    public int f12561f = 0;

    /* renamed from: g  reason: collision with root package name */
    ArrayList<c> f12562g = new ArrayList<>();

    class a implements Comparator<c> {
        a() {
        }

        /* renamed from: a */
        public int compare(c cVar, c cVar2) {
            return Integer.compare(cVar.f12580a, cVar2.f12580a);
        }
    }

    static class b {

        /* renamed from: a  reason: collision with root package name */
        private final int f12564a;

        /* renamed from: b  reason: collision with root package name */
        h f12565b;

        /* renamed from: c  reason: collision with root package name */
        private final int f12566c = 0;

        /* renamed from: d  reason: collision with root package name */
        private final int f12567d = 1;

        /* renamed from: e  reason: collision with root package name */
        private final int f12568e = 2;

        /* renamed from: f  reason: collision with root package name */
        float[] f12569f;

        /* renamed from: g  reason: collision with root package name */
        double[] f12570g;

        /* renamed from: h  reason: collision with root package name */
        float[] f12571h;

        /* renamed from: i  reason: collision with root package name */
        float[] f12572i;

        /* renamed from: j  reason: collision with root package name */
        float[] f12573j;

        /* renamed from: k  reason: collision with root package name */
        float[] f12574k;

        /* renamed from: l  reason: collision with root package name */
        int f12575l;

        /* renamed from: m  reason: collision with root package name */
        b f12576m;

        /* renamed from: n  reason: collision with root package name */
        double[] f12577n;

        /* renamed from: o  reason: collision with root package name */
        double[] f12578o;

        /* renamed from: p  reason: collision with root package name */
        float f12579p;

        b(int i10, String str, int i11, int i12) {
            h hVar = new h();
            this.f12565b = hVar;
            this.f12575l = i10;
            this.f12564a = i11;
            hVar.e(i10, str);
            this.f12569f = new float[i12];
            this.f12570g = new double[i12];
            this.f12571h = new float[i12];
            this.f12572i = new float[i12];
            this.f12573j = new float[i12];
            this.f12574k = new float[i12];
        }

        public double a(float f10) {
            b bVar = this.f12576m;
            if (bVar != null) {
                bVar.d((double) f10, this.f12577n);
            } else {
                double[] dArr = this.f12577n;
                dArr[0] = (double) this.f12572i[0];
                dArr[1] = (double) this.f12573j[0];
                dArr[2] = (double) this.f12569f[0];
            }
            double[] dArr2 = this.f12577n;
            return dArr2[0] + (this.f12565b.c((double) f10, dArr2[1]) * this.f12577n[2]);
        }

        public void b(int i10, int i11, float f10, float f11, float f12, float f13) {
            this.f12570g[i10] = ((double) i11) / 100.0d;
            this.f12571h[i10] = f10;
            this.f12572i[i10] = f11;
            this.f12573j[i10] = f12;
            this.f12569f[i10] = f13;
        }

        public void c(float f10) {
            this.f12579p = f10;
            int length = this.f12570g.length;
            int[] iArr = new int[2];
            iArr[1] = 3;
            iArr[0] = length;
            double[][] dArr = (double[][]) Array.newInstance(Double.TYPE, iArr);
            float[] fArr = this.f12569f;
            this.f12577n = new double[(fArr.length + 2)];
            this.f12578o = new double[(fArr.length + 2)];
            if (this.f12570g[0] > 0.0d) {
                this.f12565b.a(0.0d, this.f12571h[0]);
            }
            double[] dArr2 = this.f12570g;
            int length2 = dArr2.length - 1;
            if (dArr2[length2] < 1.0d) {
                this.f12565b.a(1.0d, this.f12571h[length2]);
            }
            for (int i10 = 0; i10 < dArr.length; i10++) {
                double[] dArr3 = dArr[i10];
                dArr3[0] = (double) this.f12572i[i10];
                dArr3[1] = (double) this.f12573j[i10];
                dArr3[2] = (double) this.f12569f[i10];
                this.f12565b.a(this.f12570g[i10], this.f12571h[i10]);
            }
            this.f12565b.d();
            double[] dArr4 = this.f12570g;
            if (dArr4.length > 1) {
                this.f12576m = b.a(0, dArr4, dArr);
            } else {
                this.f12576m = null;
            }
        }
    }

    static class c {

        /* renamed from: a  reason: collision with root package name */
        int f12580a;

        /* renamed from: b  reason: collision with root package name */
        float f12581b;

        /* renamed from: c  reason: collision with root package name */
        float f12582c;

        /* renamed from: d  reason: collision with root package name */
        float f12583d;

        /* renamed from: e  reason: collision with root package name */
        float f12584e;

        public c(int i10, float f10, float f11, float f12, float f13) {
            this.f12580a = i10;
            this.f12581b = f13;
            this.f12582c = f11;
            this.f12583d = f10;
            this.f12584e = f12;
        }
    }

    public float a(float f10) {
        return (float) this.f12557b.a(f10);
    }

    /* access modifiers changed from: protected */
    public void b(Object obj) {
    }

    public void c(int i10, int i11, String str, int i12, float f10, float f11, float f12, float f13) {
        int i13 = i12;
        this.f12562g.add(new c(i10, f10, f11, f12, f13));
        if (i13 != -1) {
            this.f12561f = i13;
        }
        this.f12559d = i11;
        this.f12560e = str;
    }

    public void d(int i10, int i11, String str, int i12, float f10, float f11, float f12, float f13, Object obj) {
        int i13 = i12;
        this.f12562g.add(new c(i10, f10, f11, f12, f13));
        if (i13 != -1) {
            this.f12561f = i13;
        }
        this.f12559d = i11;
        b(obj);
        this.f12560e = str;
    }

    public void e(String str) {
        this.f12558c = str;
    }

    public void f(float f10) {
        int size = this.f12562g.size();
        if (size != 0) {
            Collections.sort(this.f12562g, new a());
            double[] dArr = new double[size];
            int[] iArr = new int[2];
            iArr[1] = 3;
            char c10 = 0;
            iArr[0] = size;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr);
            this.f12557b = new b(this.f12559d, this.f12560e, this.f12561f, size);
            Iterator<c> it = this.f12562g.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                c next = it.next();
                float f11 = next.f12583d;
                dArr[i10] = ((double) f11) * 0.01d;
                double[] dArr3 = dArr2[i10];
                float f12 = next.f12581b;
                dArr3[c10] = (double) f12;
                float f13 = next.f12582c;
                dArr3[1] = (double) f13;
                float f14 = next.f12584e;
                dArr3[2] = (double) f14;
                this.f12557b.b(i10, next.f12580a, f11, f13, f14, f12);
                i10++;
                c10 = 0;
            }
            this.f12557b.c(f10);
            this.f12556a = b.a(0, dArr, dArr2);
        }
    }

    public boolean g() {
        return this.f12561f == 1;
    }

    public String toString() {
        String str = this.f12558c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        Iterator<c> it = this.f12562g.iterator();
        while (it.hasNext()) {
            c next = it.next();
            str = str + "[" + next.f12580a + " , " + decimalFormat.format((double) next.f12581b) + "] ";
        }
        return str;
    }
}
