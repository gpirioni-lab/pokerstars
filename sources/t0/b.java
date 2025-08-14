package t0;

import androidx.annotation.RequiresApi;
import java.util.concurrent.Executor;

@RequiresApi
final class b implements Executor {

    /* renamed from: a  reason: collision with root package name */
    private static volatile b f14928a;

    b() {
    }

    static Executor a() {
        if (f14928a != null) {
            return f14928a;
        }
        synchronized (b.class) {
            if (f14928a == null) {
                f14928a = new b();
            }
        }
        return f14928a;
    }

    public void execute(Runnable runnable) {
        runnable.run();
    }
}
