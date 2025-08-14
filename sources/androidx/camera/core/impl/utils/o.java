package androidx.camera.core.impl.utils;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.os.j;

@RequiresApi
public final class o {

    /* renamed from: a  reason: collision with root package name */
    private static volatile Handler f2461a;

    private o() {
    }

    @NonNull
    public static Handler a() {
        if (f2461a != null) {
            return f2461a;
        }
        synchronized (o.class) {
            if (f2461a == null) {
                f2461a = j.a(Looper.getMainLooper());
            }
        }
        return f2461a;
    }
}
