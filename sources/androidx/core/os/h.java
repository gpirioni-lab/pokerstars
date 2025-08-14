package androidx.core.os;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.core.util.i;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

public final class h {

    private static class a implements Executor {

        /* renamed from: a  reason: collision with root package name */
        private final Handler f4544a;

        a(@NonNull Handler handler) {
            this.f4544a = (Handler) i.g(handler);
        }

        public void execute(@NonNull Runnable runnable) {
            if (!this.f4544a.post((Runnable) i.g(runnable))) {
                throw new RejectedExecutionException(this.f4544a + " is shutting down");
            }
        }
    }

    @NonNull
    public static Executor a(@NonNull Handler handler) {
        return new a(handler);
    }
}
