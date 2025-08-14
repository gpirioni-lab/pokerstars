package bb;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.liveperson.infra.e;
import com.liveperson.infra.i;
import gb.c3;
import gb.f;
import java.util.List;
import k7.b;
import org.jetbrains.annotations.NotNull;
import sa.n0;
import sa.r0;
import sa.z;
import u7.c;

public class c0 extends c {
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final c3 f20440d;

    /* renamed from: e  reason: collision with root package name */
    private cb.a f20441e;

    /* renamed from: f  reason: collision with root package name */
    private String f20442f;

    class a implements l7.a {
        a() {
        }

        public void a(@NotNull o8.a aVar) {
            if (aVar != null) {
                c cVar = c.f17176a;
                cVar.a("IdpTask", "onAuthFailed: error: " + aVar.toString());
                c0.this.f20439b.c(r0.IDP, z.IDP, aVar.b(), aVar.a());
            }
        }

        public void b(@NotNull n8.a aVar, @NotNull n8.a aVar2) {
            c0.this.o(aVar, aVar2);
            c0.this.f20440d.j0(aVar.b());
            c0.this.f20440d.k0(c0.this.f20451a, aVar2.b());
            c0.this.n();
        }

        public void c(@NonNull n8.a aVar) {
            c cVar = c.f17176a;
            cVar.a("IdpTask", "onAuthSuccess: Consumer: " + cVar.m(aVar));
            c0.this.f20440d.k0(c0.this.f20451a, aVar.b());
            c0.this.n();
        }
    }

    public c0(cb.a aVar, c3 c3Var, String str) {
        this.f20442f = str;
        this.f20441e = aVar;
        this.f20440d = c3Var;
    }

    private void l() {
        n8.a f10 = i.instance.getConsumerManager().f();
        if (f10 != null && f10.c().c().equals(b.UN_AUTH)) {
            this.f20440d.j0(f10.b());
        }
    }

    private String m() {
        String j10 = this.f20441e.j(this.f20451a, "idp");
        if (TextUtils.isEmpty(j10)) {
            j10 = w7.b.e().i("idp", this.f20451a, (String) null);
        }
        if (TextUtils.isEmpty(j10)) {
            return this.f20441e.j(this.f20451a, "asyncMessagingEnt").replaceFirst("msg", "idp");
        }
        return j10;
    }

    /* access modifiers changed from: private */
    public void n() {
        gb.c c10 = this.f20441e.c(this.f20451a);
        if (c10 != null) {
            c10.o();
            if (!e.b().a(this.f20451a)) {
                c10.n();
            }
        }
        f.n();
        this.f20439b.a();
    }

    /* access modifiers changed from: private */
    public void o(n8.a aVar, n8.a aVar2) {
        String b10 = aVar2.b();
        n0.b().a().n0(this.f20451a, aVar.b(), b10);
    }

    public String d() {
        return "IdpTask";
    }

    public void execute() {
        String str;
        String str2;
        boolean z10;
        String str3;
        c cVar = c.f17176a;
        cVar.a("IdpTask", "Running IDP task...");
        f.o();
        k7.a i10 = this.f20441e.i(this.f20451a);
        if (i10 == null) {
            cVar.d("IdpTask", r7.a.ERR_000000C7, "getLPAuthenticationParams: getLPAuthenticationParams returns null for brand with id: " + this.f20451a);
            this.f20439b.b(r0.IDP, z.IDP, new NullPointerException("Auth of defined brand id: " + this.f20451a + " is null"));
            return;
        }
        i iVar = i.instance;
        if (iVar.getConsumerManager().f() == null || (i10.c() != b.SIGN_UP && !iVar.getConsumerManager().n())) {
            List<String> d10 = this.f20441e.d(this.f20451a);
            gb.c c10 = this.f20441e.c(this.f20451a);
            if (c10 == null) {
                str = null;
            } else {
                str = c10.d();
            }
            if (c10 == null) {
                str2 = null;
            } else {
                str2 = c10.a();
            }
            if (c10 == null || !c10.m()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                l();
            }
            if (z10 || c10 == null || c10.e() == null || !TextUtils.isEmpty(c10.e().h())) {
                str3 = str2;
            } else {
                str3 = null;
            }
            iVar.getConsumerManager().o(i10, m(), this.f20442f, d10, str, str3, z10, new a());
            return;
        }
        iVar.getConsumerManager().q();
        n();
        cVar.a("IdpTask", "Not sending Idp request -> mark IdpTask completed");
    }
}
