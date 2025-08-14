package ln;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

final class w1 extends a2 {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f43837f = AtomicIntegerFieldUpdater.newUpdater(w1.class, "_invoked");
    private volatile int _invoked;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Function1<Throwable, Unit> f43838e;

    public w1(@NotNull Function1<? super Throwable, Unit> function1) {
        this.f43838e = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        v((Throwable) obj);
        return Unit.f39065a;
    }

    public void v(Throwable th2) {
        if (f43837f.compareAndSet(this, 0, 1)) {
            this.f43838e.invoke(th2);
        }
    }
}
