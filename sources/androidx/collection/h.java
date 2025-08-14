package androidx.collection;

import androidx.annotation.Nullable;

public class h<E> implements Cloneable {

    /* renamed from: e  reason: collision with root package name */
    private static final Object f3229e = new Object();

    /* renamed from: a  reason: collision with root package name */
    private boolean f3230a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f3231b;

    /* renamed from: c  reason: collision with root package name */
    private Object[] f3232c;

    /* renamed from: d  reason: collision with root package name */
    private int f3233d;

    public h() {
        this(10);
    }

    private void e() {
        int i10 = this.f3233d;
        int[] iArr = this.f3231b;
        Object[] objArr = this.f3232c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f3229e) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        this.f3230a = false;
        this.f3233d = i11;
    }

    public void a(int i10, E e10) {
        int i11 = this.f3233d;
        if (i11 == 0 || i10 > this.f3231b[i11 - 1]) {
            if (this.f3230a && i11 >= this.f3231b.length) {
                e();
            }
            int i12 = this.f3233d;
            if (i12 >= this.f3231b.length) {
                int e11 = c.e(i12 + 1);
                int[] iArr = new int[e11];
                Object[] objArr = new Object[e11];
                int[] iArr2 = this.f3231b;
                System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                Object[] objArr2 = this.f3232c;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f3231b = iArr;
                this.f3232c = objArr;
            }
            this.f3231b[i12] = i10;
            this.f3232c[i12] = e10;
            this.f3233d = i12 + 1;
            return;
        }
        k(i10, e10);
    }

    public void b() {
        int i10 = this.f3233d;
        Object[] objArr = this.f3232c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f3233d = 0;
        this.f3230a = false;
    }

    /* renamed from: c */
    public h<E> clone() {
        try {
            h<E> hVar = (h) super.clone();
            hVar.f3231b = (int[]) this.f3231b.clone();
            hVar.f3232c = (Object[]) this.f3232c.clone();
            return hVar;
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    @Nullable
    public E f(int i10) {
        return h(i10, (Object) null);
    }

    public E h(int i10, E e10) {
        E e11;
        int a10 = c.a(this.f3231b, this.f3233d, i10);
        if (a10 < 0 || (e11 = this.f3232c[a10]) == f3229e) {
            return e10;
        }
        return e11;
    }

    public int i(E e10) {
        if (this.f3230a) {
            e();
        }
        for (int i10 = 0; i10 < this.f3233d; i10++) {
            if (this.f3232c[i10] == e10) {
                return i10;
            }
        }
        return -1;
    }

    public int j(int i10) {
        if (this.f3230a) {
            e();
        }
        return this.f3231b[i10];
    }

    public void k(int i10, E e10) {
        int a10 = c.a(this.f3231b, this.f3233d, i10);
        if (a10 >= 0) {
            this.f3232c[a10] = e10;
            return;
        }
        int i11 = ~a10;
        int i12 = this.f3233d;
        if (i11 < i12) {
            Object[] objArr = this.f3232c;
            if (objArr[i11] == f3229e) {
                this.f3231b[i11] = i10;
                objArr[i11] = e10;
                return;
            }
        }
        if (this.f3230a && i12 >= this.f3231b.length) {
            e();
            i11 = ~c.a(this.f3231b, this.f3233d, i10);
        }
        int i13 = this.f3233d;
        if (i13 >= this.f3231b.length) {
            int e11 = c.e(i13 + 1);
            int[] iArr = new int[e11];
            Object[] objArr2 = new Object[e11];
            int[] iArr2 = this.f3231b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f3232c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f3231b = iArr;
            this.f3232c = objArr2;
        }
        int i14 = this.f3233d;
        if (i14 - i11 != 0) {
            int[] iArr3 = this.f3231b;
            int i15 = i11 + 1;
            System.arraycopy(iArr3, i11, iArr3, i15, i14 - i11);
            Object[] objArr4 = this.f3232c;
            System.arraycopy(objArr4, i11, objArr4, i15, this.f3233d - i11);
        }
        this.f3231b[i11] = i10;
        this.f3232c[i11] = e10;
        this.f3233d++;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = r3.f3232c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l(int r4) {
        /*
            r3 = this;
            int[] r0 = r3.f3231b
            int r1 = r3.f3233d
            int r4 = androidx.collection.c.a(r0, r1, r4)
            if (r4 < 0) goto L_0x0017
            java.lang.Object[] r0 = r3.f3232c
            r1 = r0[r4]
            java.lang.Object r2 = f3229e
            if (r1 == r2) goto L_0x0017
            r0[r4] = r2
            r4 = 1
            r3.f3230a = r4
        L_0x0017:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.h.l(int):void");
    }

    public void m(int i10) {
        Object[] objArr = this.f3232c;
        Object obj = objArr[i10];
        Object obj2 = f3229e;
        if (obj != obj2) {
            objArr[i10] = obj2;
            this.f3230a = true;
        }
    }

    public int n() {
        if (this.f3230a) {
            e();
        }
        return this.f3233d;
    }

    public E o(int i10) {
        if (this.f3230a) {
            e();
        }
        return this.f3232c[i10];
    }

    public String toString() {
        if (n() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f3233d * 28);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f3233d; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(j(i10));
            sb2.append('=');
            Object o10 = o(i10);
            if (o10 != this) {
                sb2.append(o10);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public h(int i10) {
        this.f3230a = false;
        if (i10 == 0) {
            this.f3231b = c.f3199a;
            this.f3232c = c.f3201c;
            return;
        }
        int e10 = c.e(i10);
        this.f3231b = new int[e10];
        this.f3232c = new Object[e10];
    }
}
