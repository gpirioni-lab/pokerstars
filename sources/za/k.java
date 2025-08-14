package za;

import android.content.Context;
import android.content.Intent;
import bb.d;
import bb.f0;
import com.liveperson.infra.o;
import o7.g;
import sa.j0;
import sa.p0;
import u7.c;

public class k extends a {

    /* renamed from: g  reason: collision with root package name */
    private int f28979g;

    /* renamed from: h  reason: collision with root package name */
    private o f28980h;

    public k(j0 j0Var, String str, String str2, String str3, int i10, boolean z10) {
        super(j0Var, str, str2, str3, z10);
        this.f28979g = i10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.f28919f.a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(Intent intent) {
        this.f28919f.b(p0.QUERY_MESSAGES, new Exception(intent.getStringExtra(f0.f())));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(Context context, Intent intent) {
        this.f28980h.f();
        c cVar = c.f17176a;
        cVar.a("QueryMessagesUMSCommand", "Got Message Event notification for dialog id: " + this.f28916c + " conversation ID: " + this.f28915b + ". Sending callback finished successfully");
        if (intent.getBooleanExtra(f0.f20452c.c(), false)) {
            g.b(new i(this));
        } else {
            g.b(new j(this, intent));
        }
    }

    public void a(d dVar) {
        super.a(dVar);
        if (this.f28980h == null) {
            o.b bVar = new o.b();
            this.f28980h = bVar.b(f0.f20452c.b() + this.f28916c).c(new h(this));
        }
        this.f28980h.e();
    }

    public void execute() {
        c cVar = c.f17176a;
        cVar.a("QueryMessagesUMSCommand", "Sending query messages from sequence " + this.f28979g);
        this.f28917d.O().d(this.f28917d, this.f28914a, this.f28915b, this.f28916c, this.f28979g, this.f28918e);
    }
}
