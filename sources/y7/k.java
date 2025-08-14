package y7;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.liveperson.infra.r;
import gb.a4;
import i9.c;
import i9.d;
import sa.n0;

public class k {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public String f18949a;

    class a extends c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f18950a;

        a(l lVar) {
            this.f18950a = lVar;
        }

        public l7.c a() {
            return this.f18950a.e();
        }

        public void b() {
            u7.c.f17176a.a("MessagingUi", "Initializing...");
            String unused = k.this.f18949a = this.f18950a.a();
        }
    }

    class b extends d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l7.d f18952a;

        b(l7.d dVar) {
            this.f18952a = dVar;
        }

        public l7.d a() {
            return this.f18952a;
        }

        public void b() {
            u7.c.f17176a.a("MessagingUi", "initForLogout...");
        }

        public void c() {
            k.this.c();
        }

        public void d(g9.a aVar) {
            aVar.a();
        }

        public void e(h9.a aVar) {
            aVar.a();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void h(String str, a4 a4Var) {
        gb.b bVar = new gb.b();
        if (a4Var != null) {
            bVar.f25461a = a4Var.d();
            bVar.f25462b = a4Var.f();
            bVar.f25463c = a4Var.a();
            bVar.f25464d = a4Var.c();
            bVar.f25465e = a4Var.h();
            bVar.f25466f = str;
        }
        n0.b().a().f28021l.d(bVar);
    }

    public void c() {
        c8.a.instance.clear();
    }

    public Fragment d(String str, k7.a aVar, com.liveperson.infra.d dVar) {
        n0.b().a().U0(dVar);
        return com.liveperson.infra.messaging_ui.fragment.a.R1(str, aVar, dVar, false);
    }

    public String e() {
        return this.f18949a;
    }

    public void f(Context context, l lVar) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("MessagingUi", "init: Infra module version = 5.20.1");
        cVar.a("MessagingUi", "init: UI module version = 5.20.1");
        cVar.a("MessagingUi", "init: Messaging module version = 5.20.1");
        cVar.a("MessagingUi", "init: MessagingUi module version = 5.20.1");
        n0.b().c(context, lVar, new a(lVar));
    }

    public boolean g() {
        return n0.b().f();
    }

    public void i(Context context, l lVar, boolean z10, r rVar, l7.d dVar) {
        n0.b().g(context, lVar, z10, rVar, new b(dVar));
    }

    public void j(String str) {
        if (!TextUtils.isEmpty(str)) {
            n0.b().a().f28015f.Y(str).g(new j(str)).c();
        }
    }
}
