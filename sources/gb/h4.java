package gb;

import android.content.Context;
import android.content.Intent;
import cb.a;
import com.liveperson.infra.c;
import com.liveperson.infra.e;
import com.liveperson.infra.g;
import com.liveperson.infra.o;

public class h4 implements c {

    /* renamed from: a  reason: collision with root package name */
    private final a f25662a;

    /* renamed from: b  reason: collision with root package name */
    private String f25663b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f25664c = false;

    /* renamed from: d  reason: collision with root package name */
    private o f25665d;

    /* renamed from: e  reason: collision with root package name */
    private g<Void, Exception> f25666e;

    public h4(a aVar, String str, g<Void, Exception> gVar) {
        this.f25662a = aVar;
        this.f25663b = str;
        this.f25666e = gVar;
    }

    private synchronized void c() {
        if (!this.f25664c) {
            o oVar = this.f25665d;
            if (oVar != null) {
                oVar.f();
            }
            this.f25664c = true;
            this.f25666e.onSuccess(null);
        }
    }

    private synchronized void d(String str) {
        if (!this.f25664c) {
            o oVar = this.f25665d;
            if (oVar != null) {
                oVar.f();
            }
            this.f25664c = true;
            g<Void, Exception> gVar = this.f25666e;
            gVar.onError(new Exception("Unable to make request. " + str));
        }
    }

    private boolean e() {
        c c10 = this.f25662a.c(this.f25663b);
        if (c10 == null || !c10.h() || !e.b().a(this.f25663b)) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(Context context, Intent intent) {
        if ("BROADCAST_KEY_AUTH_COMPLETED_ACTION".equals(intent.getAction())) {
            c();
        } else if ("BROADCAST_CONNECTING_TO_SERVER_ERROR".equals(intent.getAction())) {
            d("Error: Failed to connect to the server");
        } else if ("BROADCAST_AMS_TOKEN_EXPIRED".equals(intent.getAction())) {
            d("Error: Token expired, refresh the token and try again");
        }
    }

    private void g() {
        try {
            if (this.f25665d == null) {
                this.f25665d = new o.b().b("BROADCAST_KEY_AUTH_COMPLETED_ACTION").b("BROADCAST_CONNECTING_TO_SERVER_ERROR").b("BROADCAST_AMS_TOKEN_EXPIRED").c(new g4(this));
            }
            this.f25665d.e();
        } catch (Exception e10) {
            u7.c.f17176a.e("SynchronizedAuthenticationCompletedCallback", r7.a.ERR_000000D3, "registerToConnectionStateChanges: Failed to register", e10);
        }
    }

    private synchronized void h() {
        if (!this.f25664c && e()) {
            c();
        }
    }

    public boolean b() {
        if (e()) {
            c();
            return true;
        }
        g();
        h();
        return false;
    }
}
