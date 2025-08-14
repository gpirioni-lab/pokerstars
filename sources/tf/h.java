package tf;

import com.pokerstars.mf.e1;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRTimeZone;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class h extends q {
    @NotNull

    /* renamed from: v0  reason: collision with root package name */
    public static final h f39837v0 = new h();

    /* renamed from: w0  reason: collision with root package name */
    private static final boolean f39838w0 = true;

    /* renamed from: x0  reason: collision with root package name */
    private static final boolean f39839x0 = true;
    @NotNull

    /* renamed from: y0  reason: collision with root package name */
    private static final m f39840y0 = o.a(a.f39841l);

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f39841l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            String r10 = z2.r("TXTCLI_Due_to_local_regulationsX_any__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            String r11 = z2.r("TXTCLI_More_info_is_available_within__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            return r10 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + r11;
        }
    }

    private h() {
        super("de", PYRLicense.PYRL_DE, e1.USD, PYRTimeZone.PYRTZ_CET, 28);
    }

    public boolean B0() {
        return f39839x0;
    }

    public boolean E0() {
        return f39838w0;
    }

    @NotNull
    public String k() {
        return (String) f39840y0.getValue();
    }
}
