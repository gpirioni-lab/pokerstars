package sn;

import ln.q0;
import org.jetbrains.annotations.NotNull;

public final class k extends h {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final Runnable f46457c;

    public k(@NotNull Runnable runnable, long j10, @NotNull i iVar) {
        super(j10, iVar);
        this.f46457c = runnable;
    }

    public void run() {
        try {
            this.f46457c.run();
        } finally {
            this.f46455b.a();
        }
    }

    @NotNull
    public String toString() {
        return "Task[" + q0.a(this.f46457c) + '@' + q0.b(this.f46457c) + ", " + this.f46454a + ", " + this.f46455b + ']';
    }
}
