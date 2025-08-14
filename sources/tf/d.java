package tf;

import com.pokerstars.mf.e1;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRTimeZone;
import com.pokerstars.mpsrv.Translation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class d extends q {
    private static final boolean A0 = true;
    private static final boolean B0 = true;
    private static final boolean C0 = true;
    @NotNull
    private static final m D0 = o.a(a.f39821l);
    private static final boolean E0 = true;
    @NotNull

    /* renamed from: v0  reason: collision with root package name */
    public static final d f39816v0 = new d();
    @NotNull

    /* renamed from: w0  reason: collision with root package name */
    private static final String f39817w0 = ("on.pokerstarscasino" + ".ca");
    @NotNull

    /* renamed from: x0  reason: collision with root package name */
    private static final String f39818x0 = "on.starsaccount.ca";
    @NotNull

    /* renamed from: y0  reason: collision with root package name */
    private static final String f39819y0 = "CA";

    /* renamed from: z0  reason: collision with root package name */
    private static final boolean f39820z0 = true;

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f39821l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return z2.r("TXTCLI_Gambling_is_supposed_to_be_fun_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
    }

    private d() {
        super("caon", PYRLicense.PYRL_CAON, e1.CAD, PYRTimeZone.PYRTZ_EST, 27);
    }

    public boolean B0() {
        return f39820z0;
    }

    @NotNull
    public String G() {
        return f39819y0;
    }

    public boolean N() {
        return C0;
    }

    public String c() {
        return Translation.getGamblingProblemWarningMessage();
    }

    @NotNull
    public String h() {
        return f39817w0;
    }

    @NotNull
    public String i0() {
        return f39818x0;
    }

    public boolean m0() {
        return E0;
    }

    @NotNull
    public String r() {
        return (String) D0.getValue();
    }

    public boolean y() {
        return A0;
    }

    public boolean z() {
        return B0;
    }
}
