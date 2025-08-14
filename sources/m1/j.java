package m1;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Arrays;
import m1.b;

public class j implements b.a {

    /* renamed from: n  reason: collision with root package name */
    private static float f12306n = 0.001f;

    /* renamed from: a  reason: collision with root package name */
    private final int f12307a = -1;

    /* renamed from: b  reason: collision with root package name */
    private int f12308b = 16;

    /* renamed from: c  reason: collision with root package name */
    private int f12309c = 16;

    /* renamed from: d  reason: collision with root package name */
    int[] f12310d = new int[16];

    /* renamed from: e  reason: collision with root package name */
    int[] f12311e = new int[16];

    /* renamed from: f  reason: collision with root package name */
    int[] f12312f = new int[16];

    /* renamed from: g  reason: collision with root package name */
    float[] f12313g = new float[16];

    /* renamed from: h  reason: collision with root package name */
    int[] f12314h = new int[16];

    /* renamed from: i  reason: collision with root package name */
    int[] f12315i = new int[16];

    /* renamed from: j  reason: collision with root package name */
    int f12316j = 0;

    /* renamed from: k  reason: collision with root package name */
    int f12317k = -1;

    /* renamed from: l  reason: collision with root package name */
    private final b f12318l;

    /* renamed from: m  reason: collision with root package name */
    protected final c f12319m;

    j(b bVar, c cVar) {
        this.f12318l = bVar;
        this.f12319m = cVar;
        clear();
    }

    private void k(i iVar, int i10) {
        int[] iArr;
        int i11 = iVar.f12291c % this.f12309c;
        int[] iArr2 = this.f12310d;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f12311e;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                }
                i12 = i13;
            }
            iArr[i12] = i10;
        }
        this.f12311e[i10] = -1;
    }

    private void l(int i10, i iVar, float f10) {
        this.f12312f[i10] = iVar.f12291c;
        this.f12313g[i10] = f10;
        this.f12314h[i10] = -1;
        this.f12315i[i10] = -1;
        iVar.a(this.f12318l);
        iVar.f12301m++;
        this.f12316j++;
    }

    private int m() {
        for (int i10 = 0; i10 < this.f12308b; i10++) {
            if (this.f12312f[i10] == -1) {
                return i10;
            }
        }
        return -1;
    }

    private void n() {
        int i10 = this.f12308b * 2;
        this.f12312f = Arrays.copyOf(this.f12312f, i10);
        this.f12313g = Arrays.copyOf(this.f12313g, i10);
        this.f12314h = Arrays.copyOf(this.f12314h, i10);
        this.f12315i = Arrays.copyOf(this.f12315i, i10);
        this.f12311e = Arrays.copyOf(this.f12311e, i10);
        for (int i11 = this.f12308b; i11 < i10; i11++) {
            this.f12312f[i11] = -1;
            this.f12311e[i11] = -1;
        }
        this.f12308b = i10;
    }

    private void p(int i10, i iVar, float f10) {
        int m10 = m();
        l(m10, iVar, f10);
        if (i10 != -1) {
            this.f12314h[m10] = i10;
            int[] iArr = this.f12315i;
            iArr[m10] = iArr[i10];
            iArr[i10] = m10;
        } else {
            this.f12314h[m10] = -1;
            if (this.f12316j > 0) {
                this.f12315i[m10] = this.f12317k;
                this.f12317k = m10;
            } else {
                this.f12315i[m10] = -1;
            }
        }
        int i11 = this.f12315i[m10];
        if (i11 != -1) {
            this.f12314h[i11] = m10;
        }
        k(iVar, m10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void q(m1.i r6) {
        /*
            r5 = this;
            int r6 = r6.f12291c
            int r0 = r5.f12309c
            int r0 = r6 % r0
            int[] r1 = r5.f12310d
            r2 = r1[r0]
            r3 = -1
            if (r2 != r3) goto L_0x000e
            return
        L_0x000e:
            int[] r4 = r5.f12312f
            r4 = r4[r2]
            if (r4 != r6) goto L_0x001d
            int[] r6 = r5.f12311e
            r4 = r6[r2]
            r1[r0] = r4
            r6[r2] = r3
            goto L_0x0039
        L_0x001d:
            int[] r0 = r5.f12311e
            r1 = r0[r2]
            if (r1 == r3) goto L_0x002b
            int[] r4 = r5.f12312f
            r4 = r4[r1]
            if (r4 == r6) goto L_0x002b
            r2 = r1
            goto L_0x001d
        L_0x002b:
            if (r1 == r3) goto L_0x0039
            int[] r4 = r5.f12312f
            r4 = r4[r1]
            if (r4 != r6) goto L_0x0039
            r6 = r0[r1]
            r0[r2] = r6
            r0[r1] = r3
        L_0x0039:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.j.q(m1.i):void");
    }

    public i a(int i10) {
        int i11 = this.f12316j;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f12317k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return this.f12319m.f12249d[this.f12312f[i12]];
            }
            i12 = this.f12315i[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    public float b(b bVar, boolean z10) {
        float j10 = j(bVar.f12240a);
        g(bVar.f12240a, z10);
        j jVar = (j) bVar.f12244e;
        int e10 = jVar.e();
        int i10 = 0;
        int i11 = 0;
        while (i10 < e10) {
            int i12 = jVar.f12312f[i11];
            if (i12 != -1) {
                c(this.f12319m.f12249d[i12], jVar.f12313g[i11] * j10, z10);
                i10++;
            }
            i11++;
        }
        return j10;
    }

    public void c(i iVar, float f10, boolean z10) {
        float f11 = f12306n;
        if (f10 <= (-f11) || f10 >= f11) {
            int o10 = o(iVar);
            if (o10 == -1) {
                f(iVar, f10);
                return;
            }
            float[] fArr = this.f12313g;
            float f12 = fArr[o10] + f10;
            fArr[o10] = f12;
            float f13 = f12306n;
            if (f12 > (-f13) && f12 < f13) {
                fArr[o10] = 0.0f;
                g(iVar, z10);
            }
        }
    }

    public void clear() {
        int i10 = this.f12316j;
        for (int i11 = 0; i11 < i10; i11++) {
            i a10 = a(i11);
            if (a10 != null) {
                a10.g(this.f12318l);
            }
        }
        for (int i12 = 0; i12 < this.f12308b; i12++) {
            this.f12312f[i12] = -1;
            this.f12311e[i12] = -1;
        }
        for (int i13 = 0; i13 < this.f12309c; i13++) {
            this.f12310d[i13] = -1;
        }
        this.f12316j = 0;
        this.f12317k = -1;
    }

    public boolean d(i iVar) {
        return o(iVar) != -1;
    }

    public int e() {
        return this.f12316j;
    }

    public void f(i iVar, float f10) {
        float f11 = f12306n;
        if (f10 <= (-f11) || f10 >= f11) {
            if (this.f12316j == 0) {
                l(0, iVar, f10);
                k(iVar, 0);
                this.f12317k = 0;
                return;
            }
            int o10 = o(iVar);
            if (o10 != -1) {
                this.f12313g[o10] = f10;
                return;
            }
            if (this.f12316j + 1 >= this.f12308b) {
                n();
            }
            int i10 = this.f12316j;
            int i11 = this.f12317k;
            int i12 = -1;
            for (int i13 = 0; i13 < i10; i13++) {
                int i14 = this.f12312f[i11];
                int i15 = iVar.f12291c;
                if (i14 == i15) {
                    this.f12313g[i11] = f10;
                    return;
                }
                if (i14 < i15) {
                    i12 = i11;
                }
                i11 = this.f12315i[i11];
                if (i11 == -1) {
                    break;
                }
            }
            p(i12, iVar, f10);
            return;
        }
        g(iVar, true);
    }

    public float g(i iVar, boolean z10) {
        int o10 = o(iVar);
        if (o10 == -1) {
            return 0.0f;
        }
        q(iVar);
        float f10 = this.f12313g[o10];
        if (this.f12317k == o10) {
            this.f12317k = this.f12315i[o10];
        }
        this.f12312f[o10] = -1;
        int[] iArr = this.f12314h;
        int i10 = iArr[o10];
        if (i10 != -1) {
            int[] iArr2 = this.f12315i;
            iArr2[i10] = iArr2[o10];
        }
        int i11 = this.f12315i[o10];
        if (i11 != -1) {
            iArr[i11] = iArr[o10];
        }
        this.f12316j--;
        iVar.f12301m--;
        if (z10) {
            iVar.g(this.f12318l);
        }
        return f10;
    }

    public float h(int i10) {
        int i11 = this.f12316j;
        int i12 = this.f12317k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f12313g[i12];
            }
            i12 = this.f12315i[i12];
            if (i12 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    public void i(float f10) {
        int i10 = this.f12316j;
        int i11 = this.f12317k;
        int i12 = 0;
        while (i12 < i10) {
            float[] fArr = this.f12313g;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.f12315i[i11];
            if (i11 != -1) {
                i12++;
            } else {
                return;
            }
        }
    }

    public void invert() {
        int i10 = this.f12316j;
        int i11 = this.f12317k;
        int i12 = 0;
        while (i12 < i10) {
            float[] fArr = this.f12313g;
            fArr[i11] = fArr[i11] * -1.0f;
            i11 = this.f12315i[i11];
            if (i11 != -1) {
                i12++;
            } else {
                return;
            }
        }
    }

    public float j(i iVar) {
        int o10 = o(iVar);
        if (o10 != -1) {
            return this.f12313g[o10];
        }
        return 0.0f;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0032 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int o(m1.i r4) {
        /*
            r3 = this;
            int r0 = r3.f12316j
            r1 = -1
            if (r0 == 0) goto L_0x0033
            if (r4 != 0) goto L_0x0008
            goto L_0x0033
        L_0x0008:
            int r4 = r4.f12291c
            int r0 = r3.f12309c
            int r0 = r4 % r0
            int[] r2 = r3.f12310d
            r0 = r2[r0]
            if (r0 != r1) goto L_0x0015
            return r1
        L_0x0015:
            int[] r2 = r3.f12312f
            r2 = r2[r0]
            if (r2 != r4) goto L_0x001c
            return r0
        L_0x001c:
            int[] r2 = r3.f12311e
            r0 = r2[r0]
            if (r0 == r1) goto L_0x0029
            int[] r2 = r3.f12312f
            r2 = r2[r0]
            if (r2 == r4) goto L_0x0029
            goto L_0x001c
        L_0x0029:
            if (r0 != r1) goto L_0x002c
            return r1
        L_0x002c:
            int[] r2 = r3.f12312f
            r2 = r2[r0]
            if (r2 != r4) goto L_0x0033
            return r0
        L_0x0033:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.j.o(m1.i):int");
    }

    public String toString() {
        String str;
        String str2;
        String str3 = hashCode() + " { ";
        int i10 = this.f12316j;
        for (int i11 = 0; i11 < i10; i11++) {
            i a10 = a(i11);
            if (a10 != null) {
                String str4 = str3 + a10 + " = " + h(i11) + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
                int o10 = o(a10);
                String str5 = str4 + "[p: ";
                if (this.f12314h[o10] != -1) {
                    str = str5 + this.f12319m.f12249d[this.f12312f[this.f12314h[o10]]];
                } else {
                    str = str5 + "none";
                }
                String str6 = str + ", n: ";
                if (this.f12315i[o10] != -1) {
                    str2 = str6 + this.f12319m.f12249d[this.f12312f[this.f12315i[o10]]];
                } else {
                    str2 = str6 + "none";
                }
                str3 = str2 + "]";
            }
        }
        return str3 + " }";
    }
}
