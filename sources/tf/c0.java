package tf;

import com.pokerstars.mf.l1;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRTimeZone;
import java.text.SimpleDateFormat;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class c0 extends z {
    @NotNull
    public static final c0 F0 = new c0();
    @NotNull
    private static final String G0 = "starsaccountpa.com";
    @NotNull
    private static final String H0 = "pokerstarscasinopa.com";
    @NotNull
    private static final m I0 = o.a(a.f39814l);
    @NotNull
    private static final m J0 = o.a(b.f39815l);
    @NotNull
    private static final String K0 = "{i18n.TXTCLI_Session_Reminder}";
    private static final boolean L0 = true;
    private static final boolean M0 = true;
    private static final boolean N0 = false;
    private static final boolean O0 = (!l1.g("casino"));
    private static final boolean P0 = true;
    @NotNull
    private static final String Q0 = "Pennsylvania";
    @NotNull
    private static final String R0 = "res.pa.ps.im";

    static final class a extends t implements Function0<SimpleDateFormat> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f39814l = new a();

        a() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final SimpleDateFormat invoke() {
            return c0.F0.L0("MM/dd/yyyy-hh:mm a 'ET'");
        }
    }

    static final class b extends t implements Function0<SimpleDateFormat> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f39815l = new b();

        b() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final SimpleDateFormat invoke() {
            return c0.F0.L0("hh:mm a 'ET'");
        }
    }

    private c0() {
        super("uspa", PYRLicense.PYRL_USPA, PYRTimeZone.PYRTZ_ET, 19);
    }

    @NotNull
    public SimpleDateFormat B() {
        return (SimpleDateFormat) I0.getValue();
    }

    public boolean B0() {
        return O0;
    }

    public boolean D0() {
        return P0;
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
        return R0;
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
        return M0;
    }

    public boolean w() {
        return N0;
    }
}
