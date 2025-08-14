package bb;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import b7.j;
import com.liveperson.api.response.model.q;
import com.liveperson.infra.o;
import sa.j0;
import sa.p0;
import x8.g;
import z8.b;
import z8.c;
import z8.f;

public class z extends e {

    /* renamed from: c  reason: collision with root package name */
    private final j0 f20580c;

    class a implements g<j.a> {

        /* renamed from: a  reason: collision with root package name */
        private o f20581a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f20582b;

        a(c cVar) {
            this.f20582b = cVar;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void c(Context context, Intent intent) {
            if (z.this.f20451a.equals(intent.getStringExtra("BRAND_ID_EXTRA"))) {
                this.f20581a.f();
                z.this.f20445b.a();
            }
        }

        public void a() {
            c cVar = this.f20582b;
            if (cVar != null) {
                cVar.b();
            }
            z.this.f20445b.b(p0.GET_USER, new Exception("GetConsumerUserTask"));
        }

        /* renamed from: d */
        public void onSuccess(j.a aVar) {
            c cVar = this.f20582b;
            if (cVar != null) {
                cVar.c();
            }
            this.f20581a = new o.b().b("BROADCAST_CONSUMER_ID_ACTION").c(new y(this));
        }
    }

    public z(j0 j0Var) {
        this.f20580c = j0Var;
    }

    public void execute() {
        String T = this.f20580c.f28015f.T(this.f20451a);
        c a10 = b.f18967a.a(f.UMS_GET_USER_PROFILE_REQ);
        if (!TextUtils.isEmpty(T)) {
            if (a10 != null) {
                a10.c();
            }
            this.f20445b.a();
            return;
        }
        lb.j jVar = new lb.j(this.f20580c, this.f20451a, q.b.CONSUMER);
        jVar.a(new a(a10));
        x8.o.c().j(jVar);
    }
}
