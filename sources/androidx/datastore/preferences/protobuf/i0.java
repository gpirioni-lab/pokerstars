package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a0;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class i0 extends c<Long> implements a0.h, RandomAccess, a1 {

    /* renamed from: d  reason: collision with root package name */
    private static final i0 f5071d;

    /* renamed from: b  reason: collision with root package name */
    private long[] f5072b;

    /* renamed from: c  reason: collision with root package name */
    private int f5073c;

    static {
        i0 i0Var = new i0(new long[0], 0);
        f5071d = i0Var;
        i0Var.makeImmutable();
    }

    i0() {
        this(new long[10], 0);
    }

    private void e(int i10, long j10) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f5073c)) {
            throw new IndexOutOfBoundsException(h(i10));
        }
        long[] jArr = this.f5072b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[(((i11 * 3) / 2) + 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f5072b, i10, jArr2, i10 + 1, this.f5073c - i10);
            this.f5072b = jArr2;
        }
        this.f5072b[i10] = j10;
        this.f5073c++;
        this.modCount++;
    }

    private void f(int i10) {
        if (i10 < 0 || i10 >= this.f5073c) {
            throw new IndexOutOfBoundsException(h(i10));
        }
    }

    private String h(int i10) {
        return "Index:" + i10 + ", Size:" + this.f5073c;
    }

    public boolean addAll(Collection<? extends Long> collection) {
        b();
        a0.a(collection);
        if (!(collection instanceof i0)) {
            return super.addAll(collection);
        }
        i0 i0Var = (i0) collection;
        int i10 = i0Var.f5073c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f5073c;
        if (Integer.MAX_VALUE - i11 >= i10) {
            int i12 = i11 + i10;
            long[] jArr = this.f5072b;
            if (i12 > jArr.length) {
                this.f5072b = Arrays.copyOf(jArr, i12);
            }
            System.arraycopy(i0Var.f5072b, 0, this.f5072b, this.f5073c, i0Var.f5073c);
            this.f5073c = i12;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public void addLong(long j10) {
        b();
        int i10 = this.f5073c;
        long[] jArr = this.f5072b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[(((i10 * 3) / 2) + 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f5072b = jArr2;
        }
        long[] jArr3 = this.f5072b;
        int i11 = this.f5073c;
        this.f5073c = i11 + 1;
        jArr3[i11] = j10;
    }

    /* renamed from: c */
    public void add(int i10, Long l10) {
        e(i10, l10.longValue());
    }

    /* renamed from: d */
    public boolean add(Long l10) {
        addLong(l10.longValue());
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return super.equals(obj);
        }
        i0 i0Var = (i0) obj;
        if (this.f5073c != i0Var.f5073c) {
            return false;
        }
        long[] jArr = i0Var.f5072b;
        for (int i10 = 0; i10 < this.f5073c; i10++) {
            if (this.f5072b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public Long get(int i10) {
        return Long.valueOf(getLong(i10));
    }

    public long getLong(int i10) {
        f(i10);
        return this.f5072b[i10];
    }

    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f5073c; i11++) {
            i10 = (i10 * 31) + a0.f(this.f5072b[i11]);
        }
        return i10;
    }

    /* renamed from: i */
    public a0.h mutableCopyWithCapacity(int i10) {
        if (i10 >= this.f5073c) {
            return new i0(Arrays.copyOf(this.f5072b, i10), this.f5073c);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: j */
    public Long remove(int i10) {
        b();
        f(i10);
        long[] jArr = this.f5072b;
        long j10 = jArr[i10];
        int i11 = this.f5073c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f5073c--;
        this.modCount++;
        return Long.valueOf(j10);
    }

    /* renamed from: k */
    public Long set(int i10, Long l10) {
        return Long.valueOf(setLong(i10, l10.longValue()));
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        b();
        if (i11 >= i10) {
            long[] jArr = this.f5072b;
            System.arraycopy(jArr, i11, jArr, i10, this.f5073c - i11);
            this.f5073c -= i11 - i10;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public long setLong(int i10, long j10) {
        b();
        f(i10);
        long[] jArr = this.f5072b;
        long j11 = jArr[i10];
        jArr[i10] = j10;
        return j11;
    }

    public int size() {
        return this.f5073c;
    }

    private i0(long[] jArr, int i10) {
        this.f5072b = jArr;
        this.f5073c = i10;
    }

    public boolean remove(Object obj) {
        b();
        for (int i10 = 0; i10 < this.f5073c; i10++) {
            if (obj.equals(Long.valueOf(this.f5072b[i10]))) {
                long[] jArr = this.f5072b;
                System.arraycopy(jArr, i10 + 1, jArr, i10, (this.f5073c - i10) - 1);
                this.f5073c--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }
}
