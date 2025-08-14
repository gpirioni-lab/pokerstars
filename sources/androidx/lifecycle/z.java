package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.jetbrains.annotations.NotNull;

public class z extends Service implements v {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final t0 f6027a = new t0(this);

    @NotNull
    public m getLifecycle() {
        return this.f6027a.a();
    }

    public IBinder onBind(@NotNull Intent intent) {
        this.f6027a.b();
        return null;
    }

    public void onCreate() {
        this.f6027a.c();
        super.onCreate();
    }

    public void onDestroy() {
        this.f6027a.d();
        super.onDestroy();
    }

    public void onStart(Intent intent, int i10) {
        this.f6027a.e();
        super.onStart(intent, i10);
    }

    public int onStartCommand(Intent intent, int i10, int i11) {
        return super.onStartCommand(intent, i10, i11);
    }
}
