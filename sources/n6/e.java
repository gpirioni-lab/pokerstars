package n6;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    private static final Executor f12940a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static final Executor f12941b = new b();

    class a implements Executor {

        /* renamed from: a  reason: collision with root package name */
        private final Handler f12942a = new Handler(Looper.getMainLooper());

        a() {
        }

        public void execute(@NonNull Runnable runnable) {
            this.f12942a.post(runnable);
        }
    }

    class b implements Executor {
        b() {
        }

        public void execute(@NonNull Runnable runnable) {
            runnable.run();
        }
    }

    public static Executor a() {
        return f12941b;
    }

    public static Executor b() {
        return f12940a;
    }
}
