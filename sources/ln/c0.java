package ln;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public class c0 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f43725b = AtomicIntegerFieldUpdater.newUpdater(c0.class, "_handled");
    private volatile int _handled;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Throwable f43726a;

    public c0(@NotNull Throwable th2, boolean z10) {
        this.f43726a = th2;
        this._handled = z10 ? 1 : 0;
    }

    public final boolean a() {
        return f43725b.get(this) != 0;
    }

    public final boolean b() {
        return f43725b.compareAndSet(this, 0, 1);
    }

    @NotNull
    public String toString() {
        return q0.a(this) + '[' + this.f43726a + ']';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(Throwable th2, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(th2, (i10 & 2) != 0 ? false : z10);
    }
}
