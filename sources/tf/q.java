package tf;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.w;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYREnvironment;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRStarsRewardStatus;
import com.pokerstars.mpsrv.PYRTimeZone;
import com.pokerstars.mpsrv.Regulator;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;
import we.j;
import we.p1;
import we.q0;
import we.w1;

public abstract class q {
    @NotNull

    /* renamed from: p0  reason: collision with root package name */
    public static final a f39874p0;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: q0  reason: collision with root package name */
    public static final q[] f39875q0;

    /* renamed from: r0  reason: collision with root package name */
    public static final boolean f39876r0;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: s0  reason: collision with root package name */
    public static final Set<Set<String>> f39877s0;
    @NotNull

    /* renamed from: t0  reason: collision with root package name */
    public static final q f39878t0;
    @NotNull

    /* renamed from: u0  reason: collision with root package name */
    public static final q f39879u0;
    @NotNull
    private final m A;
    @NotNull
    private final m B;
    private final boolean C;
    private final boolean D;
    private final boolean E;
    private final boolean F;
    private final boolean G;
    private final boolean H;
    private final boolean I;
    private final boolean J;
    private final boolean K;
    private final boolean L;
    @NotNull
    private final String M;
    @NotNull
    private final String N;
    private final boolean O;
    private final boolean P;
    private final boolean Q;
    private final boolean R;
    private final boolean S;
    private final boolean T;
    private final boolean U;
    private final boolean V;
    private final boolean W;
    private final String X;
    private final boolean Y;
    private final boolean Z;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f39880a;

    /* renamed from: a0  reason: collision with root package name */
    private final boolean f39881a0;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final PYRLicense f39882b;
    @NotNull

    /* renamed from: b0  reason: collision with root package name */
    private final Set<String> f39883b0;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final e1 f39884c;

    /* renamed from: c0  reason: collision with root package name */
    private final boolean f39885c0;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final PYRTimeZone f39886d;
    @NotNull

    /* renamed from: d0  reason: collision with root package name */
    private final m f39887d0;

    /* renamed from: e  reason: collision with root package name */
    private final int f39888e;

    /* renamed from: e0  reason: collision with root package name */
    private final String f39889e0;

    /* renamed from: f  reason: collision with root package name */
    private final int f39890f = 1;

    /* renamed from: f0  reason: collision with root package name */
    private final boolean f39891f0;

    /* renamed from: g  reason: collision with root package name */
    private final String f39892g;

    /* renamed from: g0  reason: collision with root package name */
    private final boolean f39893g0;

    /* renamed from: h  reason: collision with root package name */
    private final String f39894h;
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    private final String f39895h0;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f39896i;
    @NotNull

    /* renamed from: i0  reason: collision with root package name */
    private final String f39897i0;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final String f39898j;
    @NotNull

    /* renamed from: j0  reason: collision with root package name */
    private final String f39899j0;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final String f39900k;
    @NotNull

    /* renamed from: k0  reason: collision with root package name */
    private final String f39901k0;

    /* renamed from: l  reason: collision with root package name */
    private final boolean f39902l;
    @NotNull

    /* renamed from: l0  reason: collision with root package name */
    private final String f39903l0;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final String f39904m;

    /* renamed from: m0  reason: collision with root package name */
    private final boolean f39905m0;

    /* renamed from: n  reason: collision with root package name */
    private final boolean f39906n;

    /* renamed from: n0  reason: collision with root package name */
    private final boolean f39907n0;

    /* renamed from: o  reason: collision with root package name */
    private final boolean f39908o;

    /* renamed from: o0  reason: collision with root package name */
    private final boolean f39909o0;

    /* renamed from: p  reason: collision with root package name */
    private final boolean f39910p;

    /* renamed from: q  reason: collision with root package name */
    private final boolean f39911q;

    /* renamed from: r  reason: collision with root package name */
    private final boolean f39912r;

    /* renamed from: s  reason: collision with root package name */
    private final boolean f39913s;

    /* renamed from: t  reason: collision with root package name */
    private final boolean f39914t;

    /* renamed from: u  reason: collision with root package name */
    private final boolean f39915u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final String f39916v;

    /* renamed from: w  reason: collision with root package name */
    private final boolean f39917w;

    /* renamed from: x  reason: collision with root package name */
    private final boolean f39918x;

    /* renamed from: y  reason: collision with root package name */
    private final boolean f39919y;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private final m f39920z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final q a(PYRLicense pYRLicense) {
            for (q qVar : q.f39875q0) {
                if (qVar.J() == pYRLicense) {
                    return qVar;
                }
            }
            return null;
        }

        public final q b(@NotNull String str) {
            for (q qVar : q.f39875q0) {
                if (Intrinsics.a(qVar.o(), str)) {
                    return qVar;
                }
            }
            return null;
        }

        @NotNull
        public final q c() {
            return f4.f31157e.a().h();
        }

        @NotNull
        public final Set<Set<String>> d() {
            return q.f39877s0;
        }

        @NotNull
        public final q e() {
            return q.f39879u0;
        }

        @NotNull
        public final Set<String> f() {
            return Intrinsics.a("uk".toLowerCase(Locale.ROOT), "caon") ? t0.i("caon", "com", "eu") : t0.e();
        }

        @NotNull
        public final Set<String> g() {
            return t0.i("uspa", "usmi", "usnj");
        }

        @NotNull
        public final Set<String> h() {
            return q0.d() ? t0.e() : s0.d("usnj");
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f39921a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.pokerstars.mpsrv.PYRLicense[] r0 = com.pokerstars.mpsrv.PYRLicense.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mpsrv.PYRLicense r1 = com.pokerstars.mpsrv.PYRLicense.PYRL_COM     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.pokerstars.mpsrv.PYRLicense r1 = com.pokerstars.mpsrv.PYRLicense.PYRL_EU     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f39921a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tf.q.b.<clinit>():void");
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f39922l = new c();

        c() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return z2.r("TXTCLI_XXPokerBrandXX_is_an_N0X_site", "18", (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
        }
    }

    static final class d extends t implements Function0<SimpleDateFormat> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f39923l = new d();

        d() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final SimpleDateFormat invoke() {
            String pattern = ((SimpleDateFormat) DateFormat.getTimeInstance(3)).toPattern();
            return new SimpleDateFormat(pattern + " z", Locale.ROOT);
        }
    }

    static final class e extends t implements Function0<SimpleDateFormat> {

        /* renamed from: l  reason: collision with root package name */
        public static final e f39924l = new e();

        e() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final SimpleDateFormat invoke() {
            DateFormat dateTimeInstance = DateFormat.getDateTimeInstance(3, 2);
            if (k1.LEGAL_FOOTER_WITH_SERVER_TIME.on()) {
                dateTimeInstance.setTimeZone(TimeZone.getTimeZone("US/Eastern"));
            }
            return (SimpleDateFormat) dateTimeInstance;
        }
    }

    static final class f extends t implements Function0<SimpleDateFormat> {

        /* renamed from: l  reason: collision with root package name */
        public static final f f39925l = new f();

        f() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final SimpleDateFormat invoke() {
            return (SimpleDateFormat) DateFormat.getTimeInstance(3);
        }
    }

    static {
        boolean z10;
        a aVar = new a((DefaultConstructorMarker) null);
        f39874p0 = aVar;
        q qVar = f.f39827v0;
        o oVar = o.f39865v0;
        f39875q0 = new q[]{a.f39803v0, b.f39808v0, c.f39812v0, d.f39816v0, qVar, e.f39822v0, g.f39832v0, h.f39837v0, i.f39842v0, j.f39847v0, k.f39850v0, l.f39855v0, m.f39858v0, n.f39863v0, p.f39868v0, oVar, r.f39926v0, t.f39936v0, u.f39939v0, v.f39944v0, oVar, w.f39949v0, y.f39956v0, s.f39931v0, a0.F0, b0.F0, c0.F0, x.f39954v0};
        String str = w.f31752g;
        if (!Intrinsics.a(str, "com") || !Intrinsics.a("uk".toLowerCase(Locale.ROOT), "eu")) {
            z10 = false;
        } else {
            z10 = true;
        }
        f39876r0 = z10;
        f39877s0 = t0.i(aVar.f(), aVar.g(), aVar.h());
        f39878t0 = qVar;
        q b10 = aVar.b(str);
        if (b10 == null) {
            j.g(false, "License not supported yet: " + str);
        } else {
            qVar = b10;
        }
        f39879u0 = qVar;
    }

    public q(@NotNull String str, @NotNull PYRLicense pYRLicense, @NotNull e1 e1Var, @NotNull PYRTimeZone pYRTimeZone, int i10) {
        String str2;
        boolean z10;
        this.f39880a = str;
        this.f39882b = pYRLicense;
        this.f39884c = e1Var;
        this.f39886d = pYRTimeZone;
        this.f39888e = i10;
        String str3 = w.f31753h;
        this.f39898j = "starsaccount." + str3;
        boolean z11 = false;
        if (!f4.k(f4.f31157e.a(), "mfprefs_is_german_player", false, 2, (Object) null) || Intrinsics.a(w.f31752g, "de")) {
            str2 = "pokerstarscasino";
        } else {
            str2 = "pokerstarsvegas.de";
        }
        this.f39900k = str2 + "." + str3;
        this.f39904m = "{i18n.TXTCLI_Casino_Session_Reminder}";
        this.f39916v = str.toUpperCase(Locale.ROOT);
        this.f39917w = true;
        this.f39920z = o.a(d.f39923l);
        this.A = o.a(f.f39925l);
        this.B = o.a(e.f39924l);
        this.G = true;
        this.J = l1.h();
        if (PYREnvironment.PYRE_GLI != g.x(w.f31748c.e())) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.L = z10;
        this.M = "TXTCLI_Transfer_Poker_Session";
        this.N = "TXTCLI_You_already_have_an_active_pok_ELL";
        this.P = true;
        this.Q = l1.i();
        this.R = true;
        this.U = (l1.j() || l1.i()) ? true : z11;
        this.f39881a0 = true;
        this.f39883b0 = f39874p0.f();
        this.f39885c0 = true;
        this.f39887d0 = o.a(c.f39922l);
        this.f39895h0 = "sn.responsiblegaming";
        this.f39897i0 = "sn.change.exclusion";
        this.f39899j0 = "";
        this.f39901k0 = "";
        this.f39903l0 = "res.ps.im";
    }

    public static final q f(PYRLicense pYRLicense) {
        return f39874p0.a(pYRLicense);
    }

    @NotNull
    public static final q l() {
        return f39874p0.c();
    }

    public int A() {
        return this.f39890f;
    }

    public boolean A0() {
        return this.R;
    }

    @NotNull
    public SimpleDateFormat B() {
        return (SimpleDateFormat) this.f39920z.getValue();
    }

    public boolean B0() {
        return this.Q;
    }

    @NotNull
    public SimpleDateFormat C() {
        return (SimpleDateFormat) this.B.getValue();
    }

    public boolean C0() {
        return this.S;
    }

    public long D() {
        return Regulator.getLoginLimitTime();
    }

    public boolean D0() {
        return this.U;
    }

    public boolean E() {
        return this.P;
    }

    public boolean E0() {
        return this.T;
    }

    public String F() {
        return this.f39894h;
    }

    public boolean F0() {
        return this.W;
    }

    @NotNull
    public String G() {
        return this.f39916v;
    }

    public boolean G0() {
        return false;
    }

    public boolean H() {
        return this.f39917w;
    }

    public final boolean H0() {
        return Regulator.isLoginLimitTimerVisible();
    }

    public boolean I() {
        return this.f39906n;
    }

    public final boolean I0() {
        return Regulator.isServerTimeVisible();
    }

    @NotNull
    public final PYRLicense J() {
        return this.f39882b;
    }

    public final boolean J0() {
        return Regulator.isSessionTimerVisible();
    }

    public boolean K() {
        return this.f39896i;
    }

    @NotNull
    public String K0(@NotNull String str) {
        return str;
    }

    public boolean L() {
        return this.f39908o;
    }

    public boolean M() {
        return this.f39910p;
    }

    public boolean N() {
        return this.f39912r;
    }

    public boolean O() {
        return this.f39915u;
    }

    public boolean P() {
        return this.f39911q;
    }

    public boolean Q() {
        return this.E;
    }

    public final boolean R() {
        return this.C;
    }

    public boolean S() {
        return this.D;
    }

    public boolean T() {
        return this.F;
    }

    @NotNull
    public String U() {
        return this.f39895h0;
    }

    public String V() {
        return this.f39892g;
    }

    public boolean W() {
        return this.f39919y;
    }

    public boolean X() {
        return this.f39913s;
    }

    @NotNull
    public String Y() {
        return this.f39897i0;
    }

    @NotNull
    public SimpleDateFormat Z() {
        return (SimpleDateFormat) this.A.getValue();
    }

    @NotNull
    public String a0() {
        return w1.I(w1.f28803a, Authentication.getSessionStartTime(), Configuration.getServerTime(), false, 4, (Object) null);
    }

    @NotNull
    public String b0() {
        return this.N;
    }

    public String c() {
        return null;
    }

    @NotNull
    public String c0() {
        return this.M;
    }

    public boolean d(@NotNull String str, String str2) {
        PYRLicense pYRLicense;
        boolean z10;
        if (!k1.COUNTRY_CODE_VALIDATION.on()) {
            return true;
        }
        PYRLicense pYRLicense2 = this.f39882b;
        if (k1.ALPEN.on()) {
            int i10 = b.f39921a[this.f39882b.ordinal()];
            if (i10 == 1) {
                pYRLicense2 = PYRLicense.PYRL_EU;
            } else if (i10 != 2) {
                pYRLicense2 = this.f39882b;
            } else {
                pYRLicense2 = PYRLicense.PYRL_COM;
            }
        }
        JsonObject u12 = MfLobbyService.n1().u1();
        Locale locale = Locale.ROOT;
        JsonElement s10 = com.pokerstars.mf.w1.s(u12, str.toUpperCase(locale));
        String A2 = com.pokerstars.mf.w1.A(s10, new String[0]);
        PYRLicense pYRLicense3 = null;
        if (p1.u(A2)) {
            q b10 = f39874p0.b(p1.C(A2).toLowerCase(locale));
            if (b10 != null) {
                pYRLicense3 = b10.f39882b;
            }
            if (this.f39882b == pYRLicense3 || pYRLicense2 == pYRLicense3) {
                return true;
            }
            return false;
        }
        for (Map.Entry entry : com.pokerstars.mf.w1.x(s10).entrySet()) {
            String C2 = p1.C((String) entry.getKey());
            Locale locale2 = Locale.ROOT;
            String lowerCase = C2.toLowerCase(locale2);
            String lowerCase2 = p1.C((String) entry.getValue()).toLowerCase(locale2);
            if (p1.u(lowerCase2)) {
                q b11 = f39874p0.b(lowerCase2);
                if (b11 != null) {
                    pYRLicense = b11.f39882b;
                } else {
                    pYRLicense = null;
                }
            } else {
                pYRLicense = PYRLicense.PYRL_NONE;
            }
            if (this.f39882b == pYRLicense || pYRLicense2 == pYRLicense) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && (!p1.u(str2) || r.B(lowerCase, str2, true) || r.B(lowerCase2, str2, true))) {
                return true;
            }
            if (z10 && Intrinsics.a(lowerCase, StyleConstants.SpecialSymbols.WILD_CARD)) {
                return true;
            }
        }
        return false;
    }

    public boolean d0() {
        return this.Z;
    }

    @NotNull
    public String e(@NotNull String str, @NotNull String str2) {
        return str + str2;
    }

    public boolean e0() {
        return this.f39905m0;
    }

    public boolean f0() {
        return this.f39891f0;
    }

    public final int g() {
        if (PlatformApplication.getInstance().isStarted()) {
            return Regulator.getLegalAge();
        }
        return 18;
    }

    public final int g0() {
        return this.f39888e;
    }

    @NotNull
    public String h() {
        return this.f39900k;
    }

    @NotNull
    public String h0() {
        return this.f39901k0;
    }

    @NotNull
    public String i() {
        return this.f39903l0;
    }

    @NotNull
    public String i0() {
        return this.f39898j;
    }

    public boolean j() {
        return this.O;
    }

    @NotNull
    public String j0() {
        return this.f39899j0;
    }

    public String k() {
        return this.f39889e0;
    }

    public String k0() {
        return this.X;
    }

    public boolean l0() {
        return this.f39909o0;
    }

    @NotNull
    public String m() {
        return this.f39904m;
    }

    public boolean m0() {
        return this.f39907n0;
    }

    @NotNull
    public Set<String> n() {
        return this.f39883b0;
    }

    public boolean n0() {
        return false;
    }

    @NotNull
    public final String o() {
        return this.f39880a;
    }

    public boolean o0() {
        return this.f39881a0;
    }

    @NotNull
    public final e1 p() {
        return this.f39884c;
    }

    public boolean p0(PYRStarsRewardStatus pYRStarsRewardStatus) {
        if (pYRStarsRewardStatus == PYRStarsRewardStatus.PYRRS_OptedIn || pYRStarsRewardStatus == PYRStarsRewardStatus.PYRRS_NotOptedIn) {
            return true;
        }
        return false;
    }

    @NotNull
    public final PYRTimeZone q() {
        return this.f39886d;
    }

    public boolean q0() {
        return this.f39914t;
    }

    @NotNull
    public String r() {
        return (String) this.f39887d0.getValue();
    }

    public final boolean r0() {
        return MfRAMService.l4();
    }

    public e1 s() {
        return null;
    }

    public final boolean s0() {
        return Regulator.isLimitedConnection();
    }

    public boolean t() {
        return this.H;
    }

    public final boolean t0() {
        return Regulator.isPeriodicSessionReminderVisible();
    }

    public boolean u() {
        return this.L;
    }

    public boolean u0() {
        return this.f39918x;
    }

    public boolean v() {
        return this.f39885c0;
    }

    public boolean v0() {
        return this.I;
    }

    public boolean w() {
        return this.J;
    }

    public boolean w0() {
        return this.Y;
    }

    public final boolean x() {
        return this.K;
    }

    public boolean x0(String str, boolean z10) {
        return false;
    }

    public boolean y() {
        return this.f39902l;
    }

    public boolean y0() {
        return this.G;
    }

    public boolean z() {
        return this.f39893g0;
    }

    public boolean z0() {
        return this.V;
    }
}
