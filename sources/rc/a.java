package rc;

import a5.b;
import androidx.fragment.app.Fragment;
import com.pokerstars.mf.MfConfigServiceDelegate;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfLobbyServiceExt;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.PYRWebTokenType;
import df.a;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.c1;
import ln.k0;
import ln.m0;
import ln.o0;
import ln.w0;
import ln.y1;
import n5.b;
import n5.h;
import org.jetbrains.annotations.NotNull;
import se.i1;
import sk.y;
import we.n0;

public final class a implements gf.g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f27796a = new a();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final sk.m f27797b = o.a(C0418a.f27812l);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final sk.m f27798c = o.a(b.f27813l);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final sk.m f27799d = o.a(i.f27820l);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final sk.m f27800e = o.a(h.f27819l);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final sk.m f27801f = o.a(c.f27814l);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final sk.m f27802g = o.a(d.f27815l);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final sk.m f27803h = o.a(f.f27817l);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final sk.m f27804i = o.a(g.f27818l);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final sk.m f27805j = o.a(e.f27816l);

    /* renamed from: k  reason: collision with root package name */
    private static h.a f27806k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private static final com.pokerstars.mf.c f27807l = new com.pokerstars.mf.c();

    /* renamed from: m  reason: collision with root package name */
    private static y1 f27808m;

    /* renamed from: n  reason: collision with root package name */
    private static a5.b f27809n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private static final k0 f27810o = new s(k0.f43805b0);

    /* renamed from: p  reason: collision with root package name */
    private static MfConfigServiceDelegate f27811p;

    /* renamed from: rc.a$a  reason: collision with other inner class name */
    static final class C0418a extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final C0418a f27812l = new C0418a();

        C0418a() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            String A = w1.A(MfLobbyService.n1().t0(), "graphQL", "APIResolverTag");
            return A == null ? "starsweb_api" : A;
        }
    }

    static final class b extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f27813l = new b();

        b() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            String A = w1.A(MfLobbyService.n1().t0(), "graphQL", "socketResolverTag");
            return A == null ? "wss_starsweb_api" : A;
        }
    }

    static final class c extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f27814l = new c();

        c() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            String A = w1.A(MfLobbyService.n1().t0(), "graphQL", "baseUrlFallback");
            return A == null ? "https://api.starsweb.io" : A;
        }
    }

    static final class d extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f27815l = new d();

        d() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            String A = w1.A(MfLobbyService.n1().t0(), "graphQL", "baseSocketUrlFallback");
            return A == null ? "wss://api.starsweb.io" : A;
        }
    }

    static final class e extends kotlin.jvm.internal.t implements Function0<Long> {

        /* renamed from: l  reason: collision with root package name */
        public static final e f27816l = new e();

        e() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final Long invoke() {
            return Long.valueOf(w1.w(MfLobbyService.n1().t0(), "graphQL.pingIntervalMs", 50000));
        }
    }

    static final class f extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final f f27817l = new f();

        f() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return MfRAMService.R1().A1().toString();
        }
    }

    static final class g extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final g f27818l = new g();

        g() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return MfRAMService.R1().B1().toString();
        }
    }

    static final class h extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final h f27819l = new h();

        h() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            String A = w1.A(MfLobbyService.n1().t0(), "graphQL", "tokenKey");
            return A == null ? "Authorization" : A;
        }
    }

    static final class i extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final i f27820l = new i();

        i() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            String A = w1.A(MfLobbyService.n1().t0(), "graphQL", "tokenType");
            return A == null ? "Bearer" : A;
        }
    }

    static final class j extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final j f27821l = new j();

        j() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Cancelling LargePrizeNotifications subscription";
        }
    }

    static final class k extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Throwable f27822l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(Throwable th2) {
            super(0);
            this.f27822l = th2;
        }

        @NotNull
        public final String invoke() {
            String message = this.f27822l.getMessage();
            return message == null ? "Apollo Exception" : message;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.ngapp.dependencies.graphql.GraphQLClient$getUnreadNotifications$1", f = "GraphQLClient.kt", l = {169}, m = "invokeSuspend")
    static final class l extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f27823q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ Function1<List<? extends Object>, Unit> f27824r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ Function1<List<? extends Object>, Unit> f27825s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(Function1<? super List<? extends Object>, Unit> function1, Function1<? super List<? extends Object>, Unit> function12, kotlin.coroutines.d<? super l> dVar) {
            super(2, dVar);
            this.f27824r = function1;
            this.f27825s = function12;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new l(this.f27824r, this.f27825s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((l) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:16:0x003d  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r4.f27823q
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L_0x0018
                if (r1 != r3) goto L_0x0010
                sk.u.b(r5)
                goto L_0x0037
            L_0x0010:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L_0x0018:
                sk.u.b(r5)
                rc.a r5 = rc.a.f27796a
                a5.b r5 = r5.n()
                if (r5 == 0) goto L_0x003a
                df.b r1 = new df.b
                r1.<init>()
                a5.a r5 = r5.A(r1)
                if (r5 == 0) goto L_0x003a
                r4.f27823q = r3
                java.lang.Object r5 = r5.a(r4)
                if (r5 != r0) goto L_0x0037
                return r0
            L_0x0037:
                b5.g r5 = (b5.g) r5
                goto L_0x003b
            L_0x003a:
                r5 = r2
            L_0x003b:
                if (r5 == 0) goto L_0x005a
                kotlin.jvm.functions.Function1<java.util.List<? extends java.lang.Object>, kotlin.Unit> r0 = r4.f27824r
                kotlin.jvm.functions.Function1<java.util.List<? extends java.lang.Object>, kotlin.Unit> r1 = r4.f27825s
                boolean r3 = r5.a()
                if (r3 == 0) goto L_0x004d
                java.util.List<b5.l> r5 = r5.f8082d
                r0.invoke(r5)
                goto L_0x005a
            L_0x004d:
                D r5 = r5.f8081c
                df.b$b r5 = (df.b.C0659b) r5
                if (r5 == 0) goto L_0x0057
                java.util.List r2 = r5.a()
            L_0x0057:
                r1.invoke(r2)
            L_0x005a:
                kotlin.Unit r5 = kotlin.Unit.f39065a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: rc.a.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.ngapp.dependencies.graphql.GraphQLClient$initWebsocket$1", f = "GraphQLClient.kt", l = {}, m = "invokeSuspend")
    static final class m extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d<? super Map<String, ? extends Object>>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f27826q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ String f27827r;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        m(String str, kotlin.coroutines.d<? super m> dVar) {
            super(1, dVar);
            this.f27827r = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new m(this.f27827r, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f27826q == 0) {
                sk.u.b(obj);
                a aVar = a.f27796a;
                String r10 = aVar.r();
                String s10 = aVar.s();
                String str = this.f27827r;
                return m0.f(y.a(r10, s10 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str));
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* renamed from: l */
        public final Object invoke(kotlin.coroutines.d<? super Map<String, ? extends Object>> dVar) {
            return ((m) create(dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    static final class n extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final n f27828l = new n();

        n() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            a aVar = a.f27796a;
            String l10 = aVar.p();
            String m10 = aVar.q();
            return "Trying to establish Websocket connection on SERVER_URL: " + l10 + ", WEBSOCKET_URL: " + m10;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.ngapp.dependencies.graphql.GraphQLClient$initWebsocket$3", f = "GraphQLClient.kt", l = {119}, m = "invokeSuspend")
    static final class o extends kotlin.coroutines.jvm.internal.l implements cl.n<Throwable, Long, kotlin.coroutines.d<? super Boolean>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f27829q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f27830r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ long f27831s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ a f27832t;

        /* renamed from: rc.a$o$a  reason: collision with other inner class name */
        static final class C0419a extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f27833l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ Throwable f27834m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0419a(long j10, Throwable th2) {
                super(0);
                this.f27833l = j10;
                this.f27834m = th2;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f27833l;
                String message = this.f27834m.getMessage();
                if (message == null) {
                    message = "Apollo WebSocket Exception";
                }
                return "Attempt: " + j10 + ", " + message;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o(a aVar, kotlin.coroutines.d<? super o> dVar) {
            super(3, dVar);
            this.f27832t = aVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return l((Throwable) obj, ((Number) obj2).longValue(), (kotlin.coroutines.d) obj3);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            long j10;
            Object f10 = d.f();
            int i10 = this.f27829q;
            boolean z10 = true;
            if (i10 == 0) {
                sk.u.b(obj);
                long j11 = this.f27831s;
                a3.k(a3.f30956a, this.f27832t, com.pokerstars.mf.f.IDP_CLIENT, com.pokerstars.mf.e.ERROR, (com.pokerstars.mf.f[]) null, new C0419a(j11, (Throwable) this.f27830r), 4, (Object) null);
                this.f27831s = j11;
                this.f27829q = 1;
                if (w0.a((1 + j11) * 1000, this) == f10) {
                    return f10;
                }
                j10 = j11;
            } else if (i10 == 1) {
                j10 = this.f27831s;
                sk.u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (j10 >= 3) {
                z10 = false;
            }
            return kotlin.coroutines.jvm.internal.b.a(z10);
        }

        public final Object l(@NotNull Throwable th2, long j10, kotlin.coroutines.d<? super Boolean> dVar) {
            o oVar = new o(this.f27832t, dVar);
            oVar.f27830r = th2;
            oVar.f27831s = j10;
            return oVar.invokeSuspend(Unit.f39065a);
        }
    }

    static final class p extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Exception f27835l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        p(Exception exc) {
            super(0);
            this.f27835l = exc;
        }

        @NotNull
        public final String invoke() {
            String message = this.f27835l.getMessage();
            return message == null ? "NG: Apollo Client Initialisation Exception" : message;
        }
    }

    public static final class q extends MfConfigServiceDelegate {
        q() {
        }

        public void g() {
            if (MfRAMService.R1().B3()) {
                Authentication.requestWebToken(PYRWebTokenType.PYRT_IDP);
            }
        }
    }

    static final class r extends kotlin.jvm.internal.t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f27836l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f27837m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        r(String str, String str2) {
            super(0);
            this.f27836l = str;
            this.f27837m = str2;
        }

        public final void invoke() {
            we.h.j(this.f27836l, (Fragment) null, true, (Runnable) null, (List) null, 80, this.f27837m, 24, (Object) null);
        }
    }

    public static final class s extends kotlin.coroutines.a implements k0 {
        public s(k0.a aVar) {
            super(aVar);
        }

        public void handleException(@NotNull CoroutineContext coroutineContext, @NotNull Throwable th2) {
            a3.k(a3.f30956a, a.f27796a, com.pokerstars.mf.f.IDP_CLIENT, com.pokerstars.mf.e.ERROR, (com.pokerstars.mf.f[]) null, new k(th2), 4, (Object) null);
        }
    }

    static final class t extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final t f27838l = new t();

        t() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Subscribing for LargePrizeNotifications";
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.ngapp.dependencies.graphql.GraphQLClient$subscribeForLargePrizeNotifications$3", f = "GraphQLClient.kt", l = {155}, m = "invokeSuspend")
    static final class u extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f27839q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f27840r;

        /* renamed from: rc.a$u$a  reason: collision with other inner class name */
        static final class C0420a<T> implements on.g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ m0 f27841a;

            /* renamed from: rc.a$u$a$a  reason: collision with other inner class name */
            static final class C0421a extends kotlin.jvm.internal.t implements Function0<String> {

                /* renamed from: l  reason: collision with root package name */
                final /* synthetic */ b5.g<a.b> f27842l;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                C0421a(b5.g<a.b> gVar) {
                    super(0);
                    this.f27842l = gVar;
                }

                @NotNull
                public final String invoke() {
                    a.b bVar = (a.b) this.f27842l.f8081c;
                    a.c a10 = bVar != null ? bVar.a() : null;
                    return "GetLargePrizeNotificationsSubscription -> data received: " + a10;
                }
            }

            C0420a(m0 m0Var) {
                this.f27841a = m0Var;
            }

            /* renamed from: b */
            public final Object emit(@NotNull b5.g<a.b> gVar, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
                a3.v(a3.f30956a, this.f27841a, com.pokerstars.mf.f.IDP_CLIENT, com.pokerstars.mf.e.SUCCESS, (com.pokerstars.mf.f[]) null, new C0421a(gVar), 4, (Object) null);
                a.f27796a.j();
                return Unit.f39065a;
            }
        }

        u(kotlin.coroutines.d<? super u> dVar) {
            super(2, dVar);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            u uVar = new u(dVar);
            uVar.f27840r = obj;
            return uVar;
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((u) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            a5.a D;
            on.f i10;
            Object f10 = d.f();
            int i11 = this.f27839q;
            if (i11 == 0) {
                sk.u.b(obj);
                m0 m0Var = (m0) this.f27840r;
                a5.b k10 = a.f27796a.n();
                if (!(k10 == null || (D = k10.D(new df.a())) == null || (i10 = D.i()) == null)) {
                    C0420a aVar = new C0420a(m0Var);
                    this.f27839q = 1;
                    if (i10.collect(aVar, this) == f10) {
                        return f10;
                    }
                }
            } else if (i11 == 1) {
                sk.u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    private a() {
    }

    /* access modifiers changed from: private */
    public final a5.b n() {
        if (f27809n == null) {
            f27809n = l5.b.a(new b.a().j(p()), n0.f()).a();
        }
        return f27809n;
    }

    private final long o() {
        return ((Number) f27805j.getValue()).longValue();
    }

    /* access modifiers changed from: private */
    public final String p() {
        return (String) f27803h.getValue();
    }

    /* access modifiers changed from: private */
    public final String q() {
        return (String) f27804i.getValue();
    }

    private final void t() {
        if (f27811p == null && k1.IDP.on()) {
            f27811p = new q();
        }
    }

    public void a() {
        a3.v(a3.f30956a, this, com.pokerstars.mf.f.IDP_CLIENT, com.pokerstars.mf.e.SUCCESS, (com.pokerstars.mf.f[]) null, j.f27821l, 4, (Object) null);
        y1 y1Var = f27808m;
        if (y1Var != null) {
            y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
        }
    }

    public void b(@NotNull String str) {
        f27806k = new b.a(new m(str, (kotlin.coroutines.d<? super m>) null), o(), (Map) null, (Map) null, 0, (n5.g) null, 60, (DefaultConstructorMarker) null);
        a3.v(a3.f30956a, this, com.pokerstars.mf.f.IDP_CLIENT, com.pokerstars.mf.e.SUCCESS, (com.pokerstars.mf.f[]) null, n.f27828l, 4, (Object) null);
        try {
            b.a a10 = l5.b.a(new b.a().j(p()).m(q()), n0.f());
            h.a aVar = f27806k;
            if (aVar == null) {
                aVar = null;
            }
            try {
                f27809n = a10.n(aVar).l(new o(this, (kotlin.coroutines.d<? super o>) null)).a();
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
            a3.k(a3.f30956a, this, com.pokerstars.mf.f.IDP_CLIENT, com.pokerstars.mf.e.ERROR, (com.pokerstars.mf.f[]) null, new p(e), 4, (Object) null);
            t();
        }
        t();
    }

    @NotNull
    public String c() {
        return (String) f27801f.getValue();
    }

    public void d() {
        if (f27806k == null) {
            we.h.x("Apollo Client's Websocket isn't initialised. Call initWebsocket(token:String) first", a.class.getSimpleName(), (String) null, 4, (Object) null);
            return;
        }
        a3.v(a3.f30956a, this, com.pokerstars.mf.f.IDP_CLIENT, com.pokerstars.mf.e.SUCCESS, (com.pokerstars.mf.f[]) null, t.f27838l, 4, (Object) null);
        f27808m = k.d(ln.n0.a(c1.c().plus(f27810o)), (CoroutineContext) null, (o0) null, new u((kotlin.coroutines.d<? super u>) null), 3, (Object) null);
    }

    @NotNull
    public Map<String, String> e() {
        Map<String, String> z10 = n0.z(i1.f28208m.a());
        String r10 = r();
        String s10 = s();
        String r11 = f4.f31157e.a().r("Bearer");
        z10.put(r10, s10 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + r11);
        return z10;
    }

    @NotNull
    public String f() {
        return (String) f27798c.getValue();
    }

    @NotNull
    public String g() {
        return (String) f27797b.getValue();
    }

    @NotNull
    public String h() {
        return (String) f27802g.getValue();
    }

    public void i(@NotNull Function1<? super List<? extends Object>, Unit> function1, @NotNull Function1<? super List<? extends Object>, Unit> function12) {
        y1 unused = k.d(ln.n0.a(c1.c().plus(f27810o)), (CoroutineContext) null, (o0) null, new l(function12, function1, (kotlin.coroutines.d<? super l>) null), 3, (Object) null);
    }

    public void j() {
        String r10 = z2.r("TXTWCL_Responsible_Gaming_Reminder", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String r11 = z2.r("TXTWCL_Your_winnings_can_be_withdrawn_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        long m10 = MfLobbyServiceExt.f30774a.m();
        if (m10 > 0) {
            f27807l.a(m10, new r(r11, r10));
        } else {
            we.h.j(r11, (Fragment) null, true, (Runnable) null, (List) null, 80, r10, 24, (Object) null);
        }
    }

    @NotNull
    public String r() {
        return (String) f27800e.getValue();
    }

    @NotNull
    public String s() {
        return (String) f27799d.getValue();
    }
}
