package sd;

import com.google.gson.JsonObject;
import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.f;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.w;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.PYRWebTokenType;
import gf.m;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.p1;
import we.r1;
import we.x0;

public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f28144a = new a();

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f28145b = f0.A0().P1();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static String f28146c = "";

    /* renamed from: sd.a$a  reason: collision with other inner class name */
    static final class C0427a extends t implements Function1<MfAppHealthClient, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f28147l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ long f28148m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0427a(String str, long j10) {
            super(1);
            this.f28147l = str;
            this.f28148m = j10;
        }

        public final void a(@NotNull MfAppHealthClient mfAppHealthClient) {
            if (p1.u(this.f28147l)) {
                mfAppHealthClient.w(com.pokerstars.casinog.analytics.reporting.b.Show, this.f28148m, (Map<String, ? extends Object>) null, (td.d) null);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((MfAppHealthClient) obj);
            return Unit.f39065a;
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ long f28149l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f28150m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ String f28151n;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(long j10, String str, String str2) {
            super(0);
            this.f28149l = j10;
            this.f28150m = str;
            this.f28151n = str2;
        }

        @NotNull
        public final String invoke() {
            String str = this.f28150m;
            String str2 = this.f28151n;
            return "Mf - GAI publishLoadTime.duration = " + (((float) this.f28149l) / 1000.0f) + ", '" + str + "', label: '" + str2 + "'";
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f28152l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f28153m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ String f28154n;

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ long f28155o;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(String str, String str2, String str3, long j10) {
            super(0);
            this.f28152l = str;
            this.f28153m = str2;
            this.f28154n = str3;
            this.f28155o = j10;
        }

        @NotNull
        public final String invoke() {
            String str = this.f28152l;
            String C = p1.C(this.f28153m);
            String C2 = p1.C(this.f28154n);
            long j10 = this.f28155o;
            return "Mf - GAI report event '" + str + "', action: '" + C + "', label: '" + C2 + "', value: " + j10;
        }
    }

    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f28156l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(0);
            this.f28156l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f28156l;
            return "GAI  " + str + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
        }
    }

    static final class e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f28157l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(String str) {
            super(0);
            this.f28157l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f28157l;
            return "GAI  " + str + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
        }
    }

    private a() {
    }

    private final void a(m mVar, gf.a aVar) {
        String str;
        boolean z10;
        b("UK", 3, mVar);
        b(f0.A0().J0().toString(), 55, mVar);
        gf.a z02 = f0.A0().z0();
        if (z02 != null) {
            b(z02.get("&cid"), 13, mVar);
        }
        boolean z11 = false;
        if (MfRAMService.R1().B3()) {
            JsonObject w12 = MfRAMService.R1().w1(PYRWebTokenType.PYRT_RationalWebServices);
            if (w1.D(w12)) {
                String z12 = w1.z(w12, "u");
                if (z12 == null || r.E(z12)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    b(z12, 14, mVar);
                    b(z12, 20, mVar);
                }
            }
        }
        gf.b a10 = ff.a.f38392a.a().a();
        if (a10 != null) {
            str = a10.a();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            z11 = true;
        }
        if (!z11) {
            b(str, 24, mVar);
        }
        b(l1.a(), 30, mVar);
        b("NMA3", 32, mVar);
        b(com.sumsub.sentry.a.f32726h, 33, mVar);
        w.a aVar2 = w.f31748c;
        b(aVar2.j(), 36, mVar);
        b(r1.a(), 62, mVar);
        b("playStore", 63, mVar);
        b(l1.f(), 64, mVar);
        b("UK", 65, mVar);
        b("NMA3", 66, mVar);
        b(aVar2.j(), 67, mVar);
        b(String.valueOf(x0.a()), 87, mVar);
    }

    private final void b(String str, int i10, m mVar) {
        boolean z10;
        if (str == null || r.E(str)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            mVar.a(i10, str);
        }
    }

    public static final void d(long j10, @NotNull String str, @NotNull String str2) {
        gf.a z02;
        if (f28145b) {
            if (!r.E(str) && !r.E(str2) && (z02 = f0.A0().z0()) != null) {
                z02.g(z02.b().a(str).b(str2).build());
            }
            MfAppHealthClient.f23736g.g(new C0427a(str2, j10));
            a3.v(a3.f30956a, f28144a, f.ANALYTICS, (com.pokerstars.mf.e) null, (f[]) null, new b(j10, str, str2), 6, (Object) null);
        }
    }

    public static final void e(@NotNull String str, @NotNull String str2, String str3) {
        g(str, str2, str3, 0, 8, (Object) null);
    }

    public static final void f(@NotNull String str, @NotNull String str2, String str3, long j10) {
        gf.a z02;
        if (f28145b) {
            a3.v(a3.f30956a, f28144a, f.ANALYTICS, (com.pokerstars.mf.e) null, (f[]) null, new c(str, str2, str3, j10), 6, (Object) null);
            if (!r.E(str) && !r.E(str2) && (z02 = f0.A0().z0()) != null) {
                String str4 = str;
                String str5 = str2;
                z02.g(z02.c().a(str).c(str2).b(p1.C(str3)).d(j10).build());
            }
        }
    }

    public static /* synthetic */ void g(String str, String str2, String str3, long j10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            j10 = 0;
        }
        f(str, str2, str3, j10);
    }

    public static final void h(@NotNull String str) {
        gf.a aVar;
        if (!r.E(str) && !Intrinsics.a(f28146c, str) && !Intrinsics.a("sn.gai.dontsend", str)) {
            boolean z10 = f28145b;
            if (z10) {
                aVar = f0.A0().z0();
            } else {
                aVar = null;
            }
            if (aVar != null) {
                f28146c = str;
                aVar.a(str);
                m d10 = aVar.d();
                f28144a.a(d10, aVar);
                aVar.g(d10.build());
            }
            if (z10) {
                d1.d(str);
                a3 a3Var = a3.f30956a;
                a aVar2 = f28144a;
                a3 a3Var2 = a3Var;
                a aVar3 = aVar2;
                f fVar = f.ANALYTICS;
                a3.J(a3Var2, aVar3, fVar, (com.pokerstars.mf.e) null, (f[]) null, new d(str), 6, (Object) null);
                a3.v(a3Var2, aVar3, fVar, (com.pokerstars.mf.e) null, (f[]) null, new e(str), 6, (Object) null);
            }
        }
    }

    @NotNull
    public final String c(int i10) {
        return i10 <= 10 ? "0_to_10_seconds" : i10 <= 20 ? "11_to_20_seconds" : i10 <= 30 ? "21_to_30_seconds" : i10 <= 60 ? "31_to_60_seconds" : i10 <= 90 ? "61_to_90_seconds" : i10 <= 120 ? "91_to_120_seconds" : i10 <= 180 ? "121_to_180_seconds" : i10 <= 300 ? "181_to_300_seconds" : "301_or_more_seconds";
    }
}
