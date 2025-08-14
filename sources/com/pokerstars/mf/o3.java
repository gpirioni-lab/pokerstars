package com.pokerstars.mf;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.o0;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.s0;
import ld.f0;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import se.r0;
import we.p1;

public final class o3 {
    @NotNull
    public static final a M = new a((DefaultConstructorMarker) null);
    @NotNull
    private final sk.m A = o.a(new d0(this));
    @NotNull
    private final sk.m B = o.a(new b(this));
    @NotNull
    private final sk.m C = o.a(new c(this));
    @NotNull
    private final sk.m D = o.a(new s(this));
    @NotNull
    private final sk.m E = o.a(new w(this));
    public boolean F;
    private e1 G;
    private long H;
    private long I;
    private int J;
    @NotNull
    private final sk.m K;
    @NotNull
    private final sk.m L;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private m3 f31438a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final JsonObject f31439b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final JsonObject f31440c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final sk.m f31441d = o.a(new a0(this));
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final sk.m f31442e = o.a(new y(this));
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final sk.m f31443f = o.a(new z(this));
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final sk.m f31444g = o.a(new b0(this));
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final sk.m f31445h = o.a(new c0(this));
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final sk.m f31446i = o.a(new f(this));
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final sk.m f31447j = o.a(new i(this));
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final sk.m f31448k = o.a(new g(this));
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final sk.m f31449l = o.a(new h(this));
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final sk.m f31450m = o.a(new e(this));
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final sk.m f31451n = o.a(new v(this));
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final sk.m f31452o = o.a(new t(this));
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final sk.m f31453p = o.a(new q(this));
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final sk.m f31454q = o.a(new e0(this));
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final sk.m f31455r = o.a(new u(this));
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final sk.m f31456s = o.a(new d(this));
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final sk.m f31457t = o.a(new x(this));
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final sk.m f31458u = o.a(new o(this));
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final sk.m f31459v = o.a(new j(this));
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final sk.m f31460w = o.a(new n(this));
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final sk.m f31461x = o.a(new r(this));
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private final sk.m f31462y = o.a(new p(this));
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private final sk.m f31463z = o.a(new m(this));

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final e1 d(String str) {
            e1.a aVar = e1.Companion;
            if (Intrinsics.a("XXX", str)) {
                str = f0.A0().I0().toUpperCase(Locale.ROOT);
            }
            return aVar.a(str);
        }

        /* access modifiers changed from: private */
        public final o0.a e(e1 e1Var, o0 o0Var) {
            for (o0.a next : o0Var.b()) {
                if (d(next.b()) == e1Var && 0 < next.a()) {
                    return next;
                }
            }
            return null;
        }

        @NotNull
        public final String c(@NotNull String str) {
            return r.K(str, ' ', '_', false, 4, (Object) null);
        }

        @NotNull
        public final String f(@NotNull String str) {
            return c(str.toLowerCase(Locale.ROOT));
        }
    }

    static final class a0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31464l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a0(o3 o3Var) {
            super(0);
            this.f31464l = o3Var;
        }

        public final String invoke() {
            return this.f31464l.F(false);
        }
    }

    static final class b extends kotlin.jvm.internal.t implements Function0<e1> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31465l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(o3 o3Var) {
            super(0);
            this.f31465l = o3Var;
        }

        /* renamed from: b */
        public final e1 invoke() {
            if (this.f31465l.A()) {
                return e1.PLAY;
            }
            String z10 = w1.z(this.f31465l.I(), "cur");
            if (z10 != null) {
                return o3.M.d(z10);
            }
            return null;
        }
    }

    static final class b0 extends kotlin.jvm.internal.t implements Function0<Long> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31466l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b0(o3 o3Var) {
            super(0);
            this.f31466l = o3Var;
        }

        @NotNull
        /* renamed from: b */
        public final Long invoke() {
            return Long.valueOf(w1.w(this.f31466l.I(), "vId", 0));
        }
    }

    static final class c extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31467l;

        static final class a extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f31468l = new a();

            a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "Mf - Unknown classification. Fix Your Code!";
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(o3 o3Var) {
            super(0);
            this.f31467l = o3Var;
        }

        @NotNull
        public final String invoke() {
            String z10 = w1.z(this.f31467l.B(), "desc");
            if (!p1.u(z10)) {
                int e10 = this.f31467l.e();
                if (e10 == 1) {
                    z10 = "TXTMOB_Be_a_superheroX_a_spy_or_a_sup_ELL";
                } else if (e10 == 2) {
                    z10 = "TXTMOB_You_can_win_big_on_the_worldXs_ELL";
                } else if (e10 == 3) {
                    z10 = "TXTMOB_You_can_win_big_on_the_worldXs_ELL_1";
                } else if (e10 == 4) {
                    z10 = "TXTMOB_This_is_where_the_live_action__ELL";
                } else if (e10 != 5) {
                    a3 a3Var = a3.f30956a;
                    a3.k(a3Var, a3Var, (f) null, (e) null, (f[]) null, a.f31468l, 7, (Object) null);
                } else {
                    z10 = "TXTMOB_The_real_beautiful_gameX_ItXs__ELL";
                }
                String str = z10;
                z10 = str != null ? z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) : "";
            }
            return p1.C(z10);
        }
    }

    static final class c0 extends kotlin.jvm.internal.t implements Function0<Long> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31469l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c0(o3 o3Var) {
            super(0);
            this.f31469l = o3Var;
        }

        @NotNull
        /* renamed from: b */
        public final Long invoke() {
            return Long.valueOf(w1.w(this.f31469l.I(), "vType", 0));
        }
    }

    static final class d extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31470l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(o3 o3Var) {
            super(0);
            this.f31470l = o3Var;
        }

        @NotNull
        public final String invoke() {
            return p1.E(w1.z(this.f31470l.I(), "developer"), "");
        }
    }

    static final class d0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31471l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d0(o3 o3Var) {
            super(0);
            this.f31471l = o3Var;
        }

        @NotNull
        public final String invoke() {
            return this.f31471l.K().isEmpty() ^ true ? this.f31471l.K().get(0) : "";
        }
    }

    static final class e extends kotlin.jvm.internal.t implements Function0<Long> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31472l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(o3 o3Var) {
            super(0);
            this.f31472l = o3Var;
        }

        @NotNull
        /* renamed from: b */
        public final Long invoke() {
            return Long.valueOf(w1.w(this.f31472l.I(), "ftrs", 0) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
        }
    }

    static final class e0 extends kotlin.jvm.internal.t implements Function0<List<? extends String>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31473l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e0(o3 o3Var) {
            super(0);
            this.f31473l = o3Var;
        }

        @NotNull
        public final List<String> invoke() {
            o3 o3Var = this.f31473l;
            return o3Var.T(o3Var.G());
        }
    }

    static final class f extends kotlin.jvm.internal.t implements Function0<Long> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31474l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(o3 o3Var) {
            super(0);
            this.f31474l = o3Var;
        }

        @NotNull
        /* renamed from: b */
        public final Long invoke() {
            return Long.valueOf(w1.w(this.f31474l.I(), "gType", 0));
        }
    }

    static final class g extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31475l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(o3 o3Var) {
            super(0);
            this.f31475l = o3Var;
        }

        public final String invoke() {
            return MfLobbyService.n1().d1(this.f31475l.k(), this.f31475l.E());
        }
    }

    static final class h extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31476l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(o3 o3Var) {
            super(0);
            this.f31476l = o3Var;
        }

        public final String invoke() {
            MfLobbyService n12 = MfLobbyService.n1();
            String l10 = this.f31476l.l();
            if (l10 == null) {
                l10 = "";
            }
            return n12.V0(l10);
        }
    }

    static final class i extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31477l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(o3 o3Var) {
            super(0);
            this.f31477l = o3Var;
        }

        @NotNull
        public final String invoke() {
            s0 s0Var = s0.f39155a;
            return String.format(Locale.ROOT, "%d_%d", Arrays.copyOf(new Object[]{Long.valueOf(this.f31477l.k()), Long.valueOf(this.f31477l.H())}, 2));
        }
    }

    static final class j extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31478l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(o3 o3Var) {
            super(0);
            this.f31478l = o3Var;
        }

        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(this.f31478l.M(16));
        }
    }

    static final class k extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31479l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(o3 o3Var) {
            super(0);
            this.f31479l = o3Var;
        }

        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(Intrinsics.a(this.f31479l.C("Multiplier").toLowerCase(Locale.ROOT), mpsrvConstants.PYRC2LTrue));
        }
    }

    static final class l extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31480l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(o3 o3Var) {
            super(0);
            this.f31480l = o3Var;
        }

        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(Intrinsics.a(this.f31480l.C("Wilds").toLowerCase(Locale.ROOT), mpsrvConstants.PYRC2LTrue));
        }
    }

    static final class m extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31481l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        m(o3 o3Var) {
            super(0);
            this.f31481l = o3Var;
        }

        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(0 < this.f31481l.x());
        }
    }

    static final class n extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31482l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(o3 o3Var) {
            super(0);
            this.f31482l = o3Var;
        }

        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(this.f31482l.M(8));
        }
    }

    static final class o extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31483l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o(o3 o3Var) {
            super(0);
            this.f31483l = o3Var;
        }

        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(this.f31483l.M(1));
        }
    }

    static final class p extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31484l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        p(o3 o3Var) {
            super(0);
            this.f31484l = o3Var;
        }

        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(this.f31484l.M(8192));
        }
    }

    static final class q extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31485l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        q(o3 o3Var) {
            super(0);
            this.f31485l = o3Var;
        }

        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(2 == w1.w(this.f31485l.I(), "pType", 1));
        }
    }

    static final class r extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31486l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        r(o3 o3Var) {
            super(0);
            this.f31486l = o3Var;
        }

        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(this.f31486l.M(512));
        }
    }

    static final class s extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31487l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        s(o3 o3Var) {
            super(0);
            this.f31487l = o3Var;
        }

        @NotNull
        public final String invoke() {
            return this.f31487l.C("lines");
        }
    }

    static final class t extends kotlin.jvm.internal.t implements Function0<Long> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31488l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        t(o3 o3Var) {
            super(0);
            this.f31488l = o3Var;
        }

        @NotNull
        /* renamed from: b */
        public final Long invoke() {
            return Long.valueOf(w1.w(this.f31488l.I(), "maxBet", -1));
        }
    }

    static final class u extends kotlin.jvm.internal.t implements Function0<Long> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31489l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        u(o3 o3Var) {
            super(0);
            this.f31489l = o3Var;
        }

        @NotNull
        /* renamed from: b */
        public final Long invoke() {
            return Long.valueOf(w1.w(this.f31489l.I(), "maxS", -1));
        }
    }

    static final class v extends kotlin.jvm.internal.t implements Function0<Long> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31490l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        v(o3 o3Var) {
            super(0);
            this.f31490l = o3Var;
        }

        @NotNull
        /* renamed from: b */
        public final Long invoke() {
            return Long.valueOf(w1.w(this.f31490l.I(), "minBet", -1));
        }
    }

    static final class w extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31491l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        w(o3 o3Var) {
            super(0);
            this.f31491l = o3Var;
        }

        @NotNull
        public final String invoke() {
            return p1.w(this.f31491l.o().k());
        }
    }

    static final class x extends kotlin.jvm.internal.t implements Function0<Integer> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31492l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        x(o3 o3Var) {
            super(0);
            this.f31492l = o3Var;
        }

        @NotNull
        public final Integer invoke() {
            return Integer.valueOf(w1.r(this.f31492l.B(), "numOf", 0));
        }
    }

    static final class y extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31493l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        y(o3 o3Var) {
            super(0);
            this.f31493l = o3Var;
        }

        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(w1.p(this.f31493l.I(), "pFF", false));
        }
    }

    static final class z extends kotlin.jvm.internal.t implements Function0<Long> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f31494l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        z(o3 o3Var) {
            super(0);
            this.f31494l = o3Var;
        }

        @NotNull
        /* renamed from: b */
        public final Long invoke() {
            return Long.valueOf(w1.w(this.f31494l.I(), "ttId", 0));
        }
    }

    public o3(@NotNull m3 m3Var, @NotNull JsonObject jsonObject, @NotNull JsonObject jsonObject2) {
        this.f31438a = m3Var;
        this.f31439b = jsonObject;
        this.f31440c = jsonObject2;
        if (P()) {
            Iterator<JsonElement> it = w1.n(jsonObject2, "jpots").iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JsonElement next = it.next();
                if (w1.C(next)) {
                    o0 o0Var = new o0((JsonObject) next);
                    if (!o0Var.e()) {
                        W(o0Var, true);
                        break;
                    }
                }
            }
        }
        this.K = o.a(new k(this));
        this.L = o.a(new l(this));
    }

    /* access modifiers changed from: private */
    public final String C(String str) {
        JsonObject L2 = w1.L(this.f31440c.get("props"));
        if (L2.has(str)) {
            return w1.O(L2.get(str), "");
        }
        return "";
    }

    /* access modifiers changed from: private */
    public final boolean M(int i10) {
        return 0 != (((long) i10) & j());
    }

    /* access modifiers changed from: private */
    public final List<String> T(long j10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14 = false;
        if (j10 == 0 || j10 == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return r.p("In House", "Stars Group");
        }
        if (j10 == 1) {
            return q.e("Leander");
        }
        if (j10 == 3) {
            return q.e("Evolution");
        }
        if (j10 == 4) {
            return q.e("Net Ent");
        }
        if (j10 == 5) {
            return q.e("Lite");
        }
        if (j10 == 7 || j10 == 100) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            return q.e("NYX");
        }
        if (j10 == 8 || j10 == 11) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (!z12 && j10 != 25) {
            z13 = false;
        } else {
            z13 = true;
        }
        if (z13) {
            return q.e("PlayTech");
        }
        if (j10 == 9) {
            return q.e("Greentube");
        }
        if (j10 == 10 || j10 == 38) {
            z14 = true;
        }
        if (z14) {
            return q.e("Microgaming");
        }
        if (j10 == 12) {
            return r.p("Play N Go", "play and go");
        }
        if (j10 == 13) {
            return q.e("Ingenuity");
        }
        if (j10 == 14) {
            return q.e("Stars Slots");
        }
        if (j10 == 15) {
            return q.e("Thunderkick");
        }
        if (j10 == 16) {
            return q.e("Pragmatic");
        }
        if (j10 == 17) {
            return q.e("Onseo");
        }
        if (j10 == 18) {
            return q.e("Core");
        }
        if (j10 == 19) {
            return q.e("Sky Wind");
        }
        if (j10 == 20) {
            return q.e("RTG");
        }
        if (j10 == 21) {
            return r.p("High 5", "high five", "hi 5", "hi five");
        }
        if (j10 == 22) {
            return q.e("");
        }
        if (j10 == 23) {
            return q.e("Blueprint");
        }
        if (j10 == 24) {
            return q.e("YGGDRASIL");
        }
        if (j10 == 26) {
            return q.e("IGT");
        }
        if (j10 == 27) {
            return q.e("StakeLogic");
        }
        if (j10 == 28) {
            return q.e("Cayetano");
        }
        if (j10 == 29) {
            return q.e("Inspired");
        }
        if (j10 == 30) {
            return q.e("SG Digital");
        }
        if (j10 == 31) {
            return q.e("Relax");
        }
        if (j10 == 32) {
            return q.e("ELK");
        }
        if (j10 == 33) {
            return q.e("iSoftbet");
        }
        if (j10 == 34) {
            return q.e("Winafar");
        }
        if (j10 == 35) {
            return q.e("Push");
        }
        if (j10 == 37) {
            return q.e("Pragmatic Live");
        }
        if (j10 == 39) {
            return q.e("RubyPlay");
        }
        return r.j();
    }

    @NotNull
    public static final String U(@NotNull String str) {
        return M.f(str);
    }

    @NotNull
    public static final String d(@NotNull String str) {
        return M.c(str);
    }

    private final long j() {
        return ((Number) this.f31450m.getValue()).longValue();
    }

    public final boolean A() {
        return ((Boolean) this.f31442e.getValue()).booleanValue();
    }

    @NotNull
    public final JsonObject B() {
        return this.f31439b;
    }

    public final long D() {
        return ((Number) this.f31443f.getValue()).longValue();
    }

    public final String E() {
        return (String) this.f31441d.getValue();
    }

    public final String F(boolean z10) {
        boolean z11;
        String z12 = w1.z(this.f31440c, "ttRName");
        if (!z10) {
            return z12;
        }
        if (z12 == null || z12.length() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            return M.f(z12);
        }
        return z12;
    }

    public final long G() {
        return ((Number) this.f31444g.getValue()).longValue();
    }

    public final long H() {
        return ((Number) this.f31445h.getValue()).longValue();
    }

    @NotNull
    public final JsonObject I() {
        return this.f31440c;
    }

    @NotNull
    public final String J() {
        return (String) this.A.getValue();
    }

    @NotNull
    public final List<String> K() {
        return (List) this.f31454q.getValue();
    }

    public final boolean L() {
        return ((Boolean) this.f31459v.getValue()).booleanValue();
    }

    public final boolean N() {
        return ((Boolean) this.f31463z.getValue()).booleanValue();
    }

    public final boolean O() {
        return ((Boolean) this.f31460w.getValue()).booleanValue();
    }

    public final boolean P() {
        return ((Boolean) this.f31458u.getValue()).booleanValue();
    }

    public final boolean Q() {
        return ((Boolean) this.f31462y.getValue()).booleanValue();
    }

    public final boolean R() {
        return ((Boolean) this.f31453p.getValue()).booleanValue();
    }

    public final boolean S() {
        return ((Boolean) this.f31461x.getValue()).booleanValue();
    }

    public final void V(@NotNull m3 m3Var) {
        this.f31438a = m3Var;
    }

    public final boolean W(@NotNull o0 o0Var, boolean z10) {
        long j10;
        boolean z11;
        boolean z12;
        e1 e1Var;
        boolean z13 = false;
        if (!o0Var.e()) {
            e1 f10 = f();
            a aVar = M;
            o0.a b10 = aVar.e(f10, o0Var);
            if (b10 == null) {
                if (A()) {
                    e1Var = f10;
                } else {
                    e1Var = aVar.d(o0Var.c());
                }
                if (e1Var != f10) {
                    b10 = aVar.e(e1Var, o0Var);
                    f10 = e1Var;
                }
            }
            if (b10 != null) {
                j10 = b10.a();
            } else {
                j10 = o0Var.a();
            }
            long j11 = this.H - j10;
            if (j11 < 0 || j11 > 1000000 || this.G != f10 || this.I != o0Var.d()) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z10 || this.G == f10) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z14 = z12 & z11;
            if (0 < j10) {
                z13 = true;
            }
            z13 &= z14;
            if (z13) {
                this.H = j10;
                this.G = f10;
                this.I = o0Var.d();
            }
        }
        return z13;
    }

    public final int e() {
        if (this.J == 0) {
            this.J = r0.e0(this.f31440c);
        }
        return this.J;
    }

    public final e1 f() {
        return (e1) this.B.getValue();
    }

    @NotNull
    public final String g() {
        return (String) this.C.getValue();
    }

    @NotNull
    public final String h() {
        return (String) this.f31456s.getValue();
    }

    @NotNull
    public final String i() {
        String h10 = h();
        return r.E(h10) ? J() : h10;
    }

    public final long k() {
        return ((Number) this.f31446i.getValue()).longValue();
    }

    public final String l() {
        return (String) this.f31448k.getValue();
    }

    public final String m() {
        return (String) this.f31449l.getValue();
    }

    @NotNull
    public final String n() {
        return (String) this.f31447j.getValue();
    }

    @NotNull
    public final m3 o() {
        return this.f31438a;
    }

    public final boolean p() {
        return ((Boolean) this.K.getValue()).booleanValue();
    }

    public final boolean q() {
        return ((Boolean) this.L.getValue()).booleanValue();
    }

    public final e1 r() {
        return this.G;
    }

    public final long s() {
        return this.I;
    }

    public final long t() {
        return this.H;
    }

    public final String u() {
        return (String) this.D.getValue();
    }

    public final long v() {
        return ((Number) this.f31452o.getValue()).longValue();
    }

    public final long w() {
        return ((Number) this.f31455r.getValue()).longValue();
    }

    public final long x() {
        return ((Number) this.f31451n.getValue()).longValue();
    }

    @NotNull
    public final String y() {
        return (String) this.E.getValue();
    }

    public final int z() {
        return ((Number) this.f31457t.getValue()).intValue();
    }
}
