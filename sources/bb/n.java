package bb;

import gb.b0;
import gb.c3;
import gb.f;
import gb.o3;
import gb.z0;
import o7.g;
import u7.c;

public class n extends c {

    /* renamed from: d  reason: collision with root package name */
    private final c3 f20484d;

    /* renamed from: e  reason: collision with root package name */
    private final b0 f20485e;

    /* renamed from: f  reason: collision with root package name */
    private final z0 f20486f;

    public n(c3 c3Var, b0 b0Var, z0 z0Var) {
        this.f20484d = c3Var;
        this.f20485e = b0Var;
        this.f20486f = z0Var;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j() {
        this.f20484d.g0(this.f20451a);
        this.f20485e.n1(this.f20451a);
        this.f20486f.k1(this.f20451a);
        o3 u10 = this.f20486f.u();
        if (u10 != null) {
            this.f20484d.h0(u10.a());
        }
        f.l();
        this.f20439b.a();
    }

    public String d() {
        return "DataBaseTask";
    }

    public void execute() {
        c.f17176a.a("DataBaseTask", "Running Database loading task...");
        f.m();
        g.b(new m(this));
    }
}
