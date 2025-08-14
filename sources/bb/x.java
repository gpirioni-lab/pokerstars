package bb;

import b7.i;
import sa.j0;
import sa.p0;
import x8.g;
import x8.o;
import z8.b;
import z8.c;
import z8.f;

public class x extends e {

    /* renamed from: c  reason: collision with root package name */
    private final j0 f20576c;

    class a implements g<i.a> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f20577a;

        a(c cVar) {
            this.f20577a = cVar;
        }

        public void a() {
            c cVar = this.f20577a;
            if (cVar != null) {
                cVar.b();
            }
            x.this.f20445b.b(p0.GET_CLOCK, new Exception("get clock error"));
        }

        /* renamed from: b */
        public void onSuccess(i.a aVar) {
            c cVar = this.f20577a;
            if (cVar != null) {
                cVar.c();
            }
            x.this.f20445b.a();
        }
    }

    public x(j0 j0Var) {
        this.f20576c = j0Var;
    }

    public void execute() {
        u7.c.f17176a.i("GetClockTask", "Running get clock task...");
        c a10 = b.f18967a.a(f.UMS_GET_CLOCK_REQ);
        j0 j0Var = this.f20576c;
        kb.a aVar = new kb.a(j0Var.f28010a, j0Var.f28011b.g(this.f20451a), this.f20451a);
        aVar.a(new a(a10));
        o.c().j(aVar);
    }
}
