package wf;

import com.pokerstars.mpsrv.Configuration;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class o0 extends m0 {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f40671c;

    public o0(@NotNull s0 s0Var, @NotNull String str) {
        super(s0Var);
        this.f40671c = str;
    }

    @NotNull
    public b1 b(@NotNull String str) {
        if (r.E(str)) {
            return b1.Empty;
        }
        if (!Intrinsics.a(str, Configuration.getPassword())) {
            return b1.Invalid;
        }
        if (str.length() >= getConfig().getMin() || !Intrinsics.a(this.f40671c, "ACTIVATE")) {
            return b1.Valid;
        }
        return b1.Min;
    }
}
