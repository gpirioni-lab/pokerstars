package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.RandomAccess;

final class d1<E> extends c<E> implements RandomAccess {

    /* renamed from: d  reason: collision with root package name */
    private static final d1<Object> f5007d;

    /* renamed from: b  reason: collision with root package name */
    private E[] f5008b;

    /* renamed from: c  reason: collision with root package name */
    private int f5009c;

    static {
        d1<Object> d1Var = new d1<>(new Object[0], 0);
        f5007d = d1Var;
        d1Var.makeImmutable();
    }

    private d1(E[] eArr, int i10) {
        this.f5008b = eArr;
        this.f5009c = i10;
    }

    private static <E> E[] c(int i10) {
        return new Object[i10];
    }

    public static <E> d1<E> d() {
        return f5007d;
    }

    private void e(int i10) {
        if (i10 < 0 || i10 >= this.f5009c) {
            throw new IndexOutOfBoundsException(f(i10));
        }
    }

    private String f(int i10) {
        return "Index:" + i10 + ", Size:" + this.f5009c;
    }

    public boolean add(E e10) {
        b();
        int i10 = this.f5009c;
        E[] eArr = this.f5008b;
        if (i10 == eArr.length) {
            this.f5008b = Arrays.copyOf(eArr, ((i10 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f5008b;
        int i11 = this.f5009c;
        this.f5009c = i11 + 1;
        eArr2[i11] = e10;
        this.modCount++;
        return true;
    }

    /* renamed from: g */
    public d1<E> mutableCopyWithCapacity(int i10) {
        if (i10 >= this.f5009c) {
            return new d1<>(Arrays.copyOf(this.f5008b, i10), this.f5009c);
        }
        throw new IllegalArgumentException();
    }

    public E get(int i10) {
        e(i10);
        return this.f5008b[i10];
    }

    public E remove(int i10) {
        b();
        e(i10);
        E[] eArr = this.f5008b;
        E e10 = eArr[i10];
        int i11 = this.f5009c;
        if (i10 < i11 - 1) {
            System.arraycopy(eArr, i10 + 1, eArr, i10, (i11 - i10) - 1);
        }
        this.f5009c--;
        this.modCount++;
        return e10;
    }

    public E set(int i10, E e10) {
        b();
        e(i10);
        E[] eArr = this.f5008b;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        this.modCount++;
        return e11;
    }

    public int size() {
        return this.f5009c;
    }

    public void add(int i10, E e10) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f5009c)) {
            throw new IndexOutOfBoundsException(f(i10));
        }
        E[] eArr = this.f5008b;
        if (i11 < eArr.length) {
            System.arraycopy(eArr, i10, eArr, i10 + 1, i11 - i10);
        } else {
            E[] c10 = c(((i11 * 3) / 2) + 1);
            System.arraycopy(this.f5008b, 0, c10, 0, i10);
            System.arraycopy(this.f5008b, i10, c10, i10 + 1, this.f5009c - i10);
            this.f5008b = c10;
        }
        this.f5008b[i10] = e10;
        this.f5009c++;
        this.modCount++;
    }
}
