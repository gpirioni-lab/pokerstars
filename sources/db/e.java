package db;

import bb.b;
import eb.j;
import eb.p;
import eb.q;
import j9.a;
import j9.c;
import sa.r0;
import sa.z;

class e implements b {

    /* renamed from: a  reason: collision with root package name */
    private c<j9.b> f24921a;

    /* renamed from: b  reason: collision with root package name */
    protected String f24922b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f24923c = false;

    public e(c<j9.b> cVar, String str) {
        this.f24921a = cVar;
        this.f24922b = str;
    }

    public void a() {
        a aVar;
        if (this.f24923c) {
            aVar = new j(this.f24922b);
        } else {
            aVar = new q(this.f24922b);
        }
        this.f24921a.b(aVar);
    }

    public void b(r0 r0Var, z zVar, Exception exc) {
        this.f24921a.b(new p(this.f24922b, r0Var, zVar, exc));
    }

    public void c(r0 r0Var, z zVar, p8.c cVar, Exception exc) {
        this.f24921a.b(new p(this.f24922b, r0Var, zVar, cVar, exc));
    }

    public void d(boolean z10) {
        this.f24923c = z10;
    }
}
