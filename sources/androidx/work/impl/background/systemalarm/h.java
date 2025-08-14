package androidx.work.impl.background.systemalarm;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.impl.model.a;
import androidx.work.impl.t;
import androidx.work.p;
import r3.u;

public class h implements t {

    /* renamed from: b  reason: collision with root package name */
    private static final String f7469b = p.i("SystemAlarmScheduler");

    /* renamed from: a  reason: collision with root package name */
    private final Context f7470a;

    public h(@NonNull Context context) {
        this.f7470a = context.getApplicationContext();
    }

    private void b(@NonNull a aVar) {
        p e10 = p.e();
        String str = f7469b;
        e10.a(str, "Scheduling work with workSpecId " + aVar.f7609a);
        this.f7470a.startService(b.f(this.f7470a, u.a(aVar)));
    }

    public void a(@NonNull String str) {
        this.f7470a.startService(b.g(this.f7470a, str));
    }

    public void c(@NonNull a... aVarArr) {
        for (a b10 : aVarArr) {
            b(b10);
        }
    }

    public boolean e() {
        return true;
    }
}
