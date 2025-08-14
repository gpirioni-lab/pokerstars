package androidx.lifecycle;

import java.util.ArrayDeque;
import java.util.Queue;
import kotlin.coroutines.CoroutineContext;
import ln.c1;
import ln.k2;
import org.jetbrains.annotations.NotNull;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    private boolean f5930a = true;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5931b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f5932c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Queue<Runnable> f5933d = new ArrayDeque();

    /* access modifiers changed from: private */
    public static final void d(i iVar, Runnable runnable) {
        iVar.f(runnable);
    }

    private final void f(Runnable runnable) {
        if (this.f5933d.offer(runnable)) {
            e();
            return;
        }
        throw new IllegalStateException("cannot enqueue any more runnables".toString());
    }

    public final boolean b() {
        return this.f5931b || !this.f5930a;
    }

    public final void c(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        k2 b12 = c1.c().b1();
        if (b12.Z0(coroutineContext) || b()) {
            b12.X0(coroutineContext, new h(this, runnable));
        } else {
            f(runnable);
        }
    }

    public final void e() {
        if (!this.f5932c) {
            boolean z10 = false;
            z10 = true;
            try {
                while (true) {
                    if (!(this.f5933d.isEmpty() ^ z10)) {
                        break;
                    } else if (!b()) {
                        break;
                    } else {
                        Runnable poll = this.f5933d.poll();
                        if (poll != null) {
                            poll.run();
                        }
                    }
                }
                this.f5932c = z10;
            } finally {
                this.f5932c = z10;
            }
        }
    }

    public final void g() {
        this.f5931b = true;
        e();
    }

    public final void h() {
        this.f5930a = true;
    }

    public final void i() {
        if (this.f5930a) {
            if (!this.f5931b) {
                this.f5930a = false;
                e();
                return;
            }
            throw new IllegalStateException("Cannot resume a finished dispatcher".toString());
        }
    }
}
