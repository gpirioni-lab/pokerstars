package tf;

import com.pokerstars.mf.l1;
import com.pokerstars.mf.w;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRTimeZone;
import java.text.SimpleDateFormat;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class b0 extends z {
    @NotNull
    public static final b0 F0;
    @NotNull
    private static final String G0 = "starsaccountnj.com";
    @NotNull
    private static final String H0 = "pokerstarscasinonj.com";
    @NotNull
    private static final m I0 = o.a(a.f39810l);
    @NotNull
    private static final m J0 = o.a(b.f39811l);
    private static final boolean K0 = true;
    @NotNull
    private static final String L0 = "New Jersey";
    private static final boolean M0 = true;
    private static final boolean N0 = (true ^ l1.g("casino"));
    @NotNull
    private static final Set<String> O0;
    @NotNull
    private static final String P0 = "res.nj.ps.im";

    static final class a extends t implements Function0<SimpleDateFormat> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f39810l = new a();

        a() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final SimpleDateFormat invoke() {
            return b0.F0.L0("MM/dd/yyyy-hh:mm a 'ET'");
        }
    }

    static final class b extends t implements Function0<SimpleDateFormat> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f39811l = new b();

        b() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final SimpleDateFormat invoke() {
            return b0.F0.L0("hh:mm a 'ET'");
        }
    }

    static {
        Set<String> set;
        b0 b0Var = new b0();
        F0 = b0Var;
        if (Intrinsics.a(w.f31752g, b0Var.o())) {
            set = q.f39874p0.h();
        } else {
            set = q.f39874p0.g();
        }
        O0 = set;
    }

    private b0() {
        super("usnj", PYRLicense.PYRL_USNJ, PYRTimeZone.PYRTZ_ET, 1);
    }

    @NotNull
    public SimpleDateFormat B() {
        return (SimpleDateFormat) I0.getValue();
    }

    public boolean B0() {
        return N0;
    }

    public boolean D0() {
        return M0;
    }

    public boolean O() {
        return K0;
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
        return P0;
    }

    @NotNull
    public String i0() {
        return G0;
    }

    @NotNull
    public String k0() {
        return L0;
    }

    @NotNull
    public Set<String> n() {
        return O0;
    }
}
