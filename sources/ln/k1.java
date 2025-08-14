package ln;

import java.util.concurrent.locks.LockSupport;
import ln.j1;
import org.jetbrains.annotations.NotNull;

public abstract class k1 extends i1 {
    /* access modifiers changed from: protected */
    @NotNull
    public abstract Thread n1();

    /* access modifiers changed from: protected */
    public void o1(long j10, @NotNull j1.c cVar) {
        r0.f43823h.y1(j10, cVar);
    }

    /* access modifiers changed from: protected */
    public final void p1() {
        Thread n12 = n1();
        if (Thread.currentThread() != n12) {
            c.a();
            LockSupport.unpark(n12);
        }
    }
}
