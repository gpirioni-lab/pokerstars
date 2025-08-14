package tf;

import com.pokerstars.mf.e1;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRTimeZone;
import org.jetbrains.annotations.NotNull;

public final class s extends q {
    private static final boolean A0 = false;
    @NotNull

    /* renamed from: v0  reason: collision with root package name */
    public static final s f39931v0 = new s();

    /* renamed from: w0  reason: collision with root package name */
    private static final boolean f39932w0 = true;

    /* renamed from: x0  reason: collision with root package name */
    private static final boolean f39933x0 = true;

    /* renamed from: y0  reason: collision with root package name */
    private static final boolean f39934y0 = true;

    /* renamed from: z0  reason: collision with root package name */
    private static final boolean f39935z0 = true;

    private s() {
        super("nl", PYRLicense.PYRL_NL, e1.EUR, PYRTimeZone.PYRTZ_CET, 26);
    }

    public boolean B0() {
        return f39934y0;
    }

    public boolean S() {
        return f39935z0;
    }

    @NotNull
    public String a0() {
        String a02 = super.a0();
        String r10 = z2.r("TXTCLI_Session", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        return r10 + ": " + a02;
    }

    public boolean f0() {
        return f39933x0;
    }

    public boolean y() {
        return f39932w0;
    }

    public boolean y0() {
        return A0;
    }
}
