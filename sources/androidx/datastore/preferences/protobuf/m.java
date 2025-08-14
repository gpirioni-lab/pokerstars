package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a0;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class m extends c<Double> implements a0.b, RandomAccess, a1 {

    /* renamed from: d  reason: collision with root package name */
    private static final m f5137d;

    /* renamed from: b  reason: collision with root package name */
    private double[] f5138b;

    /* renamed from: c  reason: collision with root package name */
    private int f5139c;

    static {
        m mVar = new m(new double[0], 0);
        f5137d = mVar;
        mVar.makeImmutable();
    }

    m() {
        this(new double[10], 0);
    }

    private void e(int i10, double d10) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f5139c)) {
            throw new IndexOutOfBoundsException(h(i10));
        }
        double[] dArr = this.f5138b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[(((i11 * 3) / 2) + 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f5138b, i10, dArr2, i10 + 1, this.f5139c - i10);
            this.f5138b = dArr2;
        }
        this.f5138b[i10] = d10;
        this.f5139c++;
        this.modCount++;
    }

    private void f(int i10) {
        if (i10 < 0 || i10 >= this.f5139c) {
            throw new IndexOutOfBoundsException(h(i10));
        }
    }

    private String h(int i10) {
        return "Index:" + i10 + ", Size:" + this.f5139c;
    }

    public boolean addAll(Collection<? extends Double> collection) {
        b();
        a0.a(collection);
        if (!(collection instanceof m)) {
            return super.addAll(collection);
        }
        m mVar = (m) collection;
        int i10 = mVar.f5139c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f5139c;
        if (Integer.MAX_VALUE - i11 >= i10) {
            int i12 = i11 + i10;
            double[] dArr = this.f5138b;
            if (i12 > dArr.length) {
                this.f5138b = Arrays.copyOf(dArr, i12);
            }
            System.arraycopy(mVar.f5138b, 0, this.f5138b, this.f5139c, mVar.f5139c);
            this.f5139c = i12;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public void addDouble(double d10) {
        b();
        int i10 = this.f5139c;
        double[] dArr = this.f5138b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[(((i10 * 3) / 2) + 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f5138b = dArr2;
        }
        double[] dArr3 = this.f5138b;
        int i11 = this.f5139c;
        this.f5139c = i11 + 1;
        dArr3[i11] = d10;
    }

    /* renamed from: c */
    public void add(int i10, Double d10) {
        e(i10, d10.doubleValue());
    }

    /* renamed from: d */
    public boolean add(Double d10) {
        addDouble(d10.doubleValue());
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return super.equals(obj);
        }
        m mVar = (m) obj;
        if (this.f5139c != mVar.f5139c) {
            return false;
        }
        double[] dArr = mVar.f5138b;
        for (int i10 = 0; i10 < this.f5139c; i10++) {
            if (Double.doubleToLongBits(this.f5138b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public Double get(int i10) {
        return Double.valueOf(getDouble(i10));
    }

    public double getDouble(int i10) {
        f(i10);
        return this.f5138b[i10];
    }

    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f5139c; i11++) {
            i10 = (i10 * 31) + a0.f(Double.doubleToLongBits(this.f5138b[i11]));
        }
        return i10;
    }

    /* renamed from: i */
    public a0.b mutableCopyWithCapacity(int i10) {
        if (i10 >= this.f5139c) {
            return new m(Arrays.copyOf(this.f5138b, i10), this.f5139c);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: j */
    public Double remove(int i10) {
        b();
        f(i10);
        double[] dArr = this.f5138b;
        double d10 = dArr[i10];
        int i11 = this.f5139c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f5139c--;
        this.modCount++;
        return Double.valueOf(d10);
    }

    /* renamed from: k */
    public Double set(int i10, Double d10) {
        return Double.valueOf(setDouble(i10, d10.doubleValue()));
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        b();
        if (i11 >= i10) {
            double[] dArr = this.f5138b;
            System.arraycopy(dArr, i11, dArr, i10, this.f5139c - i11);
            this.f5139c -= i11 - i10;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public double setDouble(int i10, double d10) {
        b();
        f(i10);
        double[] dArr = this.f5138b;
        double d11 = dArr[i10];
        dArr[i10] = d10;
        return d11;
    }

    public int size() {
        return this.f5139c;
    }

    private m(double[] dArr, int i10) {
        this.f5138b = dArr;
        this.f5139c = i10;
    }

    public boolean remove(Object obj) {
        b();
        for (int i10 = 0; i10 < this.f5139c; i10++) {
            if (obj.equals(Double.valueOf(this.f5138b[i10]))) {
                double[] dArr = this.f5138b;
                System.arraycopy(dArr, i10 + 1, dArr, i10, (this.f5139c - i10) - 1);
                this.f5139c--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }
}
