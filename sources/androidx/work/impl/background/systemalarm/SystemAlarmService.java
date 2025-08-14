package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.lifecycle.z;
import androidx.work.impl.background.systemalarm.g;
import androidx.work.p;
import s3.w;

public class SystemAlarmService extends z implements g.c {

    /* renamed from: d  reason: collision with root package name */
    private static final String f7424d = p.i("SystemAlarmService");

    /* renamed from: b  reason: collision with root package name */
    private g f7425b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f7426c;

    private void e() {
        g gVar = new g(this);
        this.f7425b = gVar;
        gVar.l(this);
    }

    public void b() {
        this.f7426c = true;
        p.e().a(f7424d, "All commands completed in dispatcher");
        w.a();
        stopSelf();
    }

    public void onCreate() {
        super.onCreate();
        e();
        this.f7426c = false;
    }

    public void onDestroy() {
        super.onDestroy();
        this.f7426c = true;
        this.f7425b.j();
    }

    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f7426c) {
            p.e().f(f7424d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            this.f7425b.j();
            e();
            this.f7426c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f7425b.a(intent, i11);
        return 3;
    }
}
