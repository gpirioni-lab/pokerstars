package gb;

import android.content.Context;
import android.content.Intent;
import cb.f;
import com.liveperson.infra.c;
import com.liveperson.infra.o;

public class f4 implements c {

    /* renamed from: a  reason: collision with root package name */
    private final f f25623a;

    /* renamed from: b  reason: collision with root package name */
    private String f25624b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f25625c = false;

    /* renamed from: d  reason: collision with root package name */
    private o f25626d;

    /* renamed from: e  reason: collision with root package name */
    private Runnable f25627e;

    public f4(f fVar, String str, Runnable runnable) {
        this.f25623a = fVar;
        this.f25624b = str;
        this.f25627e = runnable;
    }

    private synchronized void b() {
        if (!this.f25625c) {
            o oVar = this.f25626d;
            if (oVar != null) {
                oVar.f();
            }
            this.f25625c = true;
            this.f25627e.run();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(Context context, Intent intent) {
        u7.c.f17176a.a("SynchronizedAmsConnectionUpdateCallback", "received BROADCAST_AMS_CONNECTION_UPDATE_ACTION - call connection update");
        if (intent.getBooleanExtra("BROADCAST_AMS_CONNECTION_UPDATE_EXTRA", false)) {
            b();
        }
    }

    private void d() {
        this.f25626d = new o.b().b("BROADCAST_AMS_CONNECTION_UPDATE_ACTION").c(new e4(this));
    }

    private synchronized void e() {
        if (!this.f25625c && this.f25623a.q(this.f25624b)) {
            b();
        }
    }

    public void execute() {
        d();
        e();
    }
}
