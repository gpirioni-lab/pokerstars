package ln;

import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

final class g<T> extends a<T> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Thread f43753d;

    /* renamed from: e  reason: collision with root package name */
    private final i1 f43754e;

    public g(@NotNull CoroutineContext coroutineContext, @NotNull Thread thread, i1 i1Var) {
        super(coroutineContext, true, true);
        this.f43753d = thread;
        this.f43754e = i1Var;
    }

    /* access modifiers changed from: protected */
    public void C(Object obj) {
        if (!Intrinsics.a(Thread.currentThread(), this.f43753d)) {
            Thread thread = this.f43753d;
            c.a();
            LockSupport.unpark(thread);
        }
    }

    public final T V0() {
        long j10;
        c.a();
        try {
            i1 i1Var = this.f43754e;
            c0 c0Var = null;
            if (i1Var != null) {
                i1.h1(i1Var, false, 1, (Object) null);
            }
            while (!Thread.interrupted()) {
                i1 i1Var2 = this.f43754e;
                if (i1Var2 != null) {
                    j10 = i1Var2.k1();
                } else {
                    j10 = Long.MAX_VALUE;
                }
                if (!b()) {
                    c.a();
                    LockSupport.parkNanos(this, j10);
                } else {
                    i1 i1Var3 = this.f43754e;
                    if (i1Var3 != null) {
                        i1.c1(i1Var3, false, 1, (Object) null);
                    }
                    c.a();
                    T h10 = h2.h(j0());
                    if (h10 instanceof c0) {
                        c0Var = (c0) h10;
                    }
                    if (c0Var == null) {
                        return h10;
                    }
                    throw c0Var.f43726a;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            H(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            c.a();
            throw th2;
        }
    }

    /* access modifiers changed from: protected */
    public boolean n0() {
        return true;
    }
}
