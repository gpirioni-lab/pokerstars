package androidx.collection;

import androidx.annotation.Nullable;

public class d<E> implements Cloneable {

    /* renamed from: e  reason: collision with root package name */
    private static final Object f3202e = new Object();

    /* renamed from: a  reason: collision with root package name */
    private boolean f3203a;

    /* renamed from: b  reason: collision with root package name */
    private long[] f3204b;

    /* renamed from: c  reason: collision with root package name */
    private Object[] f3205c;

    /* renamed from: d  reason: collision with root package name */
    private int f3206d;

    public d() {
        this(10);
    }

    private void f() {
        int i10 = this.f3206d;
        long[] jArr = this.f3204b;
        Object[] objArr = this.f3205c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f3202e) {
                if (i12 != i11) {
                    jArr[i11] = jArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        this.f3203a = false;
        this.f3206d = i11;
    }

    public void a(long j10, E e10) {
        int i10 = this.f3206d;
        if (i10 == 0 || j10 > this.f3204b[i10 - 1]) {
            if (this.f3203a && i10 >= this.f3204b.length) {
                f();
            }
            int i11 = this.f3206d;
            if (i11 >= this.f3204b.length) {
                int f10 = c.f(i11 + 1);
                long[] jArr = new long[f10];
                Object[] objArr = new Object[f10];
                long[] jArr2 = this.f3204b;
                System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
                Object[] objArr2 = this.f3205c;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f3204b = jArr;
                this.f3205c = objArr;
            }
            this.f3204b[i11] = j10;
            this.f3205c[i11] = e10;
            this.f3206d = i11 + 1;
            return;
        }
        m(j10, e10);
    }

    public void b() {
        int i10 = this.f3206d;
        Object[] objArr = this.f3205c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f3206d = 0;
        this.f3203a = false;
    }

    /* renamed from: c */
    public d<E> clone() {
        try {
            d<E> dVar = (d) super.clone();
            dVar.f3204b = (long[]) this.f3204b.clone();
            dVar.f3205c = (Object[]) this.f3205c.clone();
            return dVar;
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public boolean e(long j10) {
        return j(j10) >= 0;
    }

    @Nullable
    public E h(long j10) {
        return i(j10, (Object) null);
    }

    public E i(long j10, E e10) {
        E e11;
        int b10 = c.b(this.f3204b, this.f3206d, j10);
        if (b10 < 0 || (e11 = this.f3205c[b10]) == f3202e) {
            return e10;
        }
        return e11;
    }

    public int j(long j10) {
        if (this.f3203a) {
            f();
        }
        return c.b(this.f3204b, this.f3206d, j10);
    }

    public boolean k() {
        return p() == 0;
    }

    public long l(int i10) {
        if (this.f3203a) {
            f();
        }
        return this.f3204b[i10];
    }

    public void m(long j10, E e10) {
        int b10 = c.b(this.f3204b, this.f3206d, j10);
        if (b10 >= 0) {
            this.f3205c[b10] = e10;
            return;
        }
        int i10 = ~b10;
        int i11 = this.f3206d;
        if (i10 < i11) {
            Object[] objArr = this.f3205c;
            if (objArr[i10] == f3202e) {
                this.f3204b[i10] = j10;
                objArr[i10] = e10;
                return;
            }
        }
        if (this.f3203a && i11 >= this.f3204b.length) {
            f();
            i10 = ~c.b(this.f3204b, this.f3206d, j10);
        }
        int i12 = this.f3206d;
        if (i12 >= this.f3204b.length) {
            int f10 = c.f(i12 + 1);
            long[] jArr = new long[f10];
            Object[] objArr2 = new Object[f10];
            long[] jArr2 = this.f3204b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f3205c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f3204b = jArr;
            this.f3205c = objArr2;
        }
        int i13 = this.f3206d;
        if (i13 - i10 != 0) {
            long[] jArr3 = this.f3204b;
            int i14 = i10 + 1;
            System.arraycopy(jArr3, i10, jArr3, i14, i13 - i10);
            Object[] objArr4 = this.f3205c;
            System.arraycopy(objArr4, i10, objArr4, i14, this.f3206d - i10);
        }
        this.f3204b[i10] = j10;
        this.f3205c[i10] = e10;
        this.f3206d++;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r4 = r2.f3205c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void n(long r3) {
        /*
            r2 = this;
            long[] r0 = r2.f3204b
            int r1 = r2.f3206d
            int r3 = androidx.collection.c.b(r0, r1, r3)
            if (r3 < 0) goto L_0x0017
            java.lang.Object[] r4 = r2.f3205c
            r0 = r4[r3]
            java.lang.Object r1 = f3202e
            if (r0 == r1) goto L_0x0017
            r4[r3] = r1
            r3 = 1
            r2.f3203a = r3
        L_0x0017:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.d.n(long):void");
    }

    public void o(int i10) {
        Object[] objArr = this.f3205c;
        Object obj = objArr[i10];
        Object obj2 = f3202e;
        if (obj != obj2) {
            objArr[i10] = obj2;
            this.f3203a = true;
        }
    }

    public int p() {
        if (this.f3203a) {
            f();
        }
        return this.f3206d;
    }

    public E q(int i10) {
        if (this.f3203a) {
            f();
        }
        return this.f3205c[i10];
    }

    public String toString() {
        if (p() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f3206d * 28);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f3206d; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(l(i10));
            sb2.append('=');
            Object q10 = q(i10);
            if (q10 != this) {
                sb2.append(q10);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public d(int i10) {
        this.f3203a = false;
        if (i10 == 0) {
            this.f3204b = c.f3200b;
            this.f3205c = c.f3201c;
            return;
        }
        int f10 = c.f(i10);
        this.f3204b = new long[f10];
        this.f3205c = new Object[f10];
    }
}
