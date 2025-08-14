package za;

import bb.b0;
import bb.d;
import bb.e;
import bb.l0;
import bb.o0;
import bb.q0;
import bb.w;
import bb.x;
import bb.z;
import com.liveperson.infra.c;
import com.liveperson.infra.l;
import java.util.LinkedList;
import s9.s0;
import sa.j0;
import sa.p0;

public class g implements c {

    /* renamed from: a  reason: collision with root package name */
    protected final j0 f28965a;

    /* renamed from: b  reason: collision with root package name */
    protected LinkedList<e> f28966b = new LinkedList<>();

    /* renamed from: c  reason: collision with root package name */
    protected String f28967c;

    /* renamed from: d  reason: collision with root package name */
    protected com.liveperson.infra.g<Object, Throwable> f28968d;

    class a implements d {
        a() {
        }

        public void a() {
            g.this.execute();
        }

        public void b(p0 p0Var, Throwable th2) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("InitAmsSessionCommand", p0Var.name() + " failed");
            g.this.f28968d.onError(th2);
        }
    }

    public g(j0 j0Var, String str, com.liveperson.infra.g<Object, Throwable> gVar) {
        this.f28965a = j0Var;
        this.f28967c = str;
        this.f28968d = gVar;
        b();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c() {
        e removeFirst = this.f28966b.removeFirst();
        removeFirst.b(this.f28967c);
        removeFirst.c(new a());
        removeFirst.execute();
    }

    /* access modifiers changed from: protected */
    public void b() {
        this.f28966b.add(new x(this.f28965a));
        this.f28966b.add(new q0(this.f28965a));
        this.f28966b.add(new z(this.f28965a));
        this.f28966b.add(new b0(this.f28965a));
        this.f28966b.add(new l0(this.f28965a));
        this.f28966b.add(new o0(this.f28965a));
        this.f28966b.add(new w(this.f28965a));
    }

    public void execute() {
        if (this.f28966b.size() == 0) {
            this.f28968d.onSuccess(null);
        } else if (l.a()) {
            s0.a(new f(this));
        }
    }
}
