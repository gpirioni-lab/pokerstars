package cb;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.liveperson.infra.e;
import com.liveperson.infra.i;
import com.liveperson.infra.o;
import sa.j0;
import sa.n0;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private o f20678a;

    /* renamed from: b  reason: collision with root package name */
    private final j0 f20679b;

    public c(j0 j0Var) {
        this.f20679b = j0Var;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra(i.KEY_BRAND_ID);
        String stringExtra2 = intent.getStringExtra("target_id");
        if (intent.getBooleanExtra("is_foreground", false) && this.f20679b.f28010a.p(stringExtra)) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsReadController", "Sending read ack for targetId " + stringExtra2);
            this.f20679b.f28012c.R2(stringExtra, stringExtra2, this.f20679b.Q(stringExtra2));
        }
    }

    private void c(String str) {
        if (!TextUtils.isEmpty(str) && this.f20679b.f28010a.p(str) && e.b().a(str)) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsReadController", " (onConnected) Sending read ack for brandId " + str);
            this.f20679b.f28012c.R2(str, (String) null, n0.b().a().Q(str));
        }
    }

    private void f() {
        o oVar = this.f20678a;
        if (oVar != null) {
            oVar.f();
            this.f20678a = null;
        }
    }

    public void d(String str) {
        c(str);
        o oVar = this.f20678a;
        if (oVar == null) {
            this.f20678a = new o.b().b("SCREEN_FOREGROUND_ACTION").c(new b(this));
        } else {
            oVar.e();
        }
    }

    public void e() {
        f();
    }
}
