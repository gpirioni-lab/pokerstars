package qn;

import java.util.List;
import ln.k2;
import org.jetbrains.annotations.NotNull;
import sk.i;

public final class x {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f45905a = true;

    private static final y a(Throwable th2, String str) {
        if (f45905a) {
            return new y(th2, str);
        }
        if (th2 != null) {
            throw th2;
        }
        d();
        throw new i();
    }

    static /* synthetic */ y b(Throwable th2, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            th2 = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        return a(th2, str);
    }

    public static final boolean c(@NotNull k2 k2Var) {
        return k2Var.b1() instanceof y;
    }

    @NotNull
    public static final Void d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    @NotNull
    public static final k2 e(@NotNull v vVar, @NotNull List<? extends v> list) {
        try {
            return vVar.b(list);
        } catch (Throwable th2) {
            return a(th2, vVar.a());
        }
    }
}
