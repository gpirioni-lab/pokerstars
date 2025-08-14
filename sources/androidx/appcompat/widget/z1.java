package androidx.appcompat.widget;

class z1 {

    /* renamed from: a  reason: collision with root package name */
    private int f1535a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f1536b = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f1537c = Integer.MIN_VALUE;

    /* renamed from: d  reason: collision with root package name */
    private int f1538d = Integer.MIN_VALUE;

    /* renamed from: e  reason: collision with root package name */
    private int f1539e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f1540f = 0;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1541g = false;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1542h = false;

    z1() {
    }

    public int a() {
        return this.f1541g ? this.f1535a : this.f1536b;
    }

    public int b() {
        return this.f1535a;
    }

    public int c() {
        return this.f1536b;
    }

    public int d() {
        return this.f1541g ? this.f1536b : this.f1535a;
    }

    public void e(int i10, int i11) {
        this.f1542h = false;
        if (i10 != Integer.MIN_VALUE) {
            this.f1539e = i10;
            this.f1535a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f1540f = i11;
            this.f1536b = i11;
        }
    }

    public void f(boolean z10) {
        if (z10 != this.f1541g) {
            this.f1541g = z10;
            if (!this.f1542h) {
                this.f1535a = this.f1539e;
                this.f1536b = this.f1540f;
            } else if (z10) {
                int i10 = this.f1538d;
                if (i10 == Integer.MIN_VALUE) {
                    i10 = this.f1539e;
                }
                this.f1535a = i10;
                int i11 = this.f1537c;
                if (i11 == Integer.MIN_VALUE) {
                    i11 = this.f1540f;
                }
                this.f1536b = i11;
            } else {
                int i12 = this.f1537c;
                if (i12 == Integer.MIN_VALUE) {
                    i12 = this.f1539e;
                }
                this.f1535a = i12;
                int i13 = this.f1538d;
                if (i13 == Integer.MIN_VALUE) {
                    i13 = this.f1540f;
                }
                this.f1536b = i13;
            }
        }
    }

    public void g(int i10, int i11) {
        this.f1537c = i10;
        this.f1538d = i11;
        this.f1542h = true;
        if (this.f1541g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f1535a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f1536b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f1535a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f1536b = i11;
        }
    }
}
