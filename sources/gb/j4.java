package gb;

import android.content.Context;
import android.content.Intent;
import com.liveperson.infra.c;
import com.liveperson.infra.l;
import com.liveperson.infra.o;

public class j4 implements c {

    /* renamed from: a  reason: collision with root package name */
    protected boolean f25687a = false;

    /* renamed from: b  reason: collision with root package name */
    protected o f25688b;

    /* renamed from: c  reason: collision with root package name */
    protected Runnable f25689c;

    public j4(Runnable runnable) {
        this.f25689c = runnable;
    }

    private synchronized void b() {
        if (!this.f25687a) {
            o oVar = this.f25688b;
            if (oVar != null) {
                oVar.f();
            }
            this.f25687a = true;
            this.f25689c.run();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(Context context, Intent intent) {
        b();
    }

    private void d() {
        this.f25688b = new o.b().b("CONNECTION_CONNECTED").c(new i4(this));
    }

    private synchronized void e() {
        if (!this.f25687a && l.a()) {
            b();
        }
    }

    public void execute() {
        if (l.a()) {
            b();
            return;
        }
        d();
        e();
    }
}
