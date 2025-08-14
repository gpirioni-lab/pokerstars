package za;

import com.liveperson.infra.c;
import f7.f;
import gb.o3;
import gb.z0;
import x8.o;

public class b implements c {

    /* renamed from: a  reason: collision with root package name */
    private final z0 f28922a;

    /* renamed from: b  reason: collision with root package name */
    private p8.b f28923b;

    /* renamed from: c  reason: collision with root package name */
    private String f28924c;

    public b(z0 z0Var, String str, p8.b bVar) {
        this.f28922a = z0Var;
        this.f28924c = str;
        this.f28923b = bVar;
    }

    public void execute() {
        o3 u10 = this.f28922a.u();
        if (u10 != null && u10.o() == f.OPEN) {
            o.c().j(new lb.c(this.f28924c, u10.g(), u10.e(), this.f28923b));
        }
    }
}
