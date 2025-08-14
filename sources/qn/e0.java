package qn;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import ln.o2;
import org.jetbrains.annotations.NotNull;
import qn.e0;

public abstract class e0<S extends e0<S>> extends e<S> implements o2 {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f45846d = AtomicIntegerFieldUpdater.newUpdater(e0.class, "cleanedAndPointers");

    /* renamed from: c  reason: collision with root package name */
    public final long f45847c;
    private volatile int cleanedAndPointers;

    public e0(long j10, S s10, int i10) {
        super(s10);
        this.f45847c = j10;
        this.cleanedAndPointers = i10 << 16;
    }

    public boolean h() {
        return f45846d.get(this) == n() && !i();
    }

    public final boolean m() {
        return f45846d.addAndGet(this, -65536) == n() && !i();
    }

    public abstract int n();

    public abstract void o(int i10, Throwable th2, @NotNull CoroutineContext coroutineContext);

    public final void p() {
        if (f45846d.incrementAndGet(this) == n()) {
            k();
        }
    }

    public final boolean q() {
        int i10;
        boolean z10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f45846d;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != n() || i()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 65536 + i10));
        return true;
    }
}
