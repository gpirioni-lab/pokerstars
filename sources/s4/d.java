package s4;

import java.util.Arrays;
import x4.k;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private final float[] f14794a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f14795b;

    public d(float[] fArr, int[] iArr) {
        this.f14794a = fArr;
        this.f14795b = iArr;
    }

    private int b(float f10) {
        int binarySearch = Arrays.binarySearch(this.f14794a, f10);
        if (binarySearch >= 0) {
            return this.f14795b[binarySearch];
        }
        int i10 = -(binarySearch + 1);
        if (i10 == 0) {
            return this.f14795b[0];
        }
        int[] iArr = this.f14795b;
        if (i10 == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.f14794a;
        int i11 = i10 - 1;
        float f11 = fArr[i11];
        return x4.d.c((f10 - f11) / (fArr[i10] - f11), iArr[i11], iArr[i10]);
    }

    public d a(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            iArr[i10] = b(fArr[i10]);
        }
        return new d(fArr, iArr);
    }

    public int[] c() {
        return this.f14795b;
    }

    public float[] d() {
        return this.f14794a;
    }

    public int e() {
        return this.f14795b.length;
    }

    public void f(d dVar, d dVar2, float f10) {
        if (dVar.f14795b.length == dVar2.f14795b.length) {
            for (int i10 = 0; i10 < dVar.f14795b.length; i10++) {
                this.f14794a[i10] = k.i(dVar.f14794a[i10], dVar2.f14794a[i10], f10);
                this.f14795b[i10] = x4.d.c(f10, dVar.f14795b[i10], dVar2.f14795b[i10]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + dVar.f14795b.length + " vs " + dVar2.f14795b.length + ")");
    }
}
