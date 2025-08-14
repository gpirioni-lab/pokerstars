package tf;

import com.pokerstars.mf.e1;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRStarsRewardStatus;
import com.pokerstars.mpsrv.PYRTimeZone;
import org.jetbrains.annotations.NotNull;

public final class w extends q {
    @NotNull
    private static final String A0 = "sn.change.exclusion_se24h";
    private static final boolean B0 = true;
    @NotNull

    /* renamed from: v0  reason: collision with root package name */
    public static final w f39949v0 = new w();

    /* renamed from: w0  reason: collision with root package name */
    private static final int f39950w0 = 0;

    /* renamed from: x0  reason: collision with root package name */
    private static final boolean f39951x0 = true;

    /* renamed from: y0  reason: collision with root package name */
    private static final boolean f39952y0 = false;
    @NotNull

    /* renamed from: z0  reason: collision with root package name */
    private static final String f39953z0 = "sn.menu-responsible-gaming";

    private w() {
        super("se", PYRLicense.PYRL_SE, e1.SEK, PYRTimeZone.PYRTZ_CET, 20);
    }

    public int A() {
        return f39950w0;
    }

    public boolean B0() {
        return B0;
    }

    public boolean E() {
        return f39952y0;
    }

    public boolean Q() {
        return f39951x0;
    }

    @NotNull
    public String U() {
        return f39953z0;
    }

    @NotNull
    public String Y() {
        return A0;
    }

    @NotNull
    public String a0() {
        String a02 = super.a0();
        String r10 = z2.r("TXTCLI_Session", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        return r10 + ": " + a02;
    }

    public boolean p0(PYRStarsRewardStatus pYRStarsRewardStatus) {
        if (super.p0(pYRStarsRewardStatus) || pYRStarsRewardStatus == PYRStarsRewardStatus.PYRRS_Excluded) {
            return true;
        }
        return false;
    }

    @NotNull
    public e1 s() {
        return e1.SEK;
    }
}
