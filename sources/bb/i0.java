package bb;

import cb.a;
import cb.d;
import cb.f;
import gb.e;
import java.util.List;
import n8.i;
import u7.c;
import x8.o;
import z8.b;

public class i0 extends c {

    /* renamed from: d  reason: collision with root package name */
    private final a f20468d;

    /* renamed from: e  reason: collision with root package name */
    private final f f20469e;

    public i0(a aVar, f fVar) {
        this.f20468d = aVar;
        this.f20469e = fVar;
    }

    public String d() {
        return "OpenSocketTask";
    }

    public boolean e() {
        return true;
    }

    public void execute() {
        gb.f.s();
        String g10 = this.f20468d.g(this.f20451a);
        List<String> d10 = this.f20468d.d(this.f20451a);
        String k10 = this.f20468d.k(this.f20451a);
        d e10 = this.f20468d.e();
        c cVar = c.f17176a;
        cVar.a("OpenSocketTask", "Running open socket task. url = " + g10);
        z8.c a10 = b.f18967a.a(z8.f.UMS_OPEN_SOCKET);
        e.f y10 = this.f20469e.y(this.f20451a);
        y10.b(this.f20439b);
        y10.c(a10);
        i iVar = new i(g10, 30000, d10);
        iVar.a("Authorization", String.format("jwt %1$s", new Object[]{k10}));
        iVar.a("Client-Properties", e10.c());
        cVar.a("OpenSocketTask", "execute: connectionParams headers: " + iVar.c());
        o.c().a(iVar);
    }
}
