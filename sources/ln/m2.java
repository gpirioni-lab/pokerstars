package ln;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.a;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

public final class m2 extends a implements y1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final m2 f43810a = new m2();

    private m2() {
        super(y1.f43843c0);
    }

    @NotNull
    public e1 A(boolean z10, boolean z11, @NotNull Function1<? super Throwable, Unit> function1) {
        return n2.f43811a;
    }

    @NotNull
    public CancellationException D() {
        throw new IllegalStateException("This job is always active");
    }

    @NotNull
    public e1 V(@NotNull Function1<? super Throwable, Unit> function1) {
        return n2.f43811a;
    }

    public void a(CancellationException cancellationException) {
    }

    public boolean b() {
        return false;
    }

    @NotNull
    public u f0(@NotNull w wVar) {
        return n2.f43811a;
    }

    @NotNull
    public Sequence<y1> getChildren() {
        return o.e();
    }

    public y1 getParent() {
        return null;
    }

    public boolean isActive() {
        return true;
    }

    public boolean isCancelled() {
        return false;
    }

    public Object q0(@NotNull d<? super Unit> dVar) {
        throw new UnsupportedOperationException("This job is always active");
    }

    public boolean start() {
        return false;
    }

    @NotNull
    public String toString() {
        return "NonCancellable";
    }
}
