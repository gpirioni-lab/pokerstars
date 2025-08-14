package m1;

import java.util.Arrays;
import java.util.HashSet;

public class i implements Comparable<i> {

    /* renamed from: r  reason: collision with root package name */
    private static int f12288r = 1;

    /* renamed from: a  reason: collision with root package name */
    public boolean f12289a;

    /* renamed from: b  reason: collision with root package name */
    private String f12290b;

    /* renamed from: c  reason: collision with root package name */
    public int f12291c = -1;

    /* renamed from: d  reason: collision with root package name */
    int f12292d = -1;

    /* renamed from: e  reason: collision with root package name */
    public int f12293e = 0;

    /* renamed from: f  reason: collision with root package name */
    public float f12294f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f12295g = false;

    /* renamed from: h  reason: collision with root package name */
    float[] f12296h = new float[9];

    /* renamed from: i  reason: collision with root package name */
    float[] f12297i = new float[9];

    /* renamed from: j  reason: collision with root package name */
    a f12298j;

    /* renamed from: k  reason: collision with root package name */
    b[] f12299k = new b[16];

    /* renamed from: l  reason: collision with root package name */
    int f12300l = 0;

    /* renamed from: m  reason: collision with root package name */
    public int f12301m = 0;

    /* renamed from: n  reason: collision with root package name */
    boolean f12302n = false;

    /* renamed from: o  reason: collision with root package name */
    int f12303o = -1;

    /* renamed from: p  reason: collision with root package name */
    float f12304p = 0.0f;

    /* renamed from: q  reason: collision with root package name */
    HashSet<b> f12305q = null;

    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(a aVar, String str) {
        this.f12298j = aVar;
    }

    static void d() {
        f12288r++;
    }

    public final void a(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.f12300l;
            if (i10 >= i11) {
                b[] bVarArr = this.f12299k;
                if (i11 >= bVarArr.length) {
                    this.f12299k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f12299k;
                int i12 = this.f12300l;
                bVarArr2[i12] = bVar;
                this.f12300l = i12 + 1;
                return;
            } else if (this.f12299k[i10] != bVar) {
                i10++;
            } else {
                return;
            }
        }
    }

    /* renamed from: c */
    public int compareTo(i iVar) {
        return this.f12291c - iVar.f12291c;
    }

    public final void g(b bVar) {
        int i10 = this.f12300l;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f12299k[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f12299k;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.f12300l--;
                return;
            }
            i11++;
        }
    }

    public void l() {
        this.f12290b = null;
        this.f12298j = a.UNKNOWN;
        this.f12293e = 0;
        this.f12291c = -1;
        this.f12292d = -1;
        this.f12294f = 0.0f;
        this.f12295g = false;
        this.f12302n = false;
        this.f12303o = -1;
        this.f12304p = 0.0f;
        int i10 = this.f12300l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f12299k[i11] = null;
        }
        this.f12300l = 0;
        this.f12301m = 0;
        this.f12289a = false;
        Arrays.fill(this.f12297i, 0.0f);
    }

    public void m(d dVar, float f10) {
        this.f12294f = f10;
        this.f12295g = true;
        this.f12302n = false;
        this.f12303o = -1;
        this.f12304p = 0.0f;
        int i10 = this.f12300l;
        this.f12292d = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f12299k[i11].A(dVar, this, false);
        }
        this.f12300l = 0;
    }

    public void n(a aVar, String str) {
        this.f12298j = aVar;
    }

    public final void o(d dVar, b bVar) {
        int i10 = this.f12300l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f12299k[i11].B(dVar, bVar, false);
        }
        this.f12300l = 0;
    }

    public String toString() {
        if (this.f12290b != null) {
            return "" + this.f12290b;
        }
        return "" + this.f12291c;
    }
}
