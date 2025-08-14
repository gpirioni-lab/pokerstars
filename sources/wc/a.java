package wc;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import cl.q;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRRegulatorAccValEventType;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.UrlResolver;
import com.pokerstars.mpsrv.UserInfo;
import com.sumsub.sns.core.SNSMobileSDK;
import com.sumsub.sns.core.data.listener.SNSErrorHandler;
import com.sumsub.sns.core.data.listener.TokenExpirationHandler;
import com.sumsub.sns.core.data.model.SNSCompletionResult;
import com.sumsub.sns.core.data.model.SNSException;
import com.sumsub.sns.core.data.model.SNSSDKState;
import gf.o;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import ld.f0;
import le.s0;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import retrofit2.u;
import retrofit2.v;
import se.n1;
import uk.pokerstars.casino.R;
import we.g0;
import we.n0;
import we.p1;
import we.z0;

public final class a implements o {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f28576a = new a();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static boolean f28577b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static String f28578c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static String f28579d = "/api/v1-preview/account/sumsub/token";
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static String f28580e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static int f28581f;

    /* renamed from: g  reason: collision with root package name */
    private static n1 f28582g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public static SNSMobileSDK.SDK f28583h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static kotlin.coroutines.d<? super String> f28584i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final b f28585j = new b();
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private static final UrlResolver.Listener f28586k = new l();

    /* renamed from: wc.a$a  reason: collision with other inner class name */
    public /* synthetic */ class C0435a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f28587a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.pokerstars.mpsrv.PYRRegulatorAccValEventType[] r0 = com.pokerstars.mpsrv.PYRRegulatorAccValEventType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mpsrv.PYRRegulatorAccValEventType r1 = com.pokerstars.mpsrv.PYRRegulatorAccValEventType.PYRRAV_WaitAnnAtt     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.pokerstars.mpsrv.PYRRegulatorAccValEventType r1 = com.pokerstars.mpsrv.PYRRegulatorAccValEventType.PYRRAV_SuspendedByAnnAtt     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f28587a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: wc.a.C0435a.<clinit>():void");
        }
    }

    public static final class b extends Authentication.Listener {
        b() {
        }

        public void onLogout(long j10) {
            SNSMobileSDK.SDK g10 = a.f28583h;
            if (g10 != null) {
                g10.dismiss();
            }
            a.f28583h = null;
            a.f28584i = null;
        }
    }

    public static final class c implements retrofit2.d<s0> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f28588a;

        /* renamed from: wc.a$c$a  reason: collision with other inner class name */
        static final class C0436a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ u<s0> f28589l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0436a(u<s0> uVar) {
                super(0);
                this.f28589l = uVar;
            }

            @NotNull
            public final String invoke() {
                u<s0> uVar = this.f28589l;
                return "onResponse() web auth params -> " + uVar;
            }
        }

        static final class b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ s0 f28590l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(s0 s0Var) {
                super(0);
                this.f28590l = s0Var;
            }

            @NotNull
            public final String invoke() {
                String a10 = this.f28590l.a();
                return "onResponse()  accessToken " + a10;
            }
        }

        c(int i10) {
            this.f28588a = i10;
        }

        private final void a(String str) {
            int i10 = this.f28588a;
            if (i10 > 1) {
                a.f28576a.w(false, i10 - 1);
                return;
            }
            a.f28576a.v(str);
            z0.i(Translation.translate("TXTCLI_SorryX_we_are_unable_to_comple_ELL"), f0.A0().getAppName(), (Fragment) null, (String) null, false, (Navigator.OnCompletedListener) null, (MessageBoxFragment.AlertScreenButton) null, 124, (Object) null);
        }

        public void onFailure(@NotNull retrofit2.b<s0> bVar, @NotNull Throwable th2) {
            String message = th2.getMessage();
            a("requestToken onFailure: " + message);
        }

        public void onResponse(@NotNull retrofit2.b<s0> bVar, @NotNull u<s0> uVar) {
            a3 a3Var = a3.f30956a;
            com.pokerstars.mf.f fVar = com.pokerstars.mf.f.SSUB;
            a3.f(a3Var, this, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new C0436a(uVar), 6, (Object) null);
            s0 a10 = uVar.a();
            boolean z10 = false;
            if (a10 != null) {
                a3.f(a3Var, this, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b(a10), 6, (Object) null);
                if (p1.u(a10.a())) {
                    a.f28576a.A(a10.a());
                    z10 = true;
                }
            }
            if (!z10) {
                a("requestToken onResponse() error: " + uVar);
            }
        }
    }

    public static final class d implements SNSErrorHandler {

        /* renamed from: wc.a$d$a  reason: collision with other inner class name */
        static final class C0437a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ SNSException f28591l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0437a(SNSException sNSException) {
                super(0);
                this.f28591l = sNSException;
            }

            @NotNull
            public final String invoke() {
                SNSException sNSException = this.f28591l;
                return "The SDK throws an exception. Exception: " + sNSException;
            }
        }

        d() {
        }

        public void onError(@NotNull SNSException sNSException) {
            a3.f(a3.f30956a, this, com.pokerstars.mf.f.SSUB, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new C0437a(sNSException), 6, (Object) null);
        }
    }

    static final class e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f28592l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(String str) {
            super(0);
            this.f28592l = str;
        }

        @NotNull
        public final String invoke() {
            return String.valueOf(this.f28592l);
        }
    }

    static final class f extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ int f28593l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(int i10) {
            super(0);
            this.f28593l = i10;
        }

        @NotNull
        public final String invoke() {
            int i10 = this.f28593l;
            return "Retry attempts left: " + i10;
        }
    }

    static final class g extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f28594l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(String str) {
            super(0);
            this.f28594l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f28594l;
            return "Add query param verificationSourceType: " + str;
        }
    }

    public static final class h implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28595a;

        /* renamed from: wc.a$h$a  reason: collision with other inner class name */
        static final class C0438a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0438a f28596l = new C0438a();

            C0438a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                String b10 = a.f28580e;
                return "OAuth request cookies -> " + b10;
            }
        }

        h(String str) {
            this.f28595a = str;
        }

        public void a(Object obj, Object obj2, Error error) {
            String str;
            if (error == null) {
                if (obj2 instanceof String) {
                    str = (String) obj2;
                } else {
                    str = null;
                }
                if (str != null) {
                    String str2 = this.f28595a;
                    JsonObject G = w1.G(str);
                    if (w1.C(G)) {
                        a aVar = a.f28576a;
                        a.f28580e = n1.f28257a.a(str2, p1.C(w1.z(G, "token")), p1.C(w1.z(G, "signature")));
                        a3.f(a3.f30956a, this, com.pokerstars.mf.f.SSUB, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, C0438a.f28596l, 6, (Object) null);
                        a.x(a.f28576a, false, 0, 3, (Object) null);
                    }
                }
            }
        }
    }

    public static final class i extends Navigator.TaskActivityRunnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28597a;

        i(String str) {
            this.f28597a = str;
        }

        public void run() {
            Activity activity = getActivity();
            if (activity != null) {
                a.f28576a.B(this.f28597a, activity);
            }
        }
    }

    static final class j extends t implements Function2<SNSCompletionResult, SNSSDKState, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final j f28598l = new j();

        /* renamed from: wc.a$j$a  reason: collision with other inner class name */
        static final class C0439a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0439a f28599l = new C0439a();

            C0439a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "The SDK finished successfully";
            }
        }

        static final class b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ SNSCompletionResult f28600l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(SNSCompletionResult sNSCompletionResult) {
                super(0);
                this.f28600l = sNSCompletionResult;
            }

            @NotNull
            public final String invoke() {
                Throwable exception = ((SNSCompletionResult.AbnormalTermination) this.f28600l).getException();
                return "The SDK got closed because of errors: " + exception;
            }
        }

        j() {
            super(2);
        }

        public final void a(@NotNull SNSCompletionResult sNSCompletionResult, @NotNull SNSSDKState sNSSDKState) {
            if (sNSCompletionResult instanceof SNSCompletionResult.SuccessTermination) {
                a3.f(a3.f30956a, a.f28576a, com.pokerstars.mf.f.SSUB, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, C0439a.f28599l, 6, (Object) null);
            } else if (sNSCompletionResult instanceof SNSCompletionResult.AbnormalTermination) {
                a3.f(a3.f30956a, a.f28576a, com.pokerstars.mf.f.SSUB, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b(sNSCompletionResult), 6, (Object) null);
            }
            a.f28583h = null;
            a.f28584i = null;
            if (a.f28577b) {
                Authentication.resumeLogout();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((SNSCompletionResult) obj, (SNSSDKState) obj2);
            return Unit.f39065a;
        }
    }

    public static final class k implements TokenExpirationHandler {

        @kotlin.coroutines.jvm.internal.f(c = "com.ngapp.dependencies.sumsub.MfSumSub$updateToken$tokenExpirationHandler$1$onTokenExpired$1", f = "MfSumSub.kt", l = {158}, m = "invokeSuspend")
        /* renamed from: wc.a$k$a  reason: collision with other inner class name */
        static final class C0440a extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super String>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f28601q;

            /* renamed from: r  reason: collision with root package name */
            private /* synthetic */ Object f28602r;

            /* renamed from: wc.a$k$a$a  reason: collision with other inner class name */
            static final class C0441a extends t implements Function0<String> {

                /* renamed from: l  reason: collision with root package name */
                final /* synthetic */ String f28603l;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                C0441a(String str) {
                    super(0);
                    this.f28603l = str;
                }

                @NotNull
                public final String invoke() {
                    String str = this.f28603l;
                    return "Token updated: " + str;
                }
            }

            C0440a(kotlin.coroutines.d<? super C0440a> dVar) {
                super(2, dVar);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                C0440a aVar = new C0440a(dVar);
                aVar.f28602r = obj;
                return aVar;
            }

            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super String> dVar) {
                return ((C0440a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                m0 m0Var;
                Object f10 = d.f();
                int i10 = this.f28601q;
                if (i10 == 0) {
                    sk.u.b(obj);
                    m0 m0Var2 = (m0) this.f28602r;
                    a aVar = a.f28576a;
                    this.f28602r = m0Var2;
                    this.f28601q = 1;
                    Object c10 = aVar.t(this);
                    if (c10 == f10) {
                        return f10;
                    }
                    Object obj2 = c10;
                    m0Var = m0Var2;
                    obj = obj2;
                } else if (i10 == 1) {
                    sk.u.b(obj);
                    m0Var = (m0) this.f28602r;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str = (String) obj;
                a3.f(a3.f30956a, m0Var, com.pokerstars.mf.f.SSUB, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new C0441a(str), 6, (Object) null);
                return str;
            }
        }

        k() {
        }

        public String onTokenExpired() {
            return (String) j.b((CoroutineContext) null, new C0440a((kotlin.coroutines.d<? super C0440a>) null), 1, (Object) null);
        }
    }

    public static final class l extends UrlResolver.Listener {

        /* renamed from: wc.a$l$a  reason: collision with other inner class name */
        static final class C0442a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0442a f28604l = new C0442a();

            C0442a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                String e10 = a.f28578c;
                String h10 = a.f28579d;
                return "REST API url : " + e10 + ", path: " + h10;
            }
        }

        l() {
        }

        public void onUrlResolved(long j10, @NotNull String str) {
            if (a.f28581f == ((int) j10)) {
                Uri safeParseUri = UrlUtils.safeParseUri("MfSumSub", str);
                String scheme = safeParseUri.getScheme();
                String host = safeParseUri.getHost();
                a.f28578c = scheme + "://" + host;
                a.f28579d = MfLobbyService.n1().T1("/api/v1-preview/account/sumsub/token");
                a3.f(a3.f30956a, this, com.pokerstars.mf.f.SSUB, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, C0442a.f28604l, 6, (Object) null);
                we.j.f(p1.u(a.f28578c));
                a.f28581f = 0;
                a.x(a.f28576a, false, 0, 3, (Object) null);
            }
        }

        public void onUrlResolvedError(@NotNull Error error) {
            a aVar = a.f28576a;
            String message = error.getMessage();
            aVar.v("onUrlResolvedError: " + message);
        }
    }

    private a() {
    }

    /* access modifiers changed from: private */
    public final void A(String str) {
        g3.P(new i(str), (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: private */
    public final void B(String str, Activity activity) {
        int i10;
        if (f28583h == null) {
            k kVar = new k();
            SNSMobileSDK.Builder withDebug = SNSMobileSDK.Builder.withHandlers$default(new SNSMobileSDK.Builder(activity).withAccessToken(str, kVar), (Function1) null, (Function2) null, j.f28598l, (Function2) null, (Function1) null, (q) null, (Function2) null, 123, (Object) null).withErrorHandler(u(activity.getApplicationContext())).withDebug(false);
            if (g0.d()) {
                i10 = R.style.SumSubDarkStyle;
            } else {
                i10 = R.style.SumSubLightStyle;
            }
            SNSMobileSDK.SDK build = withDebug.withTheme(i10).build();
            f28583h = build;
            if (build != null) {
                build.launch();
            }
        }
        kotlin.coroutines.d<? super String> dVar = f28584i;
        if (dVar != null) {
            dVar.resumeWith(sk.t.b(str));
        }
        f28584i = null;
    }

    private final String C() {
        UserInfo F2 = MfRAMService.R1().F2();
        PYRRegulatorAccValEventType regAccValEventType = F2 != null ? F2.getRegAccValEventType() : null;
        int i10 = regAccValEventType == null ? -1 : C0435a.f28587a[regAccValEventType.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return "reverification";
        }
        return null;
    }

    private final retrofit2.d<s0> s(int i10) {
        return new c(i10);
    }

    /* access modifiers changed from: private */
    public final Object t(kotlin.coroutines.d<? super String> dVar) {
        kotlin.coroutines.h hVar = new kotlin.coroutines.h(c.d(dVar));
        f28584i = hVar;
        x(f28576a, false, 0, 3, (Object) null);
        Object a10 = hVar.a();
        if (a10 == d.f()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return a10;
    }

    private final SNSErrorHandler u(Context context) {
        return new d();
    }

    /* access modifiers changed from: private */
    public final void v(String str) {
        a3.F(a3.f30956a, this, com.pokerstars.mf.f.SSUB, com.pokerstars.mf.e.ERROR, (com.pokerstars.mf.f[]) null, new e(str), 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void w(boolean z10, int i10) {
        int i11;
        String str;
        retrofit2.b<s0> a10;
        String str2 = f28578c;
        if (str2 != null) {
            if (f28582g == null) {
                f28582g = (n1) new v.b().g(n0.f()).b(wo.k.f()).b(uo.a.g(new GsonBuilder().setLenient().create())).c(str2).e().b(n1.class);
            }
            if (z10) {
                i11 = MfLobbyService.n1().U1();
            } else {
                i11 = i10;
            }
            a3 a3Var = a3.f30956a;
            a aVar = f28576a;
            com.pokerstars.mf.f fVar = com.pokerstars.mf.f.SSUB;
            a3.f(a3Var, aVar, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new f(i11), 6, (Object) null);
            if (i11 > 0 && (str = f28580e) != null) {
                HashMap hashMap = new HashMap();
                String C = aVar.C();
                if (C != null) {
                    a3.f(a3Var, aVar, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new g(C), 6, (Object) null);
                    hashMap.put("verificationSourceType", C);
                }
                n1 n1Var = f28582g;
                if (n1Var != null && (a10 = n1Var.a(f28579d, n1.f28257a.b(str, str2), hashMap)) != null) {
                    a10.enqueue(aVar.s(i11));
                }
            }
        }
    }

    static /* synthetic */ void x(a aVar, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        aVar.w(z10, i10);
    }

    private final void y() {
        if (f28578c == null && f28581f == 0) {
            f28581f = (int) UrlResolver.resolveUrl(WebComponentsConstants.STARSWEB_TAG);
        }
    }

    private final void z() {
        MfRAMService R1 = MfRAMService.R1();
        UserInfo F2 = R1.F2();
        if (F2 != null) {
            R1.v1(PYRWebTokenType.PYRT_RationalWebServices, true, new h(F2.getWebId()));
        }
    }

    public void a(boolean z10) {
        f28577b = z10;
        y();
        z();
    }
}
