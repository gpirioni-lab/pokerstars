package ho;

import mo.f;

public class d extends f {

    /* renamed from: a  reason: collision with root package name */
    private final mo.d[] f41835a;

    /* renamed from: b  reason: collision with root package name */
    private int f41836b = -1;

    /* renamed from: c  reason: collision with root package name */
    private int f41837c = -1;

    /* renamed from: d  reason: collision with root package name */
    private boolean f41838d = false;

    public d(mo.d... dVarArr) {
        this.f41835a = dVarArr;
    }

    public f a(int i10) {
        this.f41837c = i10;
        return this;
    }

    public f b(int i10) {
        this.f41836b = i10;
        return this;
    }

    public f e() {
        this.f41838d = true;
        return this;
    }

    public mo.d[] f() {
        return this.f41835a;
    }

    public int g() {
        return this.f41837c;
    }

    public int h() {
        return this.f41836b;
    }

    public boolean i() {
        return this.f41838d;
    }
}
