package tj;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;
import rj.m;

final class c extends m {

    /* renamed from: b  reason: collision with root package name */
    private final Handler f40005b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f40006c;

    private static final class a extends m.c {

        /* renamed from: a  reason: collision with root package name */
        private final Handler f40007a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f40008b;

        /* renamed from: c  reason: collision with root package name */
        private volatile boolean f40009c;

        a(Handler handler, boolean z10) {
            this.f40007a = handler;
            this.f40008b = z10;
        }

        @SuppressLint({"NewApi"})
        public uj.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            } else if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            } else if (this.f40009c) {
                return uj.c.a();
            } else {
                b bVar = new b(this.f40007a, nk.a.r(runnable));
                Message obtain = Message.obtain(this.f40007a, bVar);
                obtain.obj = this;
                if (this.f40008b) {
                    obtain.setAsynchronous(true);
                }
                this.f40007a.sendMessageDelayed(obtain, timeUnit.toMillis(j10));
                if (!this.f40009c) {
                    return bVar;
                }
                this.f40007a.removeCallbacks(bVar);
                return uj.c.a();
            }
        }

        public void dispose() {
            this.f40009c = true;
            this.f40007a.removeCallbacksAndMessages(this);
        }

        public boolean isDisposed() {
            return this.f40009c;
        }
    }

    private static final class b implements Runnable, uj.b {

        /* renamed from: a  reason: collision with root package name */
        private final Handler f40010a;

        /* renamed from: b  reason: collision with root package name */
        private final Runnable f40011b;

        /* renamed from: c  reason: collision with root package name */
        private volatile boolean f40012c;

        b(Handler handler, Runnable runnable) {
            this.f40010a = handler;
            this.f40011b = runnable;
        }

        public void dispose() {
            this.f40010a.removeCallbacks(this);
            this.f40012c = true;
        }

        public boolean isDisposed() {
            return this.f40012c;
        }

        public void run() {
            try {
                this.f40011b.run();
            } catch (Throwable th2) {
                nk.a.p(th2);
            }
        }
    }

    c(Handler handler, boolean z10) {
        this.f40005b = handler;
        this.f40006c = z10;
    }

    public m.c a() {
        return new a(this.f40005b, this.f40006c);
    }

    @SuppressLint({"NewApi"})
    public uj.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        } else if (timeUnit != null) {
            b bVar = new b(this.f40005b, nk.a.r(runnable));
            Message obtain = Message.obtain(this.f40005b, bVar);
            if (this.f40006c) {
                obtain.setAsynchronous(true);
            }
            this.f40005b.sendMessageDelayed(obtain, timeUnit.toMillis(j10));
            return bVar;
        } else {
            throw new NullPointerException("unit == null");
        }
    }
}
