package bn;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public final class c extends d {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Runnable f41411c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Function1<InterruptedException, Unit> f41412d;

    public c(@NotNull Lock lock, @NotNull Runnable runnable, @NotNull Function1<? super InterruptedException, Unit> function1) {
        super(lock);
        this.f41411c = runnable;
        this.f41412d = function1;
    }

    public void lock() {
        while (!a().tryLock(50, TimeUnit.MILLISECONDS)) {
            try {
                this.f41411c.run();
            } catch (InterruptedException e10) {
                this.f41412d.invoke(e10);
                return;
            }
        }
    }

    public c(@NotNull Runnable runnable, @NotNull Function1<? super InterruptedException, Unit> function1) {
        this(new ReentrantLock(), runnable, function1);
    }
}
