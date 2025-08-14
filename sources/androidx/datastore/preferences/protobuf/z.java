package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a0;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class z extends c<Integer> implements a0.g, RandomAccess, a1 {

    /* renamed from: d  reason: collision with root package name */
    private static final z f5245d;

    /* renamed from: b  reason: collision with root package name */
    private int[] f5246b;

    /* renamed from: c  reason: collision with root package name */
    private int f5247c;

    static {
        z zVar = new z(new int[0], 0);
        f5245d = zVar;
        zVar.makeImmutable();
    }

    z() {
        this(new int[10], 0);
    }

    private void e(int i10, int i11) {
        int i12;
        b();
        if (i10 < 0 || i10 > (i12 = this.f5247c)) {
            throw new IndexOutOfBoundsException(h(i10));
        }
        int[] iArr = this.f5246b;
        if (i12 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i12 - i10);
        } else {
            int[] iArr2 = new int[(((i12 * 3) / 2) + 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f5246b, i10, iArr2, i10 + 1, this.f5247c - i10);
            this.f5246b = iArr2;
        }
        this.f5246b[i10] = i11;
        this.f5247c++;
        this.modCount++;
    }

    private void f(int i10) {
        if (i10 < 0 || i10 >= this.f5247c) {
            throw new IndexOutOfBoundsException(h(i10));
        }
    }

    private String h(int i10) {
        return "Index:" + i10 + ", Size:" + this.f5247c;
    }

    public boolean addAll(Collection<? extends Integer> collection) {
        b();
        a0.a(collection);
        if (!(collection instanceof z)) {
            return super.addAll(collection);
        }
        z zVar = (z) collection;
        int i10 = zVar.f5247c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f5247c;
        if (Integer.MAX_VALUE - i11 >= i10) {
            int i12 = i11 + i10;
            int[] iArr = this.f5246b;
            if (i12 > iArr.length) {
                this.f5246b = Arrays.copyOf(iArr, i12);
            }
            System.arraycopy(zVar.f5246b, 0, this.f5246b, this.f5247c, zVar.f5247c);
            this.f5247c = i12;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public void addInt(int i10) {
        b();
        int i11 = this.f5247c;
        int[] iArr = this.f5246b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[(((i11 * 3) / 2) + 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f5246b = iArr2;
        }
        int[] iArr3 = this.f5246b;
        int i12 = this.f5247c;
        this.f5247c = i12 + 1;
        iArr3[i12] = i10;
    }

    /* renamed from: c */
    public void add(int i10, Integer num) {
        e(i10, num.intValue());
    }

    /* renamed from: d */
    public boolean add(Integer num) {
        addInt(num.intValue());
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return super.equals(obj);
        }
        z zVar = (z) obj;
        if (this.f5247c != zVar.f5247c) {
            return false;
        }
        int[] iArr = zVar.f5246b;
        for (int i10 = 0; i10 < this.f5247c; i10++) {
            if (this.f5246b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public Integer get(int i10) {
        return Integer.valueOf(getInt(i10));
    }

    public int getInt(int i10) {
        f(i10);
        return this.f5246b[i10];
    }

    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f5247c; i11++) {
            i10 = (i10 * 31) + this.f5246b[i11];
        }
        return i10;
    }

    /* renamed from: i */
    public a0.g mutableCopyWithCapacity(int i10) {
        if (i10 >= this.f5247c) {
            return new z(Arrays.copyOf(this.f5246b, i10), this.f5247c);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: j */
    public Integer remove(int i10) {
        b();
        f(i10);
        int[] iArr = this.f5246b;
        int i11 = iArr[i10];
        int i12 = this.f5247c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f5247c--;
        this.modCount++;
        return Integer.valueOf(i11);
    }

    /* renamed from: k */
    public Integer set(int i10, Integer num) {
        return Integer.valueOf(setInt(i10, num.intValue()));
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        b();
        if (i11 >= i10) {
            int[] iArr = this.f5246b;
            System.arraycopy(iArr, i11, iArr, i10, this.f5247c - i11);
            this.f5247c -= i11 - i10;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public int setInt(int i10, int i11) {
        b();
        f(i10);
        int[] iArr = this.f5246b;
        int i12 = iArr[i10];
        iArr[i10] = i11;
        return i12;
    }

    public int size() {
        return this.f5247c;
    }

    private z(int[] iArr, int i10) {
        this.f5246b = iArr;
        this.f5247c = i10;
    }

    public boolean remove(Object obj) {
        b();
        for (int i10 = 0; i10 < this.f5247c; i10++) {
            if (obj.equals(Integer.valueOf(this.f5246b[i10]))) {
                int[] iArr = this.f5246b;
                System.arraycopy(iArr, i10 + 1, iArr, i10, (this.f5247c - i10) - 1);
                this.f5247c--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }
}
