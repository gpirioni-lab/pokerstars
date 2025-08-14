package tf;

import com.pokerstars.mf.e1;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRTimeZone;
import org.jetbrains.annotations.NotNull;

public final class f extends q {
    @NotNull

    /* renamed from: v0  reason: collision with root package name */
    public static final f f39827v0 = new f();
    @NotNull

    /* renamed from: w0  reason: collision with root package name */
    private static final String f39828w0 = "starsaccount.com";
    @NotNull

    /* renamed from: x0  reason: collision with root package name */
    private static final String f39829x0 = ("pokerstarscasino" + ".com");

    /* renamed from: y0  reason: collision with root package name */
    private static final boolean f39830y0 = true;
    @NotNull

    /* renamed from: z0  reason: collision with root package name */
    private static final String f39831z0 = "";

    private f() {
        super("com", PYRLicense.PYRL_COM, e1.USD, PYRTimeZone.PYRTZ_WET, 2);
    }

    public boolean B0() {
        return f39830y0;
    }

    @NotNull
    public String G() {
        return f39831z0;
    }

    @NotNull
    public String K0(@NotNull String str) {
        return r.B(str, "nl", true) ? "NO" : super.K0(str);
    }

    @NotNull
    public String h() {
        return f39829x0;
    }

    @NotNull
    public String i0() {
        return f39828w0;
    }

    public boolean x0(String str, boolean z10) {
        return z10 && r.B("RU", str, true);
    }
}
