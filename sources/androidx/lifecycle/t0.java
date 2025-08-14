package androidx.lifecycle;

import android.os.Handler;
import androidx.lifecycle.m;
import org.jetbrains.annotations.NotNull;

public class t0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final x f5992a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Handler f5993b = new Handler();

    /* renamed from: c  reason: collision with root package name */
    private a f5994c;

    public static final class a implements Runnable {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final x f5995a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final m.a f5996b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f5997c;

        public a(@NotNull x xVar, @NotNull m.a aVar) {
            this.f5995a = xVar;
            this.f5996b = aVar;
        }

        public void run() {
            if (!this.f5997c) {
                this.f5995a.i(this.f5996b);
                this.f5997c = true;
            }
        }
    }

    public t0(@NotNull v vVar) {
        this.f5992a = new x(vVar);
    }

    private final void f(m.a aVar) {
        a aVar2 = this.f5994c;
        if (aVar2 != null) {
            aVar2.run();
        }
        a aVar3 = new a(this.f5992a, aVar);
        this.f5994c = aVar3;
        this.f5993b.postAtFrontOfQueue(aVar3);
    }

    @NotNull
    public m a() {
        return this.f5992a;
    }

    public void b() {
        f(m.a.ON_START);
    }

    public void c() {
        f(m.a.ON_CREATE);
    }

    public void d() {
        f(m.a.ON_STOP);
        f(m.a.ON_DESTROY);
    }

    public void e() {
        f(m.a.ON_START);
    }
}
