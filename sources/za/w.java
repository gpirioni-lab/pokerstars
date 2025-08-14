package za;

import com.liveperson.infra.c;
import com.liveperson.infra.g;
import f7.b;
import gb.b0;
import gb.e3;
import gb.f3;
import gb.o3;
import java.util.ArrayList;
import java.util.Iterator;
import lb.l;
import sa.n0;
import x8.o;

public class w implements c {

    /* renamed from: a  reason: collision with root package name */
    private final b0 f29011a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f29012b = false;

    /* renamed from: c  reason: collision with root package name */
    private String f29013c;

    /* renamed from: d  reason: collision with root package name */
    private String f29014d;

    /* renamed from: e  reason: collision with root package name */
    private g<String, Throwable> f29015e;

    public w(b0 b0Var, String str, String str2) {
        this.f29011a = b0Var;
        this.f29014d = str2;
        this.f29013c = str;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void c(f3 f3Var, ArrayList arrayList) {
        arrayList.addAll(n0.b().a().f28014e.o1(f3Var.f25605a).d());
        f3Var.g(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(ArrayList arrayList, f3 f3Var, e3 e3Var) {
        if (e3Var != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                o3 o3Var = (o3) it.next();
                if (o3Var.v()) {
                    u7.c cVar = u7.c.f17176a;
                    cVar.a("ResolveConversationCommand", "Updating closed dialog. " + n0.b().a().f28014e.J1(f3Var, o3Var, false).d().g());
                }
            }
        }
        g<String, Throwable> gVar = this.f29015e;
        if (gVar != null) {
            gVar.onSuccess("");
        }
    }

    public void e(g<String, Throwable> gVar) {
        this.f29015e = gVar;
    }

    public void execute() {
        if (!this.f29011a.O0(this.f29013c)) {
            u7.c.f17176a.p("ResolveConversationCommand", "No open conversation found. aborting resolve conversation command");
            return;
        }
        e3 B0 = this.f29011a.B0(this.f29013c);
        if (this.f29012b) {
            f3 f3Var = new f3(this.f29013c, B0);
            f3Var.f25614j = b.CONSUMER;
            f3Var.f25615k = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            this.f29011a.O1(f3Var, false).i(new u(f3Var, arrayList)).g(new v(this, arrayList, f3Var)).c();
            return;
        }
        l lVar = new l(this.f29014d, B0.c());
        lVar.m(this.f29015e);
        o.c().j(lVar);
    }

    public void f(boolean z10) {
        this.f29012b = z10;
    }
}
