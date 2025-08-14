package tf;

import com.pokerstars.mf.e1;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRTimeZone;
import org.jetbrains.annotations.NotNull;

public final class r extends q {
    @NotNull
    private static final String A0 = "";
    @NotNull

    /* renamed from: v0  reason: collision with root package name */
    public static final r f39926v0 = new r();

    /* renamed from: w0  reason: collision with root package name */
    private static final boolean f39927w0 = true;

    /* renamed from: x0  reason: collision with root package name */
    private static final boolean f39928x0 = true;

    /* renamed from: y0  reason: collision with root package name */
    private static final boolean f39929y0 = true;

    /* renamed from: z0  reason: collision with root package name */
    private static final boolean f39930z0 = false;

    private r() {
        super("net", PYRLicense.PYRL_NET, e1.PLAY, PYRTimeZone.PYRTZ_ET, 3);
    }

    public boolean A0() {
        return f39928x0;
    }

    public boolean B0() {
        return f39927w0;
    }

    public boolean C0() {
        return f39929y0;
    }

    public boolean D0() {
        return f39930z0;
    }

    @NotNull
    public String G() {
        return A0;
    }

    @NotNull
    public String K0(@NotNull String str) {
        return r.B(str, "nl", true) ? "NO" : super.K0(str);
    }

    public boolean d(@NotNull String str, String str2) {
        return true;
    }
}
