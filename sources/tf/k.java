package tf;

import com.pokerstars.mf.e1;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRTimeZone;
import org.jetbrains.annotations.NotNull;

public final class k extends q {
    private static final boolean A0 = true;
    private static final boolean B0 = true;
    private static final boolean C0 = true;
    private static final boolean D0 = true;
    @NotNull

    /* renamed from: v0  reason: collision with root package name */
    public static final k f39850v0 = new k();

    /* renamed from: w0  reason: collision with root package name */
    private static final boolean f39851w0 = true;

    /* renamed from: x0  reason: collision with root package name */
    private static final boolean f39852x0 = true;

    /* renamed from: y0  reason: collision with root package name */
    private static final boolean f39853y0 = true;

    /* renamed from: z0  reason: collision with root package name */
    private static final boolean f39854z0 = false;

    private k() {
        super("es", PYRLicense.PYRL_ES, e1.EUR, PYRTimeZone.PYRTZ_CET, 8);
    }

    public boolean B0() {
        return B0;
    }

    public boolean I() {
        return f39851w0;
    }

    public boolean L() {
        return f39852x0;
    }

    public boolean W() {
        return C0;
    }

    public boolean d0() {
        return f39853y0;
    }

    @NotNull
    public String e(@NotNull String str, @NotNull String str2) {
        boolean z10;
        boolean z11 = true;
        if (str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (str2.length() != 0) {
                z11 = false;
            }
            if (!z11) {
                return str2 + " " + str;
            }
        }
        return str2 + str;
    }

    public boolean j() {
        return A0;
    }

    public boolean l0() {
        return D0;
    }

    public boolean v() {
        return f39854z0;
    }
}
