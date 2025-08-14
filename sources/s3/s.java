package s3;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

public class s implements t3.a {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayDeque<a> f14761a = new ArrayDeque<>();

    /* renamed from: b  reason: collision with root package name */
    private final Executor f14762b;

    /* renamed from: c  reason: collision with root package name */
    private Runnable f14763c;

    /* renamed from: d  reason: collision with root package name */
    final Object f14764d = new Object();

    static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final s f14765a;

        /* renamed from: b  reason: collision with root package name */
        final Runnable f14766b;

        a(@NonNull s sVar, @NonNull Runnable runnable) {
            this.f14765a = sVar;
            this.f14766b = runnable;
        }

        public void run() {
            try {
                this.f14766b.run();
                synchronized (this.f14765a.f14764d) {
                    this.f14765a.a();
                }
            } catch (Throwable th2) {
                synchronized (this.f14765a.f14764d) {
                    this.f14765a.a();
                    throw th2;
                }
            }
        }
    }

    public s(@NonNull Executor executor) {
        this.f14762b = executor;
    }

    /* access modifiers changed from: package-private */
    public void a() {
        Runnable poll = this.f14761a.poll();
        this.f14763c = poll;
        if (poll != null) {
            this.f14762b.execute(poll);
        }
    }

    public void execute(@NonNull Runnable runnable) {
        synchronized (this.f14764d) {
            this.f14761a.add(new a(this, runnable));
            if (this.f14763c == null) {
                a();
            }
        }
    }

    public boolean z0() {
        boolean z10;
        synchronized (this.f14764d) {
            if (!this.f14761a.isEmpty()) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }
}
