package ln;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class z1 extends CancellationException {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final transient y1 f43849a;

    public z1(@NotNull String str, Throwable th2, @NotNull y1 y1Var) {
        super(str);
        this.f43849a = y1Var;
        if (th2 != null) {
            initCause(th2);
        }
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof z1) {
                z1 z1Var = (z1) obj;
                if (!Intrinsics.a(z1Var.getMessage(), getMessage()) || !Intrinsics.a(z1Var.f43849a, this.f43849a) || !Intrinsics.a(z1Var.getCause(), getCause())) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @NotNull
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        int hashCode = ((getMessage().hashCode() * 31) + this.f43849a.hashCode()) * 31;
        Throwable cause = getCause();
        return hashCode + (cause != null ? cause.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return super.toString() + "; job=" + this.f43849a;
    }
}
