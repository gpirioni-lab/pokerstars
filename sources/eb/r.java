package eb;

import bb.c;
import i9.a;
import j9.b;
import java.util.concurrent.TimeoutException;
import sa.r0;
import sa.z;

public class r extends a {

    /* renamed from: b  reason: collision with root package name */
    private final c f25204b;

    /* renamed from: c  reason: collision with root package name */
    private r0 f25205c;

    public r(c cVar, r0 r0Var) {
        super("TaskTimeOutEvent");
        this.f25204b = cVar;
        this.f25205c = r0Var;
    }

    public void a(b bVar) {
        ((db.a) bVar).v(this);
    }

    public void b() {
        this.f25204b.c().b(this.f25205c, z.TIMEOUT, new TimeoutException());
    }

    public String c() {
        return this.f25204b.d();
    }
}
