package tf;

import com.pokerstars.mf.e1;
import com.pokerstars.mf.l1;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRTimeZone;
import org.jetbrains.annotations.NotNull;

public final class m extends q {
    @NotNull

    /* renamed from: v0  reason: collision with root package name */
    public static final m f39858v0 = new m();

    /* renamed from: w0  reason: collision with root package name */
    private static final boolean f39859w0 = true;

    /* renamed from: x0  reason: collision with root package name */
    private static final boolean f39860x0;

    /* renamed from: y0  reason: collision with root package name */
    private static final boolean f39861y0 = false;

    /* renamed from: z0  reason: collision with root package name */
    private static final boolean f39862z0 = true;

    static {
        boolean z10;
        if (l1.j() || l1.i()) {
            z10 = true;
        } else {
            z10 = false;
        }
        f39860x0 = z10;
    }

    private m() {
        super("fr", PYRLicense.PYRL_FR, e1.EUR, PYRTimeZone.PYRTZ_CET, 6);
    }

    public boolean A0() {
        return f39861y0;
    }

    public boolean B0() {
        return f39860x0;
    }

    public boolean K() {
        return f39862z0;
    }
}
