package t3;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import s3.s;

public class d implements c {

    /* renamed from: a  reason: collision with root package name */
    private final s f15016a;

    /* renamed from: b  reason: collision with root package name */
    final Handler f15017b = new Handler(Looper.getMainLooper());

    /* renamed from: c  reason: collision with root package name */
    private final Executor f15018c = new a();

    class a implements Executor {
        a() {
        }

        public void execute(@NonNull Runnable runnable) {
            d.this.f15017b.post(runnable);
        }
    }

    public d(@NonNull Executor executor) {
        this.f15016a = new s(executor);
    }

    @NonNull
    public Executor a() {
        return this.f15018c;
    }

    public /* synthetic */ void c(Runnable runnable) {
        b.a(this, runnable);
    }

    @NonNull
    /* renamed from: d */
    public s b() {
        return this.f15016a;
    }
}
