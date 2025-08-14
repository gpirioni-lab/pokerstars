package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a0;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class f extends c<Boolean> implements a0.a, RandomAccess, a1 {

    /* renamed from: d  reason: collision with root package name */
    private static final f f5027d;

    /* renamed from: b  reason: collision with root package name */
    private boolean[] f5028b;

    /* renamed from: c  reason: collision with root package name */
    private int f5029c;

    static {
        f fVar = new f(new boolean[0], 0);
        f5027d = fVar;
        fVar.makeImmutable();
    }

    f() {
        this(new boolean[10], 0);
    }

    private void e(int i10, boolean z10) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f5029c)) {
            throw new IndexOutOfBoundsException(h(i10));
        }
        boolean[] zArr = this.f5028b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[(((i11 * 3) / 2) + 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f5028b, i10, zArr2, i10 + 1, this.f5029c - i10);
            this.f5028b = zArr2;
        }
        this.f5028b[i10] = z10;
        this.f5029c++;
        this.modCount++;
    }

    private void f(int i10) {
        if (i10 < 0 || i10 >= this.f5029c) {
            throw new IndexOutOfBoundsException(h(i10));
        }
    }

    private String h(int i10) {
        return "Index:" + i10 + ", Size:" + this.f5029c;
    }

    public boolean addAll(Collection<? extends Boolean> collection) {
        b();
        a0.a(collection);
        if (!(collection instanceof f)) {
            return super.addAll(collection);
        }
        f fVar = (f) collection;
        int i10 = fVar.f5029c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f5029c;
        if (Integer.MAX_VALUE - i11 >= i10) {
            int i12 = i11 + i10;
            boolean[] zArr = this.f5028b;
            if (i12 > zArr.length) {
                this.f5028b = Arrays.copyOf(zArr, i12);
            }
            System.arraycopy(fVar.f5028b, 0, this.f5028b, this.f5029c, fVar.f5029c);
            this.f5029c = i12;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public void addBoolean(boolean z10) {
        b();
        int i10 = this.f5029c;
        boolean[] zArr = this.f5028b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[(((i10 * 3) / 2) + 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f5028b = zArr2;
        }
        boolean[] zArr3 = this.f5028b;
        int i11 = this.f5029c;
        this.f5029c = i11 + 1;
        zArr3[i11] = z10;
    }

    /* renamed from: c */
    public void add(int i10, Boolean bool) {
        e(i10, bool.booleanValue());
    }

    /* renamed from: d */
    public boolean add(Boolean bool) {
        addBoolean(bool.booleanValue());
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return super.equals(obj);
        }
        f fVar = (f) obj;
        if (this.f5029c != fVar.f5029c) {
            return false;
        }
        boolean[] zArr = fVar.f5028b;
        for (int i10 = 0; i10 < this.f5029c; i10++) {
            if (this.f5028b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public Boolean get(int i10) {
        return Boolean.valueOf(getBoolean(i10));
    }

    public boolean getBoolean(int i10) {
        f(i10);
        return this.f5028b[i10];
    }

    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f5029c; i11++) {
            i10 = (i10 * 31) + a0.c(this.f5028b[i11]);
        }
        return i10;
    }

    /* renamed from: i */
    public a0.a mutableCopyWithCapacity(int i10) {
        if (i10 >= this.f5029c) {
            return new f(Arrays.copyOf(this.f5028b, i10), this.f5029c);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: j */
    public Boolean remove(int i10) {
        b();
        f(i10);
        boolean[] zArr = this.f5028b;
        boolean z10 = zArr[i10];
        int i11 = this.f5029c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f5029c--;
        this.modCount++;
        return Boolean.valueOf(z10);
    }

    /* renamed from: k */
    public Boolean set(int i10, Boolean bool) {
        return Boolean.valueOf(setBoolean(i10, bool.booleanValue()));
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        b();
        if (i11 >= i10) {
            boolean[] zArr = this.f5028b;
            System.arraycopy(zArr, i11, zArr, i10, this.f5029c - i11);
            this.f5029c -= i11 - i10;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public boolean setBoolean(int i10, boolean z10) {
        b();
        f(i10);
        boolean[] zArr = this.f5028b;
        boolean z11 = zArr[i10];
        zArr[i10] = z10;
        return z11;
    }

    public int size() {
        return this.f5029c;
    }

    private f(boolean[] zArr, int i10) {
        this.f5028b = zArr;
        this.f5029c = i10;
    }

    public boolean remove(Object obj) {
        b();
        for (int i10 = 0; i10 < this.f5029c; i10++) {
            if (obj.equals(Boolean.valueOf(this.f5028b[i10]))) {
                boolean[] zArr = this.f5028b;
                System.arraycopy(zArr, i10 + 1, zArr, i10, (this.f5029c - i10) - 1);
                this.f5029c--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }
}
