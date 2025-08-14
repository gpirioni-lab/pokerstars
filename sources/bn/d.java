package bn;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public class d implements k {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Lock f41413b;

    public d(@NotNull Lock lock) {
        this.f41413b = lock;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final Lock a() {
        return this.f41413b;
    }

    public void lock() {
        this.f41413b.lock();
    }

    public void unlock() {
        this.f41413b.unlock();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Lock lock, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new ReentrantLock() : lock);
    }
}
