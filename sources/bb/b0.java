package bb;

import cb.f;
import gb.f4;
import gb.r2;
import gb.z0;
import sa.j0;
import u7.c;

public class b0 extends e {

    /* renamed from: c  reason: collision with root package name */
    private r2 f20434c;

    /* renamed from: d  reason: collision with root package name */
    private gb.b0 f20435d;

    /* renamed from: e  reason: collision with root package name */
    private z0 f20436e;

    /* renamed from: f  reason: collision with root package name */
    private f f20437f;

    public b0(j0 j0Var) {
        this.f20434c = j0Var.f28012c;
        this.f20435d = j0Var.f28013d;
        this.f20436e = j0Var.f28014e;
        this.f20437f = j0Var.f28010a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.f20434c.Q2(this.f20451a);
    }

    public void execute() {
        c.f17176a.a("HandlePendingMessagesTask", "Running mark all pending messages as failed task...");
        new f4(this.f20437f, this.f20451a, new a0(this)).execute();
        this.f20435d.o1(this.f20451a);
        this.f20436e.l1(this.f20451a);
        this.f20445b.a();
        this.f20435d.B1(this.f20451a);
    }
}
