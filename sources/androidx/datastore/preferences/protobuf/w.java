package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a0;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class w extends c<Float> implements a0.f, RandomAccess, a1 {

    /* renamed from: d  reason: collision with root package name */
    private static final w f5228d;

    /* renamed from: b  reason: collision with root package name */
    private float[] f5229b;

    /* renamed from: c  reason: collision with root package name */
    private int f5230c;

    static {
        w wVar = new w(new float[0], 0);
        f5228d = wVar;
        wVar.makeImmutable();
    }

    w() {
        this(new float[10], 0);
    }

    private void e(int i10, float f10) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f5230c)) {
            throw new IndexOutOfBoundsException(h(i10));
        }
        float[] fArr = this.f5229b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[(((i11 * 3) / 2) + 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f5229b, i10, fArr2, i10 + 1, this.f5230c - i10);
            this.f5229b = fArr2;
        }
        this.f5229b[i10] = f10;
        this.f5230c++;
        this.modCount++;
    }

    private void f(int i10) {
        if (i10 < 0 || i10 >= this.f5230c) {
            throw new IndexOutOfBoundsException(h(i10));
        }
    }

    private String h(int i10) {
        return "Index:" + i10 + ", Size:" + this.f5230c;
    }

    public boolean addAll(Collection<? extends Float> collection) {
        b();
        a0.a(collection);
        if (!(collection instanceof w)) {
            return super.addAll(collection);
        }
        w wVar = (w) collection;
        int i10 = wVar.f5230c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f5230c;
        if (Integer.MAX_VALUE - i11 >= i10) {
            int i12 = i11 + i10;
            float[] fArr = this.f5229b;
            if (i12 > fArr.length) {
                this.f5229b = Arrays.copyOf(fArr, i12);
            }
            System.arraycopy(wVar.f5229b, 0, this.f5229b, this.f5230c, wVar.f5230c);
            this.f5230c = i12;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public void addFloat(float f10) {
        b();
        int i10 = this.f5230c;
        float[] fArr = this.f5229b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[(((i10 * 3) / 2) + 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f5229b = fArr2;
        }
        float[] fArr3 = this.f5229b;
        int i11 = this.f5230c;
        this.f5230c = i11 + 1;
        fArr3[i11] = f10;
    }

    /* renamed from: c */
    public void add(int i10, Float f10) {
        e(i10, f10.floatValue());
    }

    /* renamed from: d */
    public boolean add(Float f10) {
        addFloat(f10.floatValue());
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return super.equals(obj);
        }
        w wVar = (w) obj;
        if (this.f5230c != wVar.f5230c) {
            return false;
        }
        float[] fArr = wVar.f5229b;
        for (int i10 = 0; i10 < this.f5230c; i10++) {
            if (Float.floatToIntBits(this.f5229b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public Float get(int i10) {
        return Float.valueOf(getFloat(i10));
    }

    public float getFloat(int i10) {
        f(i10);
        return this.f5229b[i10];
    }

    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f5230c; i11++) {
            i10 = (i10 * 31) + Float.floatToIntBits(this.f5229b[i11]);
        }
        return i10;
    }

    /* renamed from: i */
    public a0.f mutableCopyWithCapacity(int i10) {
        if (i10 >= this.f5230c) {
            return new w(Arrays.copyOf(this.f5229b, i10), this.f5230c);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: j */
    public Float remove(int i10) {
        b();
        f(i10);
        float[] fArr = this.f5229b;
        float f10 = fArr[i10];
        int i11 = this.f5230c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f5230c--;
        this.modCount++;
        return Float.valueOf(f10);
    }

    /* renamed from: k */
    public Float set(int i10, Float f10) {
        return Float.valueOf(setFloat(i10, f10.floatValue()));
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        b();
        if (i11 >= i10) {
            float[] fArr = this.f5229b;
            System.arraycopy(fArr, i11, fArr, i10, this.f5230c - i11);
            this.f5230c -= i11 - i10;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public float setFloat(int i10, float f10) {
        b();
        f(i10);
        float[] fArr = this.f5229b;
        float f11 = fArr[i10];
        fArr[i10] = f10;
        return f11;
    }

    public int size() {
        return this.f5230c;
    }

    private w(float[] fArr, int i10) {
        this.f5229b = fArr;
        this.f5230c = i10;
    }

    public boolean remove(Object obj) {
        b();
        for (int i10 = 0; i10 < this.f5230c; i10++) {
            if (obj.equals(Float.valueOf(this.f5229b[i10]))) {
                float[] fArr = this.f5229b;
                System.arraycopy(fArr, i10 + 1, fArr, i10, (this.f5230c - i10) - 1);
                this.f5230c--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }
}
