package bb;

import android.text.TextUtils;
import com.liveperson.infra.i;
import gb.c;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sa.r0;
import sa.z;
import wb.b;

public class p0 extends c {
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public cb.a f20507d;

    class a implements fc.a {
        a() {
        }

        public void b(@NotNull gc.a aVar) {
            try {
                List<bc.a> d10 = aVar.d();
                if (!d10.isEmpty()) {
                    String b10 = d10.get(0).b();
                    c c10 = p0.this.f20507d.c(p0.this.f20451a);
                    if (c10 != null) {
                        c10.q(b10);
                    }
                }
                p0.this.f20439b.a();
            } catch (NullPointerException e10) {
                p0.this.f20439b.b(r0.IDP, z.IDP, e10);
            }
        }

        /* renamed from: c */
        public void a(@NotNull fc.c cVar, Exception exc) {
            p0.this.f20439b.b(r0.IDP, z.IDP, exc);
        }
    }

    public p0(cb.a aVar) {
        this.f20507d = aVar;
    }

    private boolean j() {
        String str;
        xb.a c10 = b.f28574a.b().c();
        if (c10 != null) {
            str = c10.f();
        } else {
            str = null;
        }
        c c11 = this.f20507d.c(this.f20451a);
        if (c11 == null) {
            return true;
        }
        if (str == null) {
            return TextUtils.isEmpty(c11.d());
        }
        c11.q(str);
        return false;
    }

    public String d() {
        return "UnAuthGetEngagementTask";
    }

    public void execute() {
        k7.a i10 = this.f20507d.i(this.f20451a);
        if (i10 != null) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("UnAuthGetEngagementTask", "Running GetEngagement task, relevant only if auth type is UnAuth. current type: " + i10.c());
            if (i10.c() != k7.b.UN_AUTH) {
                this.f20439b.a();
                return;
            }
            b bVar = b.f28574a;
            if (!bVar.d()) {
                Exception exc = new Exception(this.f20451a + ": UnAuth flow, monitoring isn't initialized. Are you missing 'app install id' in LivePerson.init? ");
                cVar.e("UnAuthGetEngagementTask", r7.a.ERR_000000D8, "MonitoringFactory is not initialized.", exc);
                this.f20439b.b(r0.IDP, z.IDP, exc);
            } else if (!j()) {
                cVar.a("UnAuthGetEngagementTask", "Type is UnAuth and we already have connector id");
                this.f20439b.a();
            } else {
                bVar.a(i.instance.getApplicationContext(), Collections.singletonList(new bc.c()), (dc.b) null, (k7.a) null, new a());
            }
        } else {
            u7.c cVar2 = u7.c.f17176a;
            cVar2.a("UnAuthGetEngagementTask", "getLPAuthenticationParams: getLPAuthenticationParams returns null for brand with id: " + this.f20451a);
            this.f20439b.b(r0.IDP, z.IDP, new NullPointerException());
        }
    }
}
