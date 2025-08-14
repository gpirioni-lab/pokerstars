package androidx.work.impl.foreground;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.z;
import androidx.work.impl.foreground.b;
import androidx.work.p;

public class SystemForegroundService extends z implements b.C0111b {
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static final String f7508f = p.i("SystemFgService");
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private static SystemForegroundService f7509g = null;

    /* renamed from: b  reason: collision with root package name */
    private Handler f7510b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f7511c;

    /* renamed from: d  reason: collision with root package name */
    b f7512d;

    /* renamed from: e  reason: collision with root package name */
    NotificationManager f7513e;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f7514a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Notification f7515b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f7516c;

        a(int i10, Notification notification, int i11) {
            this.f7514a = i10;
            this.f7515b = notification;
            this.f7516c = i11;
        }

        public void run() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31) {
                e.a(SystemForegroundService.this, this.f7514a, this.f7515b, this.f7516c);
            } else if (i10 >= 29) {
                d.a(SystemForegroundService.this, this.f7514a, this.f7515b, this.f7516c);
            } else {
                SystemForegroundService.this.startForeground(this.f7514a, this.f7515b);
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f7518a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Notification f7519b;

        b(int i10, Notification notification) {
            this.f7518a = i10;
            this.f7519b = notification;
        }

        public void run() {
            SystemForegroundService.this.f7513e.notify(this.f7518a, this.f7519b);
        }
    }

    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f7521a;

        c(int i10) {
            this.f7521a = i10;
        }

        public void run() {
            SystemForegroundService.this.f7513e.cancel(this.f7521a);
        }
    }

    @RequiresApi
    static class d {
        static void a(Service service, int i10, Notification notification, int i11) {
            service.startForeground(i10, notification, i11);
        }
    }

    @RequiresApi
    static class e {
        static void a(Service service, int i10, Notification notification, int i11) {
            try {
                service.startForeground(i10, notification, i11);
            } catch (ForegroundServiceStartNotAllowedException e10) {
                p.e().l(SystemForegroundService.f7508f, "Unable to start foreground service", e10);
            }
        }
    }

    private void f() {
        this.f7510b = new Handler(Looper.getMainLooper());
        this.f7513e = (NotificationManager) getApplicationContext().getSystemService("notification");
        b bVar = new b(getApplicationContext());
        this.f7512d = bVar;
        bVar.n(this);
    }

    public void a(int i10, @NonNull Notification notification) {
        this.f7510b.post(new b(i10, notification));
    }

    public void c(int i10, int i11, @NonNull Notification notification) {
        this.f7510b.post(new a(i10, notification, i11));
    }

    public void d(int i10) {
        this.f7510b.post(new c(i10));
    }

    public void onCreate() {
        super.onCreate();
        f7509g = this;
        f();
    }

    public void onDestroy() {
        super.onDestroy();
        this.f7512d.l();
    }

    public int onStartCommand(@Nullable Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f7511c) {
            p.e().f(f7508f, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f7512d.l();
            f();
            this.f7511c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f7512d.m(intent);
        return 3;
    }

    public void stop() {
        this.f7511c = true;
        p.e().a(f7508f, "All commands completed.");
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
        f7509g = null;
        stopSelf();
    }
}
