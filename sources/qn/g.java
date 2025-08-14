package qn;

import java.util.Collection;
import java.util.ServiceLoader;
import ln.k0;
import org.jetbrains.annotations.NotNull;

public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final Collection<k0> f45849a;

    static {
        Class<k0> cls = k0.class;
        f45849a = q.I(o.c(ServiceLoader.load(cls, cls.getClassLoader()).iterator()));
    }

    @NotNull
    public static final Collection<k0> a() {
        return f45849a;
    }

    public static final void b(@NotNull Throwable th2) {
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th2);
    }
}
