package tf;

import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import com.pokerstars.mf.e1;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRTimeZone;
import com.urbanairship.AirshipConfigOptions;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;
import we.w1;

public abstract class z extends q {
    @NotNull
    private final String A0 = "1-800-Gambler";
    @NotNull
    private final Set<String> B0 = q.f39874p0.g();
    @NotNull
    private final String C0 = "TXTMOB_Session_Transfer_Request";
    @NotNull
    private final String D0 = "TXTMOB_You_have_requested_to_login_to_ELL";
    @NotNull
    private final m E0 = o.a(new a(this));
    @NotNull

    /* renamed from: v0  reason: collision with root package name */
    private final String f39961v0 = "TXTMOB_If_you_or_someone_you_know_has_ELL";
    @NotNull

    /* renamed from: w0  reason: collision with root package name */
    private final String f39962w0 = AirshipConfigOptions.SITE_US;

    /* renamed from: x0  reason: collision with root package name */
    private final boolean f39963x0;

    /* renamed from: y0  reason: collision with root package name */
    private final boolean f39964y0 = true;
    @NotNull

    /* renamed from: z0  reason: collision with root package name */
    private final String f39965z0 = OTCCPAGeolocationConstants.US;

    static final class a extends t implements Function0<SimpleDateFormat> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ z f39966l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(z zVar) {
            super(0);
            this.f39966l = zVar;
        }

        @NotNull
        /* renamed from: b */
        public final SimpleDateFormat invoke() {
            return this.f39966l.L0("MM/dd/yyyy hh:mm a 'ET'");
        }
    }

    public z(@NotNull String str, @NotNull PYRLicense pYRLicense, @NotNull PYRTimeZone pYRTimeZone, int i10) {
        super(str, pYRLicense, e1.USD, pYRTimeZone, i10);
    }

    @NotNull
    public SimpleDateFormat C() {
        return (SimpleDateFormat) this.E0.getValue();
    }

    @NotNull
    public String F() {
        return this.A0;
    }

    @NotNull
    public String G() {
        return this.f39962w0;
    }

    public boolean G0() {
        return true;
    }

    public boolean H() {
        return this.f39963x0;
    }

    @NotNull
    public final SimpleDateFormat L0(@NotNull String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("US/Eastern"));
        return simpleDateFormat;
    }

    @NotNull
    public String V() {
        return this.f39961v0;
    }

    @NotNull
    public String a0() {
        String H = w1.f28803a.H(Authentication.getSessionStartTime(), Configuration.getServerTime(), true);
        return H + " ⏱️";
    }

    @NotNull
    public String b0() {
        return this.D0;
    }

    @NotNull
    public String c0() {
        return this.C0;
    }

    @NotNull
    public String j0() {
        return this.f39965z0;
    }

    @NotNull
    public Set<String> n() {
        return this.B0;
    }

    public boolean z0() {
        return this.f39964y0;
    }
}
