package com.pokerstars.mf;

import ag.g;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.gson.JsonElement;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.mpsrvConstants;
import com.urbanairship.util.Attributes;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import rj.j;
import se.r0;
import sk.m;
import we.l0;

public final class MfLobbyServiceExt {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final MfLobbyServiceExt f30774a = new MfLobbyServiceExt();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final m f30775b = o.a(a.f30791l);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final List<IntervalRefreshRule> f30776c = new ArrayList();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final LinkedHashSet<String> f30777d = new LinkedHashSet<>();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final t6 f30778e = new b();

    static final class a extends t implements Function0<MfLobbyService> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f30791l = new a();

        a() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final MfLobbyService invoke() {
            return MfLobbyService.n1();
        }
    }

    public static final class b extends t6 {
        b() {
        }

        public void H(@NotNull String str) {
            MfLobbyServiceExt.f30774a.a();
        }

        public void J() {
            MfLobbyServiceExt.f30774a.a();
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f30792l = new c();

        c() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "resetRefreshRules()";
        }
    }

    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f30793l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(0);
            this.f30793l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f30793l;
            return "Set " + str + " presented.";
        }
    }

    private MfLobbyServiceExt() {
    }

    @NotNull
    public static final Map<String, String> c() {
        String str;
        MfRAMService R1 = MfRAMService.R1();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("pathname", r0.t0());
        linkedHashMap.put("platform", "4");
        linkedHashMap.put("locale", f0.E0());
        linkedHashMap.put(CmcdHeadersFactory.STREAM_TYPE_LIVE, f0.E0());
        if (R1.a7()) {
            str = "de";
        } else {
            str = R1.M1().toLowerCase(Locale.ROOT);
        }
        linkedHashMap.put(Attributes.COUNTRY, str);
        linkedHashMap.put(CmcdHeadersFactory.STREAMING_FORMAT_HLS, String.valueOf(l0.a()));
        linkedHashMap.put("site", String.valueOf(Configuration.getSiteId().swigValue()));
        return linkedHashMap;
    }

    public static final long d() {
        return w1.w(b2.f31001a.b(), "ugc.withGameLoadedFallbackInterval", 480);
    }

    private final MfLobbyService e() {
        return (MfLobbyService) f30775b.getValue();
    }

    @NotNull
    public static final String f() {
        String z10 = w1.z(f30774a.e().t0(), "performance_consent.param");
        return z10 == null ? "ng_performance_consent" : z10;
    }

    @NotNull
    public static final String h() {
        String str;
        if (MfRAMService.R1().N3().booleanValue()) {
            str = "acms.acms-flutter.com";
        } else {
            str = "acms.dev.acms-flutter.com";
        }
        String str2 = "/ng-proxy/v1";
        JsonElement s10 = w1.s(f30774a.e().t0(), "withNGProxy");
        if (s10 != null) {
            String z10 = w1.z(s10, "host");
            if (z10 != null) {
                str = z10;
            }
            String z11 = w1.z(s10, mpsrvConstants.PYRInfoParamPath);
            if (z11 != null) {
                str2 = z11;
            }
        }
        return "https://" + str + str2 + "/clbservice/games/select/all";
    }

    public static final void j() {
        a3 a3Var = a3.f30956a;
        a3.v(a3Var, a3Var, f.CCMS, e.SUCCESS, (f[]) null, c.f30792l, 4, (Object) null);
        for (IntervalRefreshRule e10 : f30776c) {
            uj.b e11 = e10.e();
            if (e11 != null) {
                e11.dispose();
            }
        }
        f30776c.clear();
    }

    public final void a() {
        f30777d.clear();
    }

    public final void b() {
        boolean z10;
        JsonElement s10;
        boolean z11;
        int i10;
        if (!f30776c.isEmpty() || !MfRAMService.R1().O4() || !v1.b()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            for (JsonElement L : e().A0()) {
                Map.Entry entry = (Map.Entry) z.i0(w1.L(L).entrySet());
                if (entry != null) {
                    String str = (String) entry.getKey();
                    JsonElement jsonElement = (JsonElement) entry.getValue();
                    if (g.c(w1.s(jsonElement, "visibility"), false, 2, (Object) null) && (s10 = w1.s(jsonElement, "refresh")) != null) {
                        int r10 = w1.r(s10, "interval", -1) % 60;
                        if (r10 < 0 || r10 >= 60) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (z11) {
                            int i11 = (r10 / 5) * 5;
                            if (i11 > 20) {
                                i10 = 30;
                            } else {
                                i10 = i11;
                            }
                            f30776c.add(new IntervalRefreshRule(str, i10, (uj.b) null, 4, (DefaultConstructorMarker) null));
                        }
                    }
                }
            }
        }
    }

    @NotNull
    public final List<IntervalRefreshRule> g() {
        return f30776c;
    }

    public final boolean i(@NotNull String str) {
        return f30777d.contains(str);
    }

    public final void k(@NotNull String str) {
        a3.v(a3.f30956a, this, f.LOBBIES, e.SUCCESS, (f[]) null, new d(str), 4, (Object) null);
        f30777d.add(str);
    }

    public final long l() {
        return w1.w(e().t0(), "withWinningsNotification.balanceTarget", 500000);
    }

    public final long m() {
        return w1.w(e().t0(), "withWinningsNotification.throttleMillis", -1);
    }

    public static final class IntervalRefreshRule {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f30779a;

        /* renamed from: b  reason: collision with root package name */
        private final int f30780b;

        /* renamed from: c  reason: collision with root package name */
        private uj.b f30781c;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ IntervalRefreshRule f30782l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ long f30783m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ int f30784n;

            /* renamed from: o  reason: collision with root package name */
            final /* synthetic */ int f30785o;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(IntervalRefreshRule intervalRefreshRule, long j10, int i10, int i11) {
                super(0);
                this.f30782l = intervalRefreshRule;
                this.f30783m = j10;
                this.f30784n = i10;
                this.f30785o = i11;
            }

            @NotNull
            public final String invoke() {
                String d10 = this.f30782l.d();
                long j10 = this.f30783m;
                int i10 = this.f30785o;
                return "Set timer for " + d10 + " with interval of " + j10 + "min. First tick after: " + (this.f30784n / 60) + "min and " + i10 + "sec addon";
            }
        }

        static final class b extends t implements Function1<Long, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ IntervalRefreshRule f30786l;

            static final class a extends t implements Function0<String> {

                /* renamed from: l  reason: collision with root package name */
                final /* synthetic */ IntervalRefreshRule f30787l;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                a(IntervalRefreshRule intervalRefreshRule) {
                    super(0);
                    this.f30787l = intervalRefreshRule;
                }

                @NotNull
                public final String invoke() {
                    String d10 = this.f30787l.d();
                    return "Request update of " + d10;
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(IntervalRefreshRule intervalRefreshRule) {
                super(1);
                this.f30786l = intervalRefreshRule;
            }

            public final void a(Long l10) {
                a3 a3Var = a3.f30956a;
                a3.v(a3Var, a3Var, f.CCMS, e.SUCCESS, (f[]) null, new a(this.f30786l), 4, (Object) null);
                t1.f31678a.k(q.e(this.f30786l.d()), true);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Long) obj);
                return Unit.f39065a;
            }
        }

        static final class c extends t implements Function1<Throwable, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ IntervalRefreshRule f30788l;

            static final class a extends t implements Function0<String> {

                /* renamed from: l  reason: collision with root package name */
                final /* synthetic */ IntervalRefreshRule f30789l;

                /* renamed from: m  reason: collision with root package name */
                final /* synthetic */ Throwable f30790m;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                a(IntervalRefreshRule intervalRefreshRule, Throwable th2) {
                    super(0);
                    this.f30789l = intervalRefreshRule;
                    this.f30790m = th2;
                }

                @NotNull
                public final String invoke() {
                    String d10 = this.f30789l.d();
                    String message = this.f30790m.getMessage();
                    return "Error in timer for category: " + d10 + ": " + message;
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(IntervalRefreshRule intervalRefreshRule) {
                super(1);
                this.f30788l = intervalRefreshRule;
            }

            public final void b(Throwable th2) {
                a3 a3Var = a3.f30956a;
                a3.k(a3Var, a3Var, f.CCMS, e.ERROR, (f[]) null, new a(this.f30788l, th2), 4, (Object) null);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b((Throwable) obj);
                return Unit.f39065a;
            }
        }

        public IntervalRefreshRule(@NotNull String str, int i10, uj.b bVar) {
            int i11 = i10;
            this.f30779a = str;
            this.f30780b = i11;
            this.f30781c = bVar;
            int i12 = Calendar.getInstance().get(13) < 5 ? 5 : 0;
            int c10 = c(i11);
            long j10 = (long) i11;
            long j11 = j10 == 0 ? 60 : j10;
            a3 a3Var = a3.f30956a;
            a3.v(a3Var, a3Var, f.CCMS, e.SUCCESS, (f[]) null, new a(this, j11, c10, i12), 4, (Object) null);
            TimeUnit timeUnit = TimeUnit.MINUTES;
            this.f30781c = j.l(((long) c10) + timeUnit.toSeconds((long) i12), timeUnit.toSeconds(j11), TimeUnit.SECONDS).u(new x2(new b(this)), new y2(new c(this)));
        }

        /* access modifiers changed from: private */
        public static final void _init_$lambda$0(Function1 function1, Object obj) {
            function1.invoke(obj);
        }

        /* access modifiers changed from: private */
        public static final void _init_$lambda$1(Function1 function1, Object obj) {
            function1.invoke(obj);
        }

        private final int c(int i10) {
            int i11;
            int i12 = Calendar.getInstance().get(12);
            if (i10 == 0) {
                i11 = 60 - i12;
            } else {
                i11 = i10 - (i12 % i10);
            }
            return i11 * 60;
        }

        @NotNull
        public final String d() {
            return this.f30779a;
        }

        public final uj.b e() {
            return this.f30781c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IntervalRefreshRule)) {
                return false;
            }
            IntervalRefreshRule intervalRefreshRule = (IntervalRefreshRule) obj;
            return Intrinsics.a(this.f30779a, intervalRefreshRule.f30779a) && this.f30780b == intervalRefreshRule.f30780b && Intrinsics.a(this.f30781c, intervalRefreshRule.f30781c);
        }

        public int hashCode() {
            int hashCode = ((this.f30779a.hashCode() * 31) + this.f30780b) * 31;
            uj.b bVar = this.f30781c;
            return hashCode + (bVar == null ? 0 : bVar.hashCode());
        }

        @NotNull
        public String toString() {
            String str = this.f30779a;
            int i10 = this.f30780b;
            uj.b bVar = this.f30781c;
            return "IntervalRefreshRule(categoryName=" + str + ", refreshInterval=" + i10 + ", timerDisposable=" + bVar + ")";
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ IntervalRefreshRule(String str, int i10, uj.b bVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, (i11 & 4) != 0 ? null : bVar);
        }
    }
}
