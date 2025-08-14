package com.liveperson.messaging.background;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.annotation.Nullable;
import sa.n0;
import x7.g;

public class BackgroundActionsService extends Service {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public c f21091a;

    /* renamed from: b  reason: collision with root package name */
    private final b f21092b = new a();

    class a implements b {
        a() {
        }

        public void a(String str) {
            if (BackgroundActionsService.this.f21091a == null) {
                return;
            }
            if (!BackgroundActionsService.this.f21091a.a()) {
                u7.c.f17176a.a("BackgroundActionsService", "onFail: all service actions are done. Stop service");
                BackgroundActionsService.this.stopSelf();
                BackgroundActionsService.this.f(str);
                return;
            }
            u7.c.f17176a.a("BackgroundActionsService", "onFail: there are still pending service actions. Service still running...");
        }

        public void onSuccess(String str) {
            if (BackgroundActionsService.this.f21091a == null) {
                return;
            }
            if (!BackgroundActionsService.this.f21091a.a()) {
                u7.c.f17176a.a("BackgroundActionsService", "onSuccess: all service actions are done. Stop service");
                BackgroundActionsService.this.stopSelf();
                BackgroundActionsService.this.f(str);
                return;
            }
            u7.c.f17176a.a("BackgroundActionsService", "onSuccess: there are still pending service actions. Service still running...");
        }
    }

    public interface b {
        void a(String str);

        void onSuccess(String str);
    }

    public interface c {
        boolean a();

        void b(Intent intent, b bVar);
    }

    private Notification.Builder c(boolean z10) {
        int i10;
        String str;
        if (z10) {
            i10 = 17301640;
            str = getString(g.uploading_image);
        } else {
            i10 = 17301633;
            str = getString(g.downloading_image);
        }
        return new t7.a(this, str, (String) null).c(i10).d(e()).a();
    }

    private Notification.Builder d(boolean z10) {
        Notification.Builder builder;
        if (z10) {
            builder = n0.b().a().J();
        } else {
            builder = n0.b().a().I();
        }
        if (builder == null) {
            return c(z10);
        }
        return builder;
    }

    private PendingIntent e() {
        return n0.b().a().K();
    }

    /* access modifiers changed from: private */
    public void f(String str) {
        n0.b().a().R0(str);
    }

    private void g(String str) {
        n0.b().a().Q0(str);
    }

    private void h(boolean z10) {
        startForeground(17, d(z10).build());
    }

    @Nullable
    public IBinder onBind(Intent intent) {
        u7.c.f17176a.p("BackgroundActionsService", "onBind: Service onBind. Should not be used");
        return null;
    }

    public int onStartCommand(Intent intent, int i10, int i11) {
        int intExtra = intent.getIntExtra("extra_action_type", -1);
        if (intExtra == -1) {
            u7.c.f17176a.d("BackgroundActionsService", r7.a.ERR_0000009D, "onStartCommand: Error getting type. aborting");
            return 2;
        }
        d H = n0.b().a().H();
        this.f21091a = H;
        if (!(H instanceof c)) {
            u7.c.f17176a.d("BackgroundActionsService", r7.a.ERR_0000009E, "onStartCommand: FileSharingManager does not implement ServiceActioner");
            return 2;
        }
        if (Build.VERSION.SDK_INT >= 28 && androidx.core.content.a.checkSelfPermission(getApplicationContext(), "android.permission.FOREGROUND_SERVICE") != 0) {
            u7.c.f17176a.p("BackgroundActionsService", "permission android.permission.FOREGROUND_SERVICE not granted.");
        } else if (intExtra == 1) {
            u7.c.f17176a.a("BackgroundActionsService", "onStartCommand: got new file upload command through service");
            h(true);
        } else if (intExtra == 2) {
            u7.c.f17176a.a("BackgroundActionsService", "onStartCommand: got new file download command through service");
            h(false);
        } else if (intExtra == 3) {
            u7.c.f17176a.a("BackgroundActionsService", "onStartCommand: got new file re-upload command through service");
            h(true);
        }
        g(intent.getStringExtra("service_extra_brand_id"));
        this.f21091a.b(intent, this.f21092b);
        return 2;
    }
}
