package mn;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.annotation.VisibleForTesting;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public static final e f44023a;
    private static volatile Choreographer choreographer;

    static {
        Object obj;
        e eVar = null;
        try {
            t.a aVar = t.f39789b;
            obj = t.b(new d(a(Looper.getMainLooper(), true), (String) null, 2, (DefaultConstructorMarker) null));
        } catch (Throwable th2) {
            t.a aVar2 = t.f39789b;
            obj = t.b(u.a(th2));
        }
        if (!t.g(obj)) {
            eVar = obj;
        }
        f44023a = eVar;
    }

    @NotNull
    @VisibleForTesting
    public static final Handler a(@NotNull Looper looper, boolean z10) {
        if (!z10) {
            return new Handler(looper);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return (Handler) Handler.class.getDeclaredMethod("createAsync", new Class[]{Looper.class}).invoke((Object) null, new Object[]{looper});
        }
        Class<Handler> cls = Handler.class;
        try {
            return cls.getDeclaredConstructor(new Class[]{Looper.class, Handler.Callback.class, Boolean.TYPE}).newInstance(new Object[]{looper, null, Boolean.TRUE});
        } catch (NoSuchMethodException unused) {
            return new Handler(looper);
        }
    }
}
