package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.u1;
import java.io.IOException;
import java.util.Arrays;

public final class o1 {

    /* renamed from: f  reason: collision with root package name */
    private static final o1 f5144f = new o1(0, new int[0], new Object[0], false);

    /* renamed from: a  reason: collision with root package name */
    private int f5145a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f5146b;

    /* renamed from: c  reason: collision with root package name */
    private Object[] f5147c;

    /* renamed from: d  reason: collision with root package name */
    private int f5148d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f5149e;

    private o1() {
        this(0, new int[8], new Object[8], true);
    }

    private void b() {
        int i10;
        int i11 = this.f5145a;
        int[] iArr = this.f5146b;
        if (i11 == iArr.length) {
            if (i11 < 4) {
                i10 = 8;
            } else {
                i10 = i11 >> 1;
            }
            int i12 = i11 + i10;
            this.f5146b = Arrays.copyOf(iArr, i12);
            this.f5147c = Arrays.copyOf(this.f5147c, i12);
        }
    }

    private static boolean c(int[] iArr, int[] iArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    private static boolean d(Object[] objArr, Object[] objArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (!objArr[i11].equals(objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    public static o1 e() {
        return f5144f;
    }

    private static int h(int[] iArr, int i10) {
        int i11 = 17;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        return i11;
    }

    private static int i(Object[] objArr, int i10) {
        int i11 = 17;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + objArr[i12].hashCode();
        }
        return i11;
    }

    static o1 k(o1 o1Var, o1 o1Var2) {
        int i10 = o1Var.f5145a + o1Var2.f5145a;
        int[] copyOf = Arrays.copyOf(o1Var.f5146b, i10);
        System.arraycopy(o1Var2.f5146b, 0, copyOf, o1Var.f5145a, o1Var2.f5145a);
        Object[] copyOf2 = Arrays.copyOf(o1Var.f5147c, i10);
        System.arraycopy(o1Var2.f5147c, 0, copyOf2, o1Var.f5145a, o1Var2.f5145a);
        return new o1(i10, copyOf, copyOf2, true);
    }

    static o1 l() {
        return new o1();
    }

    private static void p(int i10, Object obj, u1 u1Var) throws IOException {
        int a10 = t1.a(i10);
        int b10 = t1.b(i10);
        if (b10 == 0) {
            u1Var.writeInt64(a10, ((Long) obj).longValue());
        } else if (b10 == 1) {
            u1Var.writeFixed64(a10, ((Long) obj).longValue());
        } else if (b10 == 2) {
            u1Var.b(a10, (h) obj);
        } else if (b10 != 3) {
            if (b10 == 5) {
                u1Var.writeFixed32(a10, ((Integer) obj).intValue());
                return;
            }
            throw new RuntimeException(b0.d());
        } else if (u1Var.fieldOrder() == u1.a.ASCENDING) {
            u1Var.writeStartGroup(a10);
            ((o1) obj).q(u1Var);
            u1Var.writeEndGroup(a10);
        } else {
            u1Var.writeEndGroup(a10);
            ((o1) obj).q(u1Var);
            u1Var.writeStartGroup(a10);
        }
    }

    /* access modifiers changed from: package-private */
    public void a() {
        if (!this.f5149e) {
            throw new UnsupportedOperationException();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        int i10 = this.f5145a;
        if (i10 != o1Var.f5145a || !c(this.f5146b, o1Var.f5146b, i10) || !d(this.f5147c, o1Var.f5147c, this.f5145a)) {
            return false;
        }
        return true;
    }

    public int f() {
        int i10;
        int i11 = this.f5148d;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f5145a; i13++) {
            int i14 = this.f5146b[i13];
            int a10 = t1.a(i14);
            int b10 = t1.b(i14);
            if (b10 == 0) {
                i10 = k.Y(a10, ((Long) this.f5147c[i13]).longValue());
            } else if (b10 == 1) {
                i10 = k.o(a10, ((Long) this.f5147c[i13]).longValue());
            } else if (b10 == 2) {
                i10 = k.g(a10, (h) this.f5147c[i13]);
            } else if (b10 == 3) {
                i10 = (k.V(a10) * 2) + ((o1) this.f5147c[i13]).f();
            } else if (b10 == 5) {
                i10 = k.m(a10, ((Integer) this.f5147c[i13]).intValue());
            } else {
                throw new IllegalStateException(b0.d());
            }
            i12 += i10;
        }
        this.f5148d = i12;
        return i12;
    }

    public int g() {
        int i10 = this.f5148d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f5145a; i12++) {
            i11 += k.J(t1.a(this.f5146b[i12]), (h) this.f5147c[i12]);
        }
        this.f5148d = i11;
        return i11;
    }

    public int hashCode() {
        int i10 = this.f5145a;
        return ((((527 + i10) * 31) + h(this.f5146b, i10)) * 31) + i(this.f5147c, this.f5145a);
    }

    public void j() {
        this.f5149e = false;
    }

    /* access modifiers changed from: package-private */
    public final void m(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f5145a; i11++) {
            t0.c(sb2, i10, String.valueOf(t1.a(this.f5146b[i11])), this.f5147c[i11]);
        }
    }

    /* access modifiers changed from: package-private */
    public void n(int i10, Object obj) {
        a();
        b();
        int[] iArr = this.f5146b;
        int i11 = this.f5145a;
        iArr[i11] = i10;
        this.f5147c[i11] = obj;
        this.f5145a = i11 + 1;
    }

    /* access modifiers changed from: package-private */
    public void o(u1 u1Var) throws IOException {
        if (u1Var.fieldOrder() == u1.a.DESCENDING) {
            for (int i10 = this.f5145a - 1; i10 >= 0; i10--) {
                u1Var.writeMessageSetItem(t1.a(this.f5146b[i10]), this.f5147c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.f5145a; i11++) {
            u1Var.writeMessageSetItem(t1.a(this.f5146b[i11]), this.f5147c[i11]);
        }
    }

    public void q(u1 u1Var) throws IOException {
        if (this.f5145a != 0) {
            if (u1Var.fieldOrder() == u1.a.ASCENDING) {
                for (int i10 = 0; i10 < this.f5145a; i10++) {
                    p(this.f5146b[i10], this.f5147c[i10], u1Var);
                }
                return;
            }
            for (int i11 = this.f5145a - 1; i11 >= 0; i11--) {
                p(this.f5146b[i11], this.f5147c[i11], u1Var);
            }
        }
    }

    private o1(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f5148d = -1;
        this.f5145a = i10;
        this.f5146b = iArr;
        this.f5147c = objArr;
        this.f5149e = z10;
    }
}
