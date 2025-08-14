package n1;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

public abstract class j {

    /* renamed from: a  reason: collision with root package name */
    protected b f12605a;

    /* renamed from: b  reason: collision with root package name */
    protected int[] f12606b = new int[10];

    /* renamed from: c  reason: collision with root package name */
    protected float[] f12607c = new float[10];

    /* renamed from: d  reason: collision with root package name */
    private int f12608d;

    /* renamed from: e  reason: collision with root package name */
    private String f12609e;

    private static class a {
        static void a(int[] iArr, float[] fArr, int i10, int i11) {
            int[] iArr2 = new int[(iArr.length + 10)];
            iArr2[0] = i11;
            iArr2[1] = i10;
            int i12 = 2;
            while (i12 > 0) {
                int i13 = i12 - 1;
                int i14 = iArr2[i13];
                i12 = i13 - 1;
                int i15 = iArr2[i12];
                if (i14 < i15) {
                    int b10 = b(iArr, fArr, i14, i15);
                    int i16 = i12 + 1;
                    iArr2[i12] = b10 - 1;
                    int i17 = i16 + 1;
                    iArr2[i16] = i14;
                    int i18 = i17 + 1;
                    iArr2[i17] = i15;
                    i12 = i18 + 1;
                    iArr2[i18] = b10 + 1;
                }
            }
        }

        private static int b(int[] iArr, float[] fArr, int i10, int i11) {
            int i12 = iArr[i11];
            int i13 = i10;
            while (i10 < i11) {
                if (iArr[i10] <= i12) {
                    c(iArr, fArr, i13, i10);
                    i13++;
                }
                i10++;
            }
            c(iArr, fArr, i13, i11);
            return i13;
        }

        private static void c(int[] iArr, float[] fArr, int i10, int i11) {
            int i12 = iArr[i10];
            iArr[i10] = iArr[i11];
            iArr[i11] = i12;
            float f10 = fArr[i10];
            fArr[i10] = fArr[i11];
            fArr[i11] = f10;
        }
    }

    public float a(float f10) {
        return (float) this.f12605a.c((double) f10, 0);
    }

    public void b(int i10, float f10) {
        int[] iArr = this.f12606b;
        if (iArr.length < this.f12608d + 1) {
            this.f12606b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f12607c;
            this.f12607c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f12606b;
        int i11 = this.f12608d;
        iArr2[i11] = i10;
        this.f12607c[i11] = f10;
        this.f12608d = i11 + 1;
    }

    public void c(String str) {
        this.f12609e = str;
    }

    public void d(int i10) {
        int i11 = this.f12608d;
        if (i11 != 0) {
            a.a(this.f12606b, this.f12607c, 0, i11 - 1);
            int i12 = 1;
            for (int i13 = 1; i13 < this.f12608d; i13++) {
                int[] iArr = this.f12606b;
                if (iArr[i13 - 1] != iArr[i13]) {
                    i12++;
                }
            }
            double[] dArr = new double[i12];
            int[] iArr2 = new int[2];
            iArr2[1] = 1;
            iArr2[0] = i12;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr2);
            int i14 = 0;
            for (int i15 = 0; i15 < this.f12608d; i15++) {
                if (i15 > 0) {
                    int[] iArr3 = this.f12606b;
                    if (iArr3[i15] == iArr3[i15 - 1]) {
                    }
                }
                dArr[i14] = ((double) this.f12606b[i15]) * 0.01d;
                dArr2[i14][0] = (double) this.f12607c[i15];
                i14++;
            }
            this.f12605a = b.a(i10, dArr, dArr2);
        }
    }

    public String toString() {
        String str = this.f12609e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i10 = 0; i10 < this.f12608d; i10++) {
            str = str + "[" + this.f12606b[i10] + " , " + decimalFormat.format((double) this.f12607c[i10]) + "] ";
        }
        return str;
    }
}
