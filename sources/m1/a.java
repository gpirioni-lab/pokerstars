package m1;

import java.util.Arrays;
import m1.b;

public class a implements b.a {

    /* renamed from: l  reason: collision with root package name */
    private static float f12228l = 0.001f;

    /* renamed from: a  reason: collision with root package name */
    int f12229a = 0;

    /* renamed from: b  reason: collision with root package name */
    private final b f12230b;

    /* renamed from: c  reason: collision with root package name */
    protected final c f12231c;

    /* renamed from: d  reason: collision with root package name */
    private int f12232d = 8;

    /* renamed from: e  reason: collision with root package name */
    private i f12233e = null;

    /* renamed from: f  reason: collision with root package name */
    private int[] f12234f = new int[8];

    /* renamed from: g  reason: collision with root package name */
    private int[] f12235g = new int[8];

    /* renamed from: h  reason: collision with root package name */
    private float[] f12236h = new float[8];

    /* renamed from: i  reason: collision with root package name */
    private int f12237i = -1;

    /* renamed from: j  reason: collision with root package name */
    private int f12238j = -1;

    /* renamed from: k  reason: collision with root package name */
    private boolean f12239k = false;

    a(b bVar, c cVar) {
        this.f12230b = bVar;
        this.f12231c = cVar;
    }

    public i a(int i10) {
        int i11 = this.f12237i;
        int i12 = 0;
        while (i11 != -1 && i12 < this.f12229a) {
            if (i12 == i10) {
                return this.f12231c.f12249d[this.f12234f[i11]];
            }
            i11 = this.f12235g[i11];
            i12++;
        }
        return null;
    }

    public float b(b bVar, boolean z10) {
        float j10 = j(bVar.f12240a);
        g(bVar.f12240a, z10);
        b.a aVar = bVar.f12244e;
        int e10 = aVar.e();
        for (int i10 = 0; i10 < e10; i10++) {
            i a10 = aVar.a(i10);
            c(a10, aVar.j(a10) * j10, z10);
        }
        return j10;
    }

    public void c(i iVar, float f10, boolean z10) {
        float f11 = f12228l;
        if (f10 <= (-f11) || f10 >= f11) {
            int i10 = this.f12237i;
            if (i10 == -1) {
                this.f12237i = 0;
                this.f12236h[0] = f10;
                this.f12234f[0] = iVar.f12291c;
                this.f12235g[0] = -1;
                iVar.f12301m++;
                iVar.a(this.f12230b);
                this.f12229a++;
                if (!this.f12239k) {
                    int i11 = this.f12238j + 1;
                    this.f12238j = i11;
                    int[] iArr = this.f12234f;
                    if (i11 >= iArr.length) {
                        this.f12239k = true;
                        this.f12238j = iArr.length - 1;
                        return;
                    }
                    return;
                }
                return;
            }
            int i12 = 0;
            int i13 = -1;
            while (i10 != -1 && i12 < this.f12229a) {
                int i14 = this.f12234f[i10];
                int i15 = iVar.f12291c;
                if (i14 == i15) {
                    float[] fArr = this.f12236h;
                    float f12 = fArr[i10] + f10;
                    float f13 = f12228l;
                    if (f12 > (-f13) && f12 < f13) {
                        f12 = 0.0f;
                    }
                    fArr[i10] = f12;
                    if (f12 == 0.0f) {
                        if (i10 == this.f12237i) {
                            this.f12237i = this.f12235g[i10];
                        } else {
                            int[] iArr2 = this.f12235g;
                            iArr2[i13] = iArr2[i10];
                        }
                        if (z10) {
                            iVar.g(this.f12230b);
                        }
                        if (this.f12239k) {
                            this.f12238j = i10;
                        }
                        iVar.f12301m--;
                        this.f12229a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i13 = i10;
                }
                i10 = this.f12235g[i10];
                i12++;
            }
            int i16 = this.f12238j;
            int i17 = i16 + 1;
            if (this.f12239k) {
                int[] iArr3 = this.f12234f;
                if (iArr3[i16] != -1) {
                    i16 = iArr3.length;
                }
            } else {
                i16 = i17;
            }
            int[] iArr4 = this.f12234f;
            if (i16 >= iArr4.length && this.f12229a < iArr4.length) {
                int i18 = 0;
                while (true) {
                    int[] iArr5 = this.f12234f;
                    if (i18 >= iArr5.length) {
                        break;
                    } else if (iArr5[i18] == -1) {
                        i16 = i18;
                        break;
                    } else {
                        i18++;
                    }
                }
            }
            int[] iArr6 = this.f12234f;
            if (i16 >= iArr6.length) {
                i16 = iArr6.length;
                int i19 = this.f12232d * 2;
                this.f12232d = i19;
                this.f12239k = false;
                this.f12238j = i16 - 1;
                this.f12236h = Arrays.copyOf(this.f12236h, i19);
                this.f12234f = Arrays.copyOf(this.f12234f, this.f12232d);
                this.f12235g = Arrays.copyOf(this.f12235g, this.f12232d);
            }
            this.f12234f[i16] = iVar.f12291c;
            this.f12236h[i16] = f10;
            if (i13 != -1) {
                int[] iArr7 = this.f12235g;
                iArr7[i16] = iArr7[i13];
                iArr7[i13] = i16;
            } else {
                this.f12235g[i16] = this.f12237i;
                this.f12237i = i16;
            }
            iVar.f12301m++;
            iVar.a(this.f12230b);
            this.f12229a++;
            if (!this.f12239k) {
                this.f12238j++;
            }
            int i20 = this.f12238j;
            int[] iArr8 = this.f12234f;
            if (i20 >= iArr8.length) {
                this.f12239k = true;
                this.f12238j = iArr8.length - 1;
            }
        }
    }

    public final void clear() {
        int i10 = this.f12237i;
        int i11 = 0;
        while (i10 != -1 && i11 < this.f12229a) {
            i iVar = this.f12231c.f12249d[this.f12234f[i10]];
            if (iVar != null) {
                iVar.g(this.f12230b);
            }
            i10 = this.f12235g[i10];
            i11++;
        }
        this.f12237i = -1;
        this.f12238j = -1;
        this.f12239k = false;
        this.f12229a = 0;
    }

    public boolean d(i iVar) {
        int i10 = this.f12237i;
        if (i10 == -1) {
            return false;
        }
        int i11 = 0;
        while (i10 != -1 && i11 < this.f12229a) {
            if (this.f12234f[i10] == iVar.f12291c) {
                return true;
            }
            i10 = this.f12235g[i10];
            i11++;
        }
        return false;
    }

    public int e() {
        return this.f12229a;
    }

    public final void f(i iVar, float f10) {
        if (f10 == 0.0f) {
            g(iVar, true);
            return;
        }
        int i10 = this.f12237i;
        if (i10 == -1) {
            this.f12237i = 0;
            this.f12236h[0] = f10;
            this.f12234f[0] = iVar.f12291c;
            this.f12235g[0] = -1;
            iVar.f12301m++;
            iVar.a(this.f12230b);
            this.f12229a++;
            if (!this.f12239k) {
                int i11 = this.f12238j + 1;
                this.f12238j = i11;
                int[] iArr = this.f12234f;
                if (i11 >= iArr.length) {
                    this.f12239k = true;
                    this.f12238j = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i12 = 0;
        int i13 = -1;
        while (i10 != -1 && i12 < this.f12229a) {
            int i14 = this.f12234f[i10];
            int i15 = iVar.f12291c;
            if (i14 == i15) {
                this.f12236h[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i13 = i10;
            }
            i10 = this.f12235g[i10];
            i12++;
        }
        int i16 = this.f12238j;
        int i17 = i16 + 1;
        if (this.f12239k) {
            int[] iArr2 = this.f12234f;
            if (iArr2[i16] != -1) {
                i16 = iArr2.length;
            }
        } else {
            i16 = i17;
        }
        int[] iArr3 = this.f12234f;
        if (i16 >= iArr3.length && this.f12229a < iArr3.length) {
            int i18 = 0;
            while (true) {
                int[] iArr4 = this.f12234f;
                if (i18 >= iArr4.length) {
                    break;
                } else if (iArr4[i18] == -1) {
                    i16 = i18;
                    break;
                } else {
                    i18++;
                }
            }
        }
        int[] iArr5 = this.f12234f;
        if (i16 >= iArr5.length) {
            i16 = iArr5.length;
            int i19 = this.f12232d * 2;
            this.f12232d = i19;
            this.f12239k = false;
            this.f12238j = i16 - 1;
            this.f12236h = Arrays.copyOf(this.f12236h, i19);
            this.f12234f = Arrays.copyOf(this.f12234f, this.f12232d);
            this.f12235g = Arrays.copyOf(this.f12235g, this.f12232d);
        }
        this.f12234f[i16] = iVar.f12291c;
        this.f12236h[i16] = f10;
        if (i13 != -1) {
            int[] iArr6 = this.f12235g;
            iArr6[i16] = iArr6[i13];
            iArr6[i13] = i16;
        } else {
            this.f12235g[i16] = this.f12237i;
            this.f12237i = i16;
        }
        iVar.f12301m++;
        iVar.a(this.f12230b);
        int i20 = this.f12229a + 1;
        this.f12229a = i20;
        if (!this.f12239k) {
            this.f12238j++;
        }
        int[] iArr7 = this.f12234f;
        if (i20 >= iArr7.length) {
            this.f12239k = true;
        }
        if (this.f12238j >= iArr7.length) {
            this.f12239k = true;
            this.f12238j = iArr7.length - 1;
        }
    }

    public final float g(i iVar, boolean z10) {
        if (this.f12233e == iVar) {
            this.f12233e = null;
        }
        int i10 = this.f12237i;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f12229a) {
            if (this.f12234f[i10] == iVar.f12291c) {
                if (i10 == this.f12237i) {
                    this.f12237i = this.f12235g[i10];
                } else {
                    int[] iArr = this.f12235g;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    iVar.g(this.f12230b);
                }
                iVar.f12301m--;
                this.f12229a--;
                this.f12234f[i10] = -1;
                if (this.f12239k) {
                    this.f12238j = i10;
                }
                return this.f12236h[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f12235g[i10];
        }
        return 0.0f;
    }

    public float h(int i10) {
        int i11 = this.f12237i;
        int i12 = 0;
        while (i11 != -1 && i12 < this.f12229a) {
            if (i12 == i10) {
                return this.f12236h[i11];
            }
            i11 = this.f12235g[i11];
            i12++;
        }
        return 0.0f;
    }

    public void i(float f10) {
        int i10 = this.f12237i;
        int i11 = 0;
        while (i10 != -1 && i11 < this.f12229a) {
            float[] fArr = this.f12236h;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f12235g[i10];
            i11++;
        }
    }

    public void invert() {
        int i10 = this.f12237i;
        int i11 = 0;
        while (i10 != -1 && i11 < this.f12229a) {
            float[] fArr = this.f12236h;
            fArr[i10] = fArr[i10] * -1.0f;
            i10 = this.f12235g[i10];
            i11++;
        }
    }

    public final float j(i iVar) {
        int i10 = this.f12237i;
        int i11 = 0;
        while (i10 != -1 && i11 < this.f12229a) {
            if (this.f12234f[i10] == iVar.f12291c) {
                return this.f12236h[i10];
            }
            i10 = this.f12235g[i10];
            i11++;
        }
        return 0.0f;
    }

    public String toString() {
        int i10 = this.f12237i;
        String str = "";
        int i11 = 0;
        while (i10 != -1 && i11 < this.f12229a) {
            str = ((str + " -> ") + this.f12236h[i10] + " : ") + this.f12231c.f12249d[this.f12234f[i10]];
            i10 = this.f12235g[i10];
            i11++;
        }
        return str;
    }
}
