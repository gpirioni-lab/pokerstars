package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ProfileInstallerInitializer implements e3.a<c> {

    @RequiresApi
    private static class a {
        public static void c(Runnable runnable) {
            Choreographer.getInstance().postFrameCallback(new l(runnable));
        }
    }

    @RequiresApi
    private static class b {
        public static Handler a(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    public static class c {
    }

    /* access modifiers changed from: private */
    public static void j(@NonNull Context context) {
        new ThreadPoolExecutor(0, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new k(context));
    }

    @NonNull
    /* renamed from: d */
    public c create(@NonNull Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new c();
        }
        e(context.getApplicationContext());
        return new c();
    }

    @NonNull
    public List<Class<? extends e3.a<?>>> dependencies() {
        return Collections.emptyList();
    }

    /* access modifiers changed from: package-private */
    @RequiresApi
    public void e(@NonNull Context context) {
        a.c(new i(this, context));
    }

    /* access modifiers changed from: package-private */
    /* renamed from: f */
    public void g(@NonNull Context context) {
        Handler handler;
        if (Build.VERSION.SDK_INT >= 28) {
            handler = b.a(Looper.getMainLooper());
        } else {
            handler = new Handler(Looper.getMainLooper());
        }
        handler.postDelayed(new j(context), (long) (new Random().nextInt(Math.max(1000, 1)) + 5000));
    }
}
