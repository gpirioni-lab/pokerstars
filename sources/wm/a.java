package wm;

import kotlin.reflect.jvm.internal.impl.types.g0;
import org.jetbrains.annotations.NotNull;

public abstract class a implements g {

    /* renamed from: a  reason: collision with root package name */
    protected final g0 f46695a;

    /* renamed from: b  reason: collision with root package name */
    private final g f46696b;

    public a(@NotNull g0 g0Var, g gVar) {
        if (g0Var == null) {
            c(0);
        }
        this.f46695a = g0Var;
        this.f46696b = gVar == null ? this : gVar;
    }

    private static /* synthetic */ void c(int i10) {
        String str = (i10 == 1 || i10 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i10 == 1 || i10 == 2) ? 2 : 3)];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[0] = "receiverType";
        }
        if (i10 == 1) {
            objArr[1] = "getType";
        } else if (i10 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[1] = "getOriginal";
        }
        if (!(i10 == 1 || i10 == 2)) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        throw ((i10 == 1 || i10 == 2) ? new IllegalStateException(format) : new IllegalArgumentException(format));
    }

    @NotNull
    public g0 getType() {
        g0 g0Var = this.f46695a;
        if (g0Var == null) {
            c(1);
        }
        return g0Var;
    }
}
