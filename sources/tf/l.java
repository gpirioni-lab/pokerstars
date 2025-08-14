package tf;

import com.pokerstars.mf.e1;
import com.pokerstars.mf.w;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRTimeZone;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class l extends q {
    @NotNull

    /* renamed from: v0  reason: collision with root package name */
    public static final l f39855v0 = new l();

    /* renamed from: w0  reason: collision with root package name */
    private static final boolean f39856w0 = true;
    @NotNull

    /* renamed from: x0  reason: collision with root package name */
    private static final String f39857x0;

    static {
        String str;
        if (Intrinsics.a(w.f31753h, "de")) {
            str = "DE";
        } else {
            str = "";
        }
        f39857x0 = str;
    }

    private l() {
        super("eu", PYRLicense.PYRL_EU, e1.EUR, PYRTimeZone.PYRTZ_CET, 7);
    }

    public boolean B0() {
        return f39856w0;
    }

    @NotNull
    public String G() {
        return f39857x0;
    }

    @NotNull
    public String K0(@NotNull String str) {
        return r.B(str, "nl", true) ? "IE" : super.K0(str);
    }

    public boolean x0(String str, boolean z10) {
        return z10 && r.B("RU", str, true);
    }
}
