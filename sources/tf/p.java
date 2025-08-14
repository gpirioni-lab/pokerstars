package tf;

import com.pokerstars.mf.e1;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRTimeZone;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class p extends q {
    private static final boolean A0 = true;
    @NotNull
    private static final m B0 = o.a(a.f39873l);
    @NotNull

    /* renamed from: v0  reason: collision with root package name */
    public static final p f39868v0 = new p();

    /* renamed from: w0  reason: collision with root package name */
    private static final boolean f39869w0 = true;

    /* renamed from: x0  reason: collision with root package name */
    private static final boolean f39870x0 = true;

    /* renamed from: y0  reason: collision with root package name */
    private static final boolean f39871y0 = true;

    /* renamed from: z0  reason: collision with root package name */
    private static final boolean f39872z0 = true;

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f39873l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "CUSTOM:" + (z2.r("TXTCLI_Gambling_can_cause_addictionX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + "  " + z2.r("TXTCLI_Please_play_responsiblyX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
    }

    private p() {
        super("it", PYRLicense.PYRL_IT, e1.EUR, PYRTimeZone.PYRTZ_CET, 9);
    }

    public boolean I() {
        return f39869w0;
    }

    public boolean L() {
        return f39870x0;
    }

    public boolean M() {
        return f39871y0;
    }

    public boolean T() {
        return A0;
    }

    @NotNull
    public String V() {
        return (String) B0.getValue();
    }

    public boolean u0() {
        return f39872z0;
    }
}
