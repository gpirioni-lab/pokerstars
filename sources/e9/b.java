package e9;

import i9.a;
import i9.d;

public class b extends a {

    /* renamed from: b  reason: collision with root package name */
    private a f18431b = null;

    /* renamed from: c  reason: collision with root package name */
    private d f18432c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f18433d;

    public b(d dVar) {
        super("LogoutEvent");
        this.f18432c = dVar;
    }

    public void a(j9.b bVar) {
        ((d9.a) bVar).d(this);
    }

    public a b() {
        return this.f18431b;
    }

    public d c() {
        return this.f18432c;
    }

    public void d(a aVar) {
        this.f18431b = aVar;
    }

    public void e(boolean z10) {
        this.f18433d = z10;
    }

    public boolean f() {
        return this.f18433d;
    }
}
