package bb;

import gb.e3;
import gb.f4;
import java.util.Iterator;
import java.util.List;
import sa.j0;
import u7.c;

public class l0 extends e {

    /* renamed from: c  reason: collision with root package name */
    private final j0 f20481c;

    public l0(j0 j0Var) {
        this.f20481c = j0Var;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(List list) {
        u uVar = new u(this.f20481c);
        if (list == null || list.size() == 0) {
            c.f17176a.a("RefreshNotUpdatedConversationsTask", "All conversation are up to date.");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e3 e3Var = (e3) it.next();
            if (this.f20481c.f28013d.R0(e3Var.c())) {
                c cVar = c.f17176a;
                cVar.a("RefreshNotUpdatedConversationsTask", "Conversation is already been refreshed: " + e3Var.c());
            } else {
                c cVar2 = c.f17176a;
                cVar2.a("RefreshNotUpdatedConversationsTask", "refreshing conversation : " + e3Var.c());
                this.f20481c.f28013d.J1(e3Var.c(), 0);
                uVar.G(e3Var);
            }
        }
        c cVar3 = c.f17176a;
        cVar3.a("RefreshNotUpdatedConversationsTask", "finished refreshing " + list.size() + " conversations");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g() {
        c.f17176a.a("RefreshNotUpdatedConversationsTask", "run RefreshNotUpdatedConversationsTask");
        this.f20481c.f28013d.K0(this.f20451a).g(new k0(this)).c();
        this.f20481c.f28013d.V1(this.f20451a);
    }

    public void execute() {
        new f4(this.f20481c.f28010a, this.f20451a, new j0(this)).execute();
        this.f20445b.a();
    }
}
