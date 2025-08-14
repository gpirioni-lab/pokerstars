package tf;

import com.pokerstars.mf.l1;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRTimeZone;
import java.text.SimpleDateFormat;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class a0 extends z {
    @NotNull
    public static final a0 F0 = new a0();
    @NotNull
    private static final String G0 = "starsaccountmi.com";
    @NotNull
    private static final String H0 = "pokerstarscasinomi.com";
    @NotNull
    private static final m I0 = o.a(a.f39806l);
    @NotNull
    private static final m J0 = o.a(b.f39807l);
    @NotNull
    private static final String K0 = "{i18n.TXTCLI_Session_Reminder}";
    private static final boolean L0 = true;
    private static final boolean M0 = true;
    private static final boolean N0 = false;
    private static final boolean O0 = true;
    private static final boolean P0 = false;
    @NotNull
    private static final String Q0 = "Michigan";
    private static final boolean R0 = (!l1.g("casino"));
    private static final boolean S0 = true;
    @NotNull
    private static final String T0 = "TXTCLI_If_you_or_someone_you_know_has_ELL_2";
    @NotNull
    private static final String U0 = "1-800-GAMBLER";
    @NotNull
    private static final String V0 = "res.mi.ps.im";

    static final class a extends t implements Function0<SimpleDateFormat> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f39806l = new a();

        a() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final SimpleDateFormat invoke() {
            return a0.F0.L0("MM/dd/yyyy-hh:mm a 'ET'");
        }
    }

    static final class b extends t implements Function0<SimpleDateFormat> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f39807l = new b();

        b() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final SimpleDateFormat invoke() {
            return a0.F0.L0("hh:mm a 'ET'");
        }
    }

    private a0() {
        super("usmi", PYRLicense.PYRL_USMI, PYRTimeZone.PYRTZ_ET, 25);
    }

    @NotNull
    public SimpleDateFormat B() {
        return (SimpleDateFormat) I0.getValue();
    }

    public boolean B0() {
        return R0;
    }

    public boolean D0() {
        return S0;
    }

    @NotNull
    public String F() {
        return U0;
    }

    public boolean G0() {
        return false;
    }

    public boolean S() {
        return M0;
    }

    @NotNull
    public String V() {
        return T0;
    }

    @NotNull
    public SimpleDateFormat Z() {
        return (SimpleDateFormat) J0.getValue();
    }

    @NotNull
    public String h() {
        return H0;
    }

    @NotNull
    public String i() {
        return V0;
    }

    @NotNull
    public String i0() {
        return G0;
    }

    @NotNull
    public String k0() {
        return Q0;
    }

    @NotNull
    public String m() {
        return K0;
    }

    public boolean t() {
        return O0;
    }

    public boolean w() {
        return P0;
    }

    public boolean y0() {
        return N0;
    }
}
