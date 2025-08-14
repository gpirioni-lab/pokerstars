package n1;

import java.util.Arrays;

public class a extends b {

    /* renamed from: a  reason: collision with root package name */
    private final double[] f12522a;

    /* renamed from: b  reason: collision with root package name */
    C0169a[] f12523b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f12524c = true;

    /* renamed from: n1.a$a  reason: collision with other inner class name */
    private static class C0169a {

        /* renamed from: s  reason: collision with root package name */
        private static double[] f12525s = new double[91];

        /* renamed from: a  reason: collision with root package name */
        double[] f12526a;

        /* renamed from: b  reason: collision with root package name */
        double f12527b;

        /* renamed from: c  reason: collision with root package name */
        double f12528c;

        /* renamed from: d  reason: collision with root package name */
        double f12529d;

        /* renamed from: e  reason: collision with root package name */
        double f12530e;

        /* renamed from: f  reason: collision with root package name */
        double f12531f;

        /* renamed from: g  reason: collision with root package name */
        double f12532g;

        /* renamed from: h  reason: collision with root package name */
        double f12533h;

        /* renamed from: i  reason: collision with root package name */
        double f12534i;

        /* renamed from: j  reason: collision with root package name */
        double f12535j;

        /* renamed from: k  reason: collision with root package name */
        double f12536k;

        /* renamed from: l  reason: collision with root package name */
        double f12537l;

        /* renamed from: m  reason: collision with root package name */
        double f12538m;

        /* renamed from: n  reason: collision with root package name */
        double f12539n;

        /* renamed from: o  reason: collision with root package name */
        double f12540o;

        /* renamed from: p  reason: collision with root package name */
        double f12541p;

        /* renamed from: q  reason: collision with root package name */
        boolean f12542q;

        /* renamed from: r  reason: collision with root package name */
        boolean f12543r = false;

        C0169a(int i10, double d10, double d11, double d12, double d13, double d14, double d15) {
            int i11;
            double d16;
            double d17;
            int i12 = i10;
            double d18 = d10;
            double d19 = d11;
            double d20 = d12;
            double d21 = d13;
            double d22 = d14;
            double d23 = d15;
            boolean z10 = false;
            int i13 = 1;
            this.f12542q = i12 == 1 ? true : z10;
            this.f12528c = d18;
            this.f12529d = d19;
            this.f12534i = 1.0d / (d19 - d18);
            if (3 == i12) {
                this.f12543r = true;
            }
            double d24 = d22 - d20;
            double d25 = d23 - d21;
            if (this.f12543r || Math.abs(d24) < 0.001d || Math.abs(d25) < 0.001d) {
                this.f12543r = true;
                this.f12530e = d20;
                this.f12531f = d22;
                this.f12532g = d21;
                this.f12533h = d15;
                double hypot = Math.hypot(d25, d24);
                this.f12527b = hypot;
                this.f12539n = hypot * this.f12534i;
                double d26 = this.f12529d;
                double d27 = this.f12528c;
                this.f12537l = d24 / (d26 - d27);
                this.f12538m = d25 / (d26 - d27);
                return;
            }
            this.f12526a = new double[101];
            boolean z11 = this.f12542q;
            if (z11) {
                i11 = -1;
            } else {
                i11 = 1;
            }
            this.f12535j = d24 * ((double) i11);
            this.f12536k = d25 * ((double) (!z11 ? -1 : i13));
            if (z11) {
                d16 = d22;
            } else {
                d16 = d20;
            }
            this.f12537l = d16;
            if (z11) {
                d17 = d21;
            } else {
                d17 = d15;
            }
            this.f12538m = d17;
            a(d12, d13, d14, d15);
            this.f12539n = this.f12527b * this.f12534i;
        }

        private void a(double d10, double d11, double d12, double d13) {
            double d14;
            double d15 = d12 - d10;
            double d16 = d11 - d13;
            int i10 = 0;
            double d17 = 0.0d;
            double d18 = 0.0d;
            double d19 = 0.0d;
            while (true) {
                double[] dArr = f12525s;
                if (i10 >= dArr.length) {
                    break;
                }
                double d20 = d17;
                double radians = Math.toRadians((((double) i10) * 90.0d) / ((double) (dArr.length - 1)));
                double sin = Math.sin(radians) * d15;
                double cos = Math.cos(radians) * d16;
                if (i10 > 0) {
                    d14 = Math.hypot(sin - d18, cos - d19) + d20;
                    f12525s[i10] = d14;
                } else {
                    d14 = d20;
                }
                i10++;
                d19 = cos;
                double d21 = sin;
                d17 = d14;
                d18 = d21;
            }
            double d22 = d17;
            this.f12527b = d22;
            int i11 = 0;
            while (true) {
                double[] dArr2 = f12525s;
                if (i11 >= dArr2.length) {
                    break;
                }
                dArr2[i11] = dArr2[i11] / d22;
                i11++;
            }
            int i12 = 0;
            while (true) {
                double[] dArr3 = this.f12526a;
                if (i12 < dArr3.length) {
                    double length = ((double) i12) / ((double) (dArr3.length - 1));
                    int binarySearch = Arrays.binarySearch(f12525s, length);
                    if (binarySearch >= 0) {
                        this.f12526a[i12] = ((double) binarySearch) / ((double) (f12525s.length - 1));
                    } else if (binarySearch == -1) {
                        this.f12526a[i12] = 0.0d;
                    } else {
                        int i13 = -binarySearch;
                        int i14 = i13 - 2;
                        double[] dArr4 = f12525s;
                        double d23 = dArr4[i14];
                        this.f12526a[i12] = (((double) i14) + ((length - d23) / (dArr4[i13 - 1] - d23))) / ((double) (dArr4.length - 1));
                    }
                    i12++;
                } else {
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public double b() {
            double d10 = this.f12535j * this.f12541p;
            double hypot = this.f12539n / Math.hypot(d10, (-this.f12536k) * this.f12540o);
            if (this.f12542q) {
                d10 = -d10;
            }
            return d10 * hypot;
        }

        /* access modifiers changed from: package-private */
        public double c() {
            double d10 = this.f12535j * this.f12541p;
            double d11 = (-this.f12536k) * this.f12540o;
            double hypot = this.f12539n / Math.hypot(d10, d11);
            if (this.f12542q) {
                return (-d11) * hypot;
            }
            return d11 * hypot;
        }

        public double d(double d10) {
            return this.f12537l;
        }

        public double e(double d10) {
            return this.f12538m;
        }

        public double f(double d10) {
            double d11 = (d10 - this.f12528c) * this.f12534i;
            double d12 = this.f12530e;
            return d12 + (d11 * (this.f12531f - d12));
        }

        public double g(double d10) {
            double d11 = (d10 - this.f12528c) * this.f12534i;
            double d12 = this.f12532g;
            return d12 + (d11 * (this.f12533h - d12));
        }

        /* access modifiers changed from: package-private */
        public double h() {
            return this.f12537l + (this.f12535j * this.f12540o);
        }

        /* access modifiers changed from: package-private */
        public double i() {
            return this.f12538m + (this.f12536k * this.f12541p);
        }

        /* access modifiers changed from: package-private */
        public double j(double d10) {
            if (d10 <= 0.0d) {
                return 0.0d;
            }
            if (d10 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f12526a;
            double length = d10 * ((double) (dArr.length - 1));
            int i10 = (int) length;
            double d11 = length - ((double) i10);
            double d12 = dArr[i10];
            return d12 + (d11 * (dArr[i10 + 1] - d12));
        }

        /* access modifiers changed from: package-private */
        public void k(double d10) {
            double d11;
            if (this.f12542q) {
                d11 = this.f12529d - d10;
            } else {
                d11 = d10 - this.f12528c;
            }
            double j10 = j(d11 * this.f12534i) * 1.5707963267948966d;
            this.f12540o = Math.sin(j10);
            this.f12541p = Math.cos(j10);
        }
    }

    public a(int[] iArr, double[] dArr, double[][] dArr2) {
        double[] dArr3 = dArr;
        this.f12522a = dArr3;
        this.f12523b = new C0169a[(dArr3.length - 1)];
        int i10 = 0;
        int i11 = 1;
        int i12 = 1;
        while (true) {
            C0169a[] aVarArr = this.f12523b;
            if (i10 < aVarArr.length) {
                int i13 = iArr[i10];
                if (i13 == 0) {
                    i12 = 3;
                } else if (i13 == 1) {
                    i11 = 1;
                    i12 = 1;
                } else if (i13 == 2) {
                    i11 = 2;
                    i12 = 2;
                } else if (i13 == 3) {
                    if (i11 == 1) {
                        i11 = 2;
                    } else {
                        i11 = 1;
                    }
                    i12 = i11;
                }
                double d10 = dArr3[i10];
                int i14 = i10 + 1;
                double d11 = dArr3[i14];
                double[] dArr4 = dArr2[i10];
                double d12 = dArr4[0];
                double d13 = dArr4[1];
                double[] dArr5 = dArr2[i14];
                aVarArr[i10] = new C0169a(i12, d10, d11, d12, d13, dArr5[0], dArr5[1]);
                i10 = i14;
            } else {
                return;
            }
        }
    }

    public double c(double d10, int i10) {
        double g10;
        double e10;
        double i11;
        double c10;
        double g11;
        double e11;
        int i12 = 0;
        if (this.f12524c) {
            C0169a[] aVarArr = this.f12523b;
            C0169a aVar = aVarArr[0];
            double d11 = aVar.f12528c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (aVar.f12543r) {
                    if (i10 == 0) {
                        g11 = aVar.f(d11);
                        e11 = this.f12523b[0].d(d11);
                    } else {
                        g11 = aVar.g(d11);
                        e11 = this.f12523b[0].e(d11);
                    }
                    return g11 + (d12 * e11);
                }
                aVar.k(d11);
                if (i10 == 0) {
                    i11 = this.f12523b[0].h();
                    c10 = this.f12523b[0].b();
                } else {
                    i11 = this.f12523b[0].i();
                    c10 = this.f12523b[0].c();
                }
                return i11 + (d12 * c10);
            } else if (d10 > aVarArr[aVarArr.length - 1].f12529d) {
                double d13 = aVarArr[aVarArr.length - 1].f12529d;
                double d14 = d10 - d13;
                int length = aVarArr.length - 1;
                if (i10 == 0) {
                    g10 = aVarArr[length].f(d13);
                    e10 = this.f12523b[length].d(d13);
                } else {
                    g10 = aVarArr[length].g(d13);
                    e10 = this.f12523b[length].e(d13);
                }
                return g10 + (d14 * e10);
            }
        } else {
            C0169a[] aVarArr2 = this.f12523b;
            double d15 = aVarArr2[0].f12528c;
            if (d10 < d15) {
                d10 = d15;
            } else if (d10 > aVarArr2[aVarArr2.length - 1].f12529d) {
                d10 = aVarArr2[aVarArr2.length - 1].f12529d;
            }
        }
        while (true) {
            C0169a[] aVarArr3 = this.f12523b;
            if (i12 >= aVarArr3.length) {
                return Double.NaN;
            }
            C0169a aVar2 = aVarArr3[i12];
            if (d10 > aVar2.f12529d) {
                i12++;
            } else if (!aVar2.f12543r) {
                aVar2.k(d10);
                if (i10 == 0) {
                    return this.f12523b[i12].h();
                }
                return this.f12523b[i12].i();
            } else if (i10 == 0) {
                return aVar2.f(d10);
            } else {
                return aVar2.g(d10);
            }
        }
    }

    public void d(double d10, double[] dArr) {
        if (this.f12524c) {
            C0169a[] aVarArr = this.f12523b;
            C0169a aVar = aVarArr[0];
            double d11 = aVar.f12528c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (aVar.f12543r) {
                    dArr[0] = aVar.f(d11) + (this.f12523b[0].d(d11) * d12);
                    dArr[1] = this.f12523b[0].g(d11) + (d12 * this.f12523b[0].e(d11));
                    return;
                }
                aVar.k(d11);
                dArr[0] = this.f12523b[0].h() + (this.f12523b[0].b() * d12);
                dArr[1] = this.f12523b[0].i() + (d12 * this.f12523b[0].c());
                return;
            } else if (d10 > aVarArr[aVarArr.length - 1].f12529d) {
                double d13 = aVarArr[aVarArr.length - 1].f12529d;
                double d14 = d10 - d13;
                int length = aVarArr.length - 1;
                C0169a aVar2 = aVarArr[length];
                if (aVar2.f12543r) {
                    dArr[0] = aVar2.f(d13) + (this.f12523b[length].d(d13) * d14);
                    dArr[1] = this.f12523b[length].g(d13) + (d14 * this.f12523b[length].e(d13));
                    return;
                }
                aVar2.k(d10);
                dArr[0] = this.f12523b[length].h() + (this.f12523b[length].b() * d14);
                dArr[1] = this.f12523b[length].i() + (d14 * this.f12523b[length].c());
                return;
            }
        } else {
            C0169a[] aVarArr2 = this.f12523b;
            double d15 = aVarArr2[0].f12528c;
            if (d10 < d15) {
                d10 = d15;
            }
            if (d10 > aVarArr2[aVarArr2.length - 1].f12529d) {
                d10 = aVarArr2[aVarArr2.length - 1].f12529d;
            }
        }
        int i10 = 0;
        while (true) {
            C0169a[] aVarArr3 = this.f12523b;
            if (i10 < aVarArr3.length) {
                C0169a aVar3 = aVarArr3[i10];
                if (d10 > aVar3.f12529d) {
                    i10++;
                } else if (aVar3.f12543r) {
                    dArr[0] = aVar3.f(d10);
                    dArr[1] = this.f12523b[i10].g(d10);
                    return;
                } else {
                    aVar3.k(d10);
                    dArr[0] = this.f12523b[i10].h();
                    dArr[1] = this.f12523b[i10].i();
                    return;
                }
            } else {
                return;
            }
        }
    }

    public void e(double d10, float[] fArr) {
        if (this.f12524c) {
            C0169a[] aVarArr = this.f12523b;
            C0169a aVar = aVarArr[0];
            double d11 = aVar.f12528c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (aVar.f12543r) {
                    fArr[0] = (float) (aVar.f(d11) + (this.f12523b[0].d(d11) * d12));
                    fArr[1] = (float) (this.f12523b[0].g(d11) + (d12 * this.f12523b[0].e(d11)));
                    return;
                }
                aVar.k(d11);
                fArr[0] = (float) (this.f12523b[0].h() + (this.f12523b[0].b() * d12));
                fArr[1] = (float) (this.f12523b[0].i() + (d12 * this.f12523b[0].c()));
                return;
            } else if (d10 > aVarArr[aVarArr.length - 1].f12529d) {
                double d13 = aVarArr[aVarArr.length - 1].f12529d;
                double d14 = d10 - d13;
                int length = aVarArr.length - 1;
                C0169a aVar2 = aVarArr[length];
                if (aVar2.f12543r) {
                    fArr[0] = (float) (aVar2.f(d13) + (this.f12523b[length].d(d13) * d14));
                    fArr[1] = (float) (this.f12523b[length].g(d13) + (d14 * this.f12523b[length].e(d13)));
                    return;
                }
                aVar2.k(d10);
                fArr[0] = (float) this.f12523b[length].h();
                fArr[1] = (float) this.f12523b[length].i();
                return;
            }
        } else {
            C0169a[] aVarArr2 = this.f12523b;
            double d15 = aVarArr2[0].f12528c;
            if (d10 < d15) {
                d10 = d15;
            } else if (d10 > aVarArr2[aVarArr2.length - 1].f12529d) {
                d10 = aVarArr2[aVarArr2.length - 1].f12529d;
            }
        }
        int i10 = 0;
        while (true) {
            C0169a[] aVarArr3 = this.f12523b;
            if (i10 < aVarArr3.length) {
                C0169a aVar3 = aVarArr3[i10];
                if (d10 > aVar3.f12529d) {
                    i10++;
                } else if (aVar3.f12543r) {
                    fArr[0] = (float) aVar3.f(d10);
                    fArr[1] = (float) this.f12523b[i10].g(d10);
                    return;
                } else {
                    aVar3.k(d10);
                    fArr[0] = (float) this.f12523b[i10].h();
                    fArr[1] = (float) this.f12523b[i10].i();
                    return;
                }
            } else {
                return;
            }
        }
    }

    public void f(double d10, double[] dArr) {
        C0169a[] aVarArr = this.f12523b;
        double d11 = aVarArr[0].f12528c;
        if (d10 < d11) {
            d10 = d11;
        } else if (d10 > aVarArr[aVarArr.length - 1].f12529d) {
            d10 = aVarArr[aVarArr.length - 1].f12529d;
        }
        int i10 = 0;
        while (true) {
            C0169a[] aVarArr2 = this.f12523b;
            if (i10 < aVarArr2.length) {
                C0169a aVar = aVarArr2[i10];
                if (d10 > aVar.f12529d) {
                    i10++;
                } else if (aVar.f12543r) {
                    dArr[0] = aVar.d(d10);
                    dArr[1] = this.f12523b[i10].e(d10);
                    return;
                } else {
                    aVar.k(d10);
                    dArr[0] = this.f12523b[i10].b();
                    dArr[1] = this.f12523b[i10].c();
                    return;
                }
            } else {
                return;
            }
        }
    }

    public double[] g() {
        return this.f12522a;
    }
}
