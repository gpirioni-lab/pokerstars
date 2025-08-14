package za;

import androidx.annotation.Nullable;
import com.liveperson.infra.c;
import com.liveperson.infra.g;
import gb.o3;
import gb.z0;
import r7.a;
import x8.o;

public class d implements c {

    /* renamed from: a  reason: collision with root package name */
    private final z0 f28931a;

    /* renamed from: b  reason: collision with root package name */
    private String f28932b;

    /* renamed from: c  reason: collision with root package name */
    private String f28933c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private g<Integer, Exception> f28934d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private lb.d f28935e;

    public d(z0 z0Var, String str, String str2) {
        this.f28931a = z0Var;
        this.f28933c = str2;
        this.f28932b = str;
    }

    public void a(@Nullable g<Integer, Exception> gVar) {
        this.f28934d = gVar;
        lb.d dVar = this.f28935e;
        if (dVar != null) {
            dVar.m(gVar);
        }
    }

    public void execute() {
        o3 u10 = this.f28931a.u();
        if (u10 != null) {
            String g10 = u10.g();
            if (g10.equalsIgnoreCase(this.f28932b)) {
                lb.d dVar = new lb.d(this.f28933c, g10, u10.e(), "Closed by Consumer");
                this.f28935e = dVar;
                dVar.m(this.f28934d);
                o.c().j(this.f28935e);
                return;
            }
            u7.c cVar = u7.c.f17176a;
            a aVar = a.ERR_000000E3;
            cVar.d("CloseDialogCommand", aVar, "The dialog with this ID (" + this.f28932b + ") is not an active dialog");
            return;
        }
        u7.c.f17176a.d("CloseDialogCommand", a.ERR_000000E4, "No open dialog found. Aborting resolve conversation command.");
    }
}
