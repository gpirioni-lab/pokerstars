package m1;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Arrays;
import java.util.Comparator;
import m1.b;

public class h extends b {

    /* renamed from: g  reason: collision with root package name */
    private int f12278g = 128;

    /* renamed from: h  reason: collision with root package name */
    private i[] f12279h = new i[128];

    /* renamed from: i  reason: collision with root package name */
    private i[] f12280i = new i[128];

    /* renamed from: j  reason: collision with root package name */
    private int f12281j = 0;

    /* renamed from: k  reason: collision with root package name */
    b f12282k = new b(this);

    /* renamed from: l  reason: collision with root package name */
    c f12283l;

    class a implements Comparator<i> {
        a() {
        }

        /* renamed from: a */
        public int compare(i iVar, i iVar2) {
            return iVar.f12291c - iVar2.f12291c;
        }
    }

    class b {

        /* renamed from: a  reason: collision with root package name */
        i f12285a;

        /* renamed from: b  reason: collision with root package name */
        h f12286b;

        public b(h hVar) {
            this.f12286b = hVar;
        }

        public boolean a(i iVar, float f10) {
            boolean z10 = true;
            if (this.f12285a.f12289a) {
                for (int i10 = 0; i10 < 9; i10++) {
                    float[] fArr = this.f12285a.f12297i;
                    float f11 = fArr[i10] + (iVar.f12297i[i10] * f10);
                    fArr[i10] = f11;
                    if (Math.abs(f11) < 1.0E-4f) {
                        this.f12285a.f12297i[i10] = 0.0f;
                    } else {
                        z10 = false;
                    }
                }
                if (z10) {
                    h.this.G(this.f12285a);
                }
                return false;
            }
            for (int i11 = 0; i11 < 9; i11++) {
                float f12 = iVar.f12297i[i11];
                if (f12 != 0.0f) {
                    float f13 = f12 * f10;
                    if (Math.abs(f13) < 1.0E-4f) {
                        f13 = 0.0f;
                    }
                    this.f12285a.f12297i[i11] = f13;
                } else {
                    this.f12285a.f12297i[i11] = 0.0f;
                }
            }
            return true;
        }

        public void b(i iVar) {
            this.f12285a = iVar;
        }

        public final boolean c() {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = this.f12285a.f12297i[i10];
                if (f10 > 0.0f) {
                    return false;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean d(i iVar) {
            int i10 = 8;
            while (true) {
                if (i10 < 0) {
                    break;
                }
                float f10 = iVar.f12297i[i10];
                float f11 = this.f12285a.f12297i[i10];
                if (f11 == f10) {
                    i10--;
                } else if (f11 < f10) {
                    return true;
                }
            }
            return false;
        }

        public void e() {
            Arrays.fill(this.f12285a.f12297i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f12285a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    str = str + this.f12285a.f12297i[i10] + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
                }
            }
            return str + "] " + this.f12285a;
        }
    }

    public h(c cVar) {
        super(cVar);
        this.f12283l = cVar;
    }

    private final void F(i iVar) {
        int i10;
        int i11 = this.f12281j + 1;
        i[] iVarArr = this.f12279h;
        if (i11 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f12279h = iVarArr2;
            this.f12280i = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f12279h;
        int i12 = this.f12281j;
        iVarArr3[i12] = iVar;
        int i13 = i12 + 1;
        this.f12281j = i13;
        if (i13 > 1 && iVarArr3[i13 - 1].f12291c > iVar.f12291c) {
            int i14 = 0;
            while (true) {
                i10 = this.f12281j;
                if (i14 >= i10) {
                    break;
                }
                this.f12280i[i14] = this.f12279h[i14];
                i14++;
            }
            Arrays.sort(this.f12280i, 0, i10, new a());
            for (int i15 = 0; i15 < this.f12281j; i15++) {
                this.f12279h[i15] = this.f12280i[i15];
            }
        }
        iVar.f12289a = true;
        iVar.a(this);
    }

    /* access modifiers changed from: private */
    public final void G(i iVar) {
        int i10 = 0;
        while (i10 < this.f12281j) {
            if (this.f12279h[i10] == iVar) {
                while (true) {
                    int i11 = this.f12281j;
                    if (i10 < i11 - 1) {
                        i[] iVarArr = this.f12279h;
                        int i12 = i10 + 1;
                        iVarArr[i10] = iVarArr[i12];
                        i10 = i12;
                    } else {
                        this.f12281j = i11 - 1;
                        iVar.f12289a = false;
                        return;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    public void B(d dVar, b bVar, boolean z10) {
        i iVar = bVar.f12240a;
        if (iVar != null) {
            b.a aVar = bVar.f12244e;
            int e10 = aVar.e();
            for (int i10 = 0; i10 < e10; i10++) {
                i a10 = aVar.a(i10);
                float h10 = aVar.h(i10);
                this.f12282k.b(a10);
                if (this.f12282k.a(iVar, h10)) {
                    F(a10);
                }
                this.f12241b += bVar.f12241b * h10;
            }
            G(iVar);
        }
    }

    public i a(d dVar, boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f12281j; i11++) {
            i iVar = this.f12279h[i11];
            if (!zArr[iVar.f12291c]) {
                this.f12282k.b(iVar);
                if (i10 == -1) {
                    if (!this.f12282k.c()) {
                    }
                } else if (!this.f12282k.d(this.f12279h[i10])) {
                }
                i10 = i11;
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f12279h[i10];
    }

    public void c(i iVar) {
        this.f12282k.b(iVar);
        this.f12282k.e();
        iVar.f12297i[iVar.f12293e] = 1.0f;
        F(iVar);
    }

    public void clear() {
        this.f12281j = 0;
        this.f12241b = 0.0f;
    }

    public boolean isEmpty() {
        return this.f12281j == 0;
    }

    public String toString() {
        String str = "" + " goal -> (" + this.f12241b + ") : ";
        for (int i10 = 0; i10 < this.f12281j; i10++) {
            this.f12282k.b(this.f12279h[i10]);
            str = str + this.f12282k + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
        }
        return str;
    }
}
