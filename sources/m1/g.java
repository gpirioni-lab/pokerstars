package m1;

class g<T> implements f<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Object[] f12276a;

    /* renamed from: b  reason: collision with root package name */
    private int f12277b;

    g(int i10) {
        if (i10 > 0) {
            this.f12276a = new Object[i10];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    public boolean a(T t10) {
        int i10 = this.f12277b;
        Object[] objArr = this.f12276a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = t10;
        this.f12277b = i10 + 1;
        return true;
    }

    public T acquire() {
        int i10 = this.f12277b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        T[] tArr = this.f12276a;
        T t10 = tArr[i11];
        tArr[i11] = null;
        this.f12277b = i10 - 1;
        return t10;
    }

    public void b(T[] tArr, int i10) {
        if (i10 > tArr.length) {
            i10 = tArr.length;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            T t10 = tArr[i11];
            int i12 = this.f12277b;
            Object[] objArr = this.f12276a;
            if (i12 < objArr.length) {
                objArr[i12] = t10;
                this.f12277b = i12 + 1;
            }
        }
    }
}
