package com.pokerstars.mf;

import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonObject;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.casinog.fragments.i5;
import com.pokerstars.mf.o8;
import com.pokerstars.mf.poker.MfPokerSettingsDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.PKRFeatureVisibilityType;
import com.pokerstars.mpsrv.ActionRequest;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Authorization;
import com.pokerstars.mpsrv.BalanceInfoEx;
import com.pokerstars.mpsrv.Bdua;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.LastLoginInfo;
import com.pokerstars.mpsrv.LicenseMismatchInfo;
import com.pokerstars.mpsrv.PYRAppFeatures;
import com.pokerstars.mpsrv.PYRBrand;
import com.pokerstars.mpsrv.PYRClientType;
import com.pokerstars.mpsrv.PYREnvironment;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRLicenseConfigFeature;
import com.pokerstars.mpsrv.PYRLimitedLoginMode;
import com.pokerstars.mpsrv.PYRLocale;
import com.pokerstars.mpsrv.PYRLoginAction;
import com.pokerstars.mpsrv.PYRNetDepositLimitGroup;
import com.pokerstars.mpsrv.PYROddsFormat;
import com.pokerstars.mpsrv.PYRPanicSelfExcludeStatus;
import com.pokerstars.mpsrv.PYRProductId;
import com.pokerstars.mpsrv.PYRRewardType;
import com.pokerstars.mpsrv.PYRStarsRewardStatus;
import com.pokerstars.mpsrv.PYRTimeZone;
import com.pokerstars.mpsrv.PYRUserFlags;
import com.pokerstars.mpsrv.PYRUserPrivileges;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.Regulator;
import com.pokerstars.mpsrv.RevalidationOptions;
import com.pokerstars.mpsrv.Settings;
import com.pokerstars.mpsrv.SignUpInfo;
import com.pokerstars.mpsrv.StarsRewardInfo;
import com.pokerstars.mpsrv.Subscription;
import com.pokerstars.mpsrv.UserInfo;
import com.pokerstars.mpsrv.VectorString;
import com.pokerstars.mpsrv.api.SrvUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Unit;
import ld.f0;
import ld.h1;
import le.j0;
import le.k0;
import se.i1;
import se.r0;
import we.e1;
import we.p1;
import we.q0;
import we.w1;
import we.z0;

public final class MfRAMService extends i3<t6> implements t9 {
    @Nullable

    /* renamed from: n0  reason: collision with root package name */
    private static MfRAMService f30794n0;
    @Nullable
    private Uri A;
    private AtomicInteger B;
    /* access modifiers changed from: private */
    public ArrayList<String> C;
    /* access modifiers changed from: private */
    public HashMap<Integer, List<a1>> D;
    /* access modifiers changed from: private */
    @NonNull
    public HashMap<Integer, String> E;
    @Nullable
    private le.i F;
    @Nullable
    private k0 G;
    @Nullable
    private le.g H;
    @Nullable
    private j0 I;
    @Nullable
    private m8 K;
    private c0 L;
    private boolean O;
    private int P;
    /* access modifiers changed from: private */
    public boolean Q;
    /* access modifiers changed from: private */
    public boolean R;
    private boolean S;
    /* access modifiers changed from: private */
    public boolean T;
    /* access modifiers changed from: private */
    public long X;
    /* access modifiers changed from: private */
    @NonNull
    public PYROddsFormat Y;
    /* access modifiers changed from: private */
    public boolean Z;
    @NonNull

    /* renamed from: a0  reason: collision with root package name */
    private String f30795a0;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final Authentication.Listener f30796c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final Regulator.Listener f30797d;
    /* access modifiers changed from: private */
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final i5 f30798e;

    /* renamed from: f  reason: collision with root package name */
    private final MfPreferencesDelegate f30799f = new a();
    /* access modifiers changed from: private */
    @NonNull

    /* renamed from: f0  reason: collision with root package name */
    public Boolean f30800f0;

    /* renamed from: g  reason: collision with root package name */
    private boolean f30801g;

    /* renamed from: g0  reason: collision with root package name */
    private boolean f30802g0;

    /* renamed from: h  reason: collision with root package name */
    private boolean f30803h;

    /* renamed from: h0  reason: collision with root package name */
    private boolean f30804h0;

    /* renamed from: i  reason: collision with root package name */
    private boolean f30805i;

    /* renamed from: i0  reason: collision with root package name */
    private boolean f30806i0;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    public String f30807j;
    @NonNull

    /* renamed from: j0  reason: collision with root package name */
    private String f30808j0;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    private Settings f30809k;
    @Nullable

    /* renamed from: k0  reason: collision with root package name */
    private le.i f30810k0;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private MfPokerSettingsDelegate f30811l;
    /* access modifiers changed from: private */

    /* renamed from: l0  reason: collision with root package name */
    public boolean f30812l0;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    public String f30813m;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: m0  reason: collision with root package name */
    public q9 f30814m0;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    private MfConfigServiceDelegate f30815n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    private MfAuthorizationServiceDelegate f30816o;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    public UserInfo f30817p;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    public String f30818q;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    public PYRLimitedLoginMode f30819r;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    public PYRLimitedLoginMode f30820s;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    public LastLoginInfo f30821t;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    public PYRStarsRewardStatus f30822u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public long f30823v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public int f30824w;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public long f30825x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public long f30826y;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: z  reason: collision with root package name */
    public Long f30827z;

    class a extends MfPreferencesDelegate {

        /* renamed from: com.pokerstars.mf.MfRAMService$a$a  reason: collision with other inner class name */
        class C0477a extends i3<t6>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f30890b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0477a(String str) {
                super();
                this.f30890b = str;
            }

            /* renamed from: b */
            public void a(@NonNull t6 t6Var) {
                t6Var.O(f4.l().i(this.f30890b));
            }
        }

        class b extends i3<t6>.a {
            b() {
                super();
            }

            /* renamed from: b */
            public void a(@NonNull t6 t6Var) {
                t6Var.K();
            }
        }

        a() {
        }

        public void c(@NonNull String str) {
            str.hashCode();
            char c10 = 65535;
            switch (str.hashCode()) {
                case -1595053464:
                    if (str.equals("mfprefs_participate_on")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -654746643:
                    if (str.equals("mfprefs_details_visible")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 542472173:
                    if (str.equals("mfprefs_is_german_player")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 1864222415:
                    if (str.equals("mfprefs_casino_shown")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 1906903775:
                    if (str.equals("mfprefs_odds_visible")) {
                        c10 = 4;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    break;
                case 1:
                    MfRAMService.this.b(new C0477a(str));
                    break;
                case 2:
                    if (!MfRAMService.this.B3()) {
                        MfRAMService.this.b1();
                        return;
                    }
                    return;
                case 3:
                    jf.l.j0().h0();
                    return;
                case 4:
                    MfLobbyService.n1().P();
                    return;
                default:
                    return;
            }
            MfLobbyService.n1().P();
            MfRAMService.this.b(new b());
        }
    }

    class a0 extends i3<t6>.a {
        a0() {
            super();
        }

        /* renamed from: b */
        public void a(@NonNull t6 t6Var) {
            t6Var.B();
        }
    }

    class b implements retrofit2.d<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f30894a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JsonObject f30895b;

        b(a1 a1Var, JsonObject jsonObject) {
            this.f30894a = a1Var;
            this.f30895b = jsonObject;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String c(Throwable th2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Mf - UGC - casinoLogin: ");
            sb2.append(th2 != null ? th2.getMessage() : "");
            return sb2.toString();
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String d(JsonObject jsonObject) {
            return "Mf - UGC - casinoLogin: " + jsonObject;
        }

        public void onFailure(retrofit2.b<JsonObject> bVar, Throwable th2) {
            a3.f30956a.i(this, f.UGC, new x5(th2));
            a1 a1Var = this.f30894a;
            if (a1Var != null) {
                a1Var.a((Object) null, (Object) null, new Error(-2, th2.getMessage()));
            }
        }

        public void onResponse(retrofit2.b<JsonObject> bVar, retrofit2.u<JsonObject> uVar) {
            JsonObject a10 = uVar.a();
            a3.f30956a.t(this, f.UGC, new w5(a10));
            a1 a1Var = this.f30894a;
            if (a1Var != null) {
                a1Var.a(this.f30895b, a10, (Error) null);
            }
        }
    }

    class b0 extends i3<t6>.a {
        b0() {
            super();
        }

        /* renamed from: b */
        public void a(@NonNull t6 t6Var) {
            t6Var.A();
        }
    }

    class c implements retrofit2.d<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f30898a;

        c(a1 a1Var) {
            this.f30898a = a1Var;
        }

        public void onFailure(@NonNull retrofit2.b<JsonObject> bVar, @NonNull Throwable th2) {
            a1 a1Var = this.f30898a;
            if (a1Var != null) {
                a1Var.a((Object) null, (Object) null, new Error(-1, ""));
            }
        }

        public void onResponse(@NonNull retrofit2.b<JsonObject> bVar, @NonNull retrofit2.u<JsonObject> uVar) {
            JsonObject a10 = uVar.a();
            a1 a1Var = this.f30898a;
            if (a1Var != null) {
                a1Var.a((Object) null, a10, (Error) null);
            }
        }
    }

    public enum c0 {
        SHOW_ALL,
        BLOCK_POP_UP,
        BLOCK_POP_UP_AND_CHAT
    }

    class d implements retrofit2.d<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f30900a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JsonObject f30901b;

        d(a1 a1Var, JsonObject jsonObject) {
            this.f30900a = a1Var;
            this.f30901b = jsonObject;
        }

        public void onFailure(@NonNull retrofit2.b<JsonObject> bVar, @NonNull Throwable th2) {
            a1 a1Var = this.f30900a;
            if (a1Var != null) {
                a1Var.a((Object) null, (Object) null, new Error(-3, th2.getMessage()));
            }
        }

        public void onResponse(@NonNull retrofit2.b<JsonObject> bVar, @NonNull retrofit2.u<JsonObject> uVar) {
            JsonObject a10 = uVar.a();
            a1 a1Var = this.f30900a;
            if (a1Var != null) {
                a1Var.a(this.f30901b, a10, (Error) null);
            }
        }
    }

    class e extends Regulator.Listener {
        e() {
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String c() {
            return "MPSR - onPanicSelfExcludeError";
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String d() {
            return "MPSR - onPanicSelfExcluded";
        }

        public void onPanicSelfExcludeError(@NonNull Error error) {
            a3.f30956a.I(this, new z5());
            String errStr = error.getErrStr();
            if (!TextUtils.isEmpty(errStr)) {
                we.h.g(errStr, (Fragment) null, true);
            }
        }

        public void onPanicSelfExcluded(long j10, PYRPanicSelfExcludeStatus pYRPanicSelfExcludeStatus) {
            a3.f30956a.I(this, new y5());
            uf.e.f40058a.m(pYRPanicSelfExcludeStatus);
        }

        public void onRequestReinstateAccount(long j10) {
            if (b2.i("withReinstateAccountFlow", false) && MfRAMService.this.f30798e != null) {
                MfRAMService.this.f30798e.d1((Error) null);
            }
        }

        public void onRequestReinstateAccountError(@NonNull Error error) {
            if (b2.i("withReinstateAccountFlow", false) && MfRAMService.this.f30798e != null) {
                MfRAMService.this.f30798e.d1(error);
            }
        }
    }

    class f extends i3<t6>.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f30904b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(String str) {
            super();
            this.f30904b = str;
        }

        /* renamed from: b */
        public void a(@NonNull t6 t6Var) {
            t6Var.H(this.f30904b);
        }
    }

    class g extends i3<t6>.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f30906b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(String str) {
            super();
            this.f30906b = str;
        }

        /* renamed from: b */
        public void a(@NonNull t6 t6Var) {
            t6Var.D(this.f30906b);
        }
    }

    class h extends i3<t6>.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f30908b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(String str) {
            super();
            this.f30908b = str;
        }

        /* renamed from: b */
        public void a(@NonNull t6 t6Var) {
            t6Var.W(this.f30908b);
        }
    }

    class i extends i3<t6>.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f30910b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(String str) {
            super();
            this.f30910b = str;
        }

        /* renamed from: b */
        public void a(@NonNull t6 t6Var) {
            t6Var.H(this.f30910b);
        }
    }

    class j extends i3<t6>.a {
        j() {
            super();
        }

        /* renamed from: b */
        public void a(@NonNull t6 t6Var) {
            t6Var.I();
        }
    }

    class k extends i3<t6>.a {
        k() {
            super();
        }

        /* renamed from: b */
        public void a(@NonNull t6 t6Var) {
            t6Var.Q();
        }
    }

    class l extends i3<t6>.a {
        l() {
            super();
        }

        /* renamed from: b */
        public void a(@NonNull t6 t6Var) {
            t6Var.e();
        }
    }

    class m extends i3<t6>.a {
        m() {
            super();
        }

        /* renamed from: b */
        public void a(@NonNull t6 t6Var) {
            t6Var.d();
        }
    }

    class n extends i3<t6>.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f30916b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(int i10) {
            super();
            this.f30916b = i10;
        }

        /* renamed from: b */
        public void a(@NonNull t6 t6Var) {
            t6Var.U(this.f30916b);
        }
    }

    class o extends i3<t6>.a {
        o() {
            super();
        }

        /* renamed from: b */
        public void a(@NonNull t6 t6Var) {
            t6Var.Y();
        }
    }

    class p extends i3<t6>.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long f30919b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        p(long j10) {
            super();
            this.f30919b = j10;
        }

        /* renamed from: b */
        public void a(@NonNull t6 t6Var) {
            t6Var.X(this.f30919b);
        }
    }

    class q extends i3<t6>.a {
        q() {
            super();
        }

        /* renamed from: b */
        public void a(@NonNull t6 t6Var) {
            t6Var.C();
        }
    }

    class r extends i3<t6>.a {
        r() {
            super();
        }

        /* renamed from: b */
        public void a(@NonNull t6 t6Var) {
            t6Var.w();
        }
    }

    class s extends i3<t6>.a {
        s() {
            super();
        }

        /* renamed from: b */
        public void a(@NonNull t6 t6Var) {
            t6Var.E();
        }
    }

    static /* synthetic */ class t {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f30924a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f30925b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f30926c;

        /* renamed from: d  reason: collision with root package name */
        static final /* synthetic */ int[] f30927d;

        /* renamed from: e  reason: collision with root package name */
        static final /* synthetic */ int[] f30928e;

        /* renamed from: f  reason: collision with root package name */
        static final /* synthetic */ int[] f30929f;

        /* renamed from: g  reason: collision with root package name */
        static final /* synthetic */ int[] f30930g;

        /* renamed from: h  reason: collision with root package name */
        static final /* synthetic */ int[] f30931h;

        /* JADX WARNING: Can't wrap try/catch for region: R(54:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|20|21|23|24|(2:25|26)|27|29|30|31|32|33|34|35|37|38|39|40|41|42|43|45|46|47|48|49|51|52|53|54|55|56|(2:57|58)|59|61|62|63|64|65|66|67|68|70) */
        /* JADX WARNING: Can't wrap try/catch for region: R(56:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|23|24|25|26|27|29|30|31|32|33|34|35|37|38|39|40|41|42|43|45|46|47|48|49|51|52|53|54|55|56|(2:57|58)|59|61|62|63|64|65|66|67|68|70) */
        /* JADX WARNING: Can't wrap try/catch for region: R(58:0|(2:1|2)|3|5|6|7|9|10|11|(2:13|14)|15|17|18|19|20|21|23|24|25|26|27|29|30|31|32|33|34|35|37|38|39|40|41|42|43|45|46|47|48|49|51|52|53|54|55|56|57|58|59|61|62|63|64|65|66|67|68|70) */
        /* JADX WARNING: Can't wrap try/catch for region: R(59:0|1|2|3|5|6|7|9|10|11|(2:13|14)|15|17|18|19|20|21|23|24|25|26|27|29|30|31|32|33|34|35|37|38|39|40|41|42|43|45|46|47|48|49|51|52|53|54|55|56|57|58|59|61|62|63|64|65|66|67|68|70) */
        /* JADX WARNING: Can't wrap try/catch for region: R(60:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|20|21|23|24|25|26|27|29|30|31|32|33|34|35|37|38|39|40|41|42|43|45|46|47|48|49|51|52|53|54|55|56|57|58|59|61|62|63|64|65|66|67|68|70) */
        /* JADX WARNING: Code restructure failed: missing block: B:71:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x005f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x007a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x009f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x00a9 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x00c4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x00df */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x00e9 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:57:0x00f3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:63:0x010e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:65:0x0118 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:67:0x0122 */
        static {
            /*
                com.pokerstars.mpsrv.PYRLimitedLoginMode[] r0 = com.pokerstars.mpsrv.PYRLimitedLoginMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f30931h = r0
                r1 = 1
                com.pokerstars.mpsrv.PYRLimitedLoginMode r2 = com.pokerstars.mpsrv.PYRLimitedLoginMode.PYRLLM_LoggedOut     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f30931h     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpsrv.PYRLimitedLoginMode r3 = com.pokerstars.mpsrv.PYRLimitedLoginMode.PYRLLM_Normal     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f30931h     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.pokerstars.mpsrv.PYRLimitedLoginMode r4 = com.pokerstars.mpsrv.PYRLimitedLoginMode.PYRLLM_LimitedSMS     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f30931h     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.pokerstars.mpsrv.PYRLimitedLoginMode r5 = com.pokerstars.mpsrv.PYRLimitedLoginMode.PYRLLM_LimitedEula     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                com.pokerstars.mpsrv.PYRAMLNudgeStatus[] r4 = com.pokerstars.mpsrv.PYRAMLNudgeStatus.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f30930g = r4
                com.pokerstars.mpsrv.PYRAMLNudgeStatus r5 = com.pokerstars.mpsrv.PYRAMLNudgeStatus.PYRA_VisibleSuspended     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                int[] r4 = f30930g     // Catch:{ NoSuchFieldError -> 0x004e }
                com.pokerstars.mpsrv.PYRAMLNudgeStatus r5 = com.pokerstars.mpsrv.PYRAMLNudgeStatus.PYRA_VisibleThresholdReached     // Catch:{ NoSuchFieldError -> 0x004e }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r4[r5] = r0     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                com.pokerstars.mpsrv.PYRLicense[] r4 = com.pokerstars.mpsrv.PYRLicense.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f30929f = r4
                com.pokerstars.mpsrv.PYRLicense r5 = com.pokerstars.mpsrv.PYRLicense.PYRL_COM     // Catch:{ NoSuchFieldError -> 0x005f }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x005f }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x005f }
            L_0x005f:
                int[] r4 = f30929f     // Catch:{ NoSuchFieldError -> 0x0069 }
                com.pokerstars.mpsrv.PYRLicense r5 = com.pokerstars.mpsrv.PYRLicense.PYRL_EU     // Catch:{ NoSuchFieldError -> 0x0069 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0069 }
                r4[r5] = r0     // Catch:{ NoSuchFieldError -> 0x0069 }
            L_0x0069:
                com.pokerstars.mpsrv.PYRClientType[] r4 = com.pokerstars.mpsrv.PYRClientType.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f30928e = r4
                com.pokerstars.mpsrv.PYRClientType r5 = com.pokerstars.mpsrv.PYRClientType.PYRC_Sportsbook     // Catch:{ NoSuchFieldError -> 0x007a }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x007a }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x007a }
            L_0x007a:
                int[] r4 = f30928e     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.pokerstars.mpsrv.PYRClientType r5 = com.pokerstars.mpsrv.PYRClientType.PYRC_Casino     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r4[r5] = r0     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r4 = f30928e     // Catch:{ NoSuchFieldError -> 0x008e }
                com.pokerstars.mpsrv.PYRClientType r5 = com.pokerstars.mpsrv.PYRClientType.PYRC_Poker     // Catch:{ NoSuchFieldError -> 0x008e }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x008e }
                r4[r5] = r2     // Catch:{ NoSuchFieldError -> 0x008e }
            L_0x008e:
                com.pokerstars.mf.MfRAMService$c0[] r4 = com.pokerstars.mf.MfRAMService.c0.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f30927d = r4
                com.pokerstars.mf.MfRAMService$c0 r5 = com.pokerstars.mf.MfRAMService.c0.SHOW_ALL     // Catch:{ NoSuchFieldError -> 0x009f }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x009f }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x009f }
            L_0x009f:
                int[] r4 = f30927d     // Catch:{ NoSuchFieldError -> 0x00a9 }
                com.pokerstars.mf.MfRAMService$c0 r5 = com.pokerstars.mf.MfRAMService.c0.BLOCK_POP_UP     // Catch:{ NoSuchFieldError -> 0x00a9 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a9 }
                r4[r5] = r0     // Catch:{ NoSuchFieldError -> 0x00a9 }
            L_0x00a9:
                int[] r4 = f30927d     // Catch:{ NoSuchFieldError -> 0x00b3 }
                com.pokerstars.mf.MfRAMService$c0 r5 = com.pokerstars.mf.MfRAMService.c0.BLOCK_POP_UP_AND_CHAT     // Catch:{ NoSuchFieldError -> 0x00b3 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b3 }
                r4[r5] = r2     // Catch:{ NoSuchFieldError -> 0x00b3 }
            L_0x00b3:
                com.pokerstars.mppoker.PKRTimeBankTriggerOption[] r4 = com.pokerstars.mppoker.PKRTimeBankTriggerOption.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f30926c = r4
                com.pokerstars.mppoker.PKRTimeBankTriggerOption r5 = com.pokerstars.mppoker.PKRTimeBankTriggerOption.PKRTBT_Never     // Catch:{ NoSuchFieldError -> 0x00c4 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c4 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x00c4 }
            L_0x00c4:
                int[] r4 = f30926c     // Catch:{ NoSuchFieldError -> 0x00ce }
                com.pokerstars.mppoker.PKRTimeBankTriggerOption r5 = com.pokerstars.mppoker.PKRTimeBankTriggerOption.PKRTBT_Always     // Catch:{ NoSuchFieldError -> 0x00ce }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x00ce }
                r4[r5] = r0     // Catch:{ NoSuchFieldError -> 0x00ce }
            L_0x00ce:
                com.pokerstars.mppoker.PKRRunItTwice[] r4 = com.pokerstars.mppoker.PKRRunItTwice.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f30925b = r4
                com.pokerstars.mppoker.PKRRunItTwice r5 = com.pokerstars.mppoker.PKRRunItTwice.PKRRIT_Never     // Catch:{ NoSuchFieldError -> 0x00df }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x00df }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x00df }
            L_0x00df:
                int[] r4 = f30925b     // Catch:{ NoSuchFieldError -> 0x00e9 }
                com.pokerstars.mppoker.PKRRunItTwice r5 = com.pokerstars.mppoker.PKRRunItTwice.PKRRIT_ByTableOn     // Catch:{ NoSuchFieldError -> 0x00e9 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e9 }
                r4[r5] = r0     // Catch:{ NoSuchFieldError -> 0x00e9 }
            L_0x00e9:
                int[] r4 = f30925b     // Catch:{ NoSuchFieldError -> 0x00f3 }
                com.pokerstars.mppoker.PKRRunItTwice r5 = com.pokerstars.mppoker.PKRRunItTwice.PKRRIT_ByTableOff     // Catch:{ NoSuchFieldError -> 0x00f3 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f3 }
                r4[r5] = r2     // Catch:{ NoSuchFieldError -> 0x00f3 }
            L_0x00f3:
                int[] r4 = f30925b     // Catch:{ NoSuchFieldError -> 0x00fd }
                com.pokerstars.mppoker.PKRRunItTwice r5 = com.pokerstars.mppoker.PKRRunItTwice.PKRRIT_Always     // Catch:{ NoSuchFieldError -> 0x00fd }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fd }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x00fd }
            L_0x00fd:
                com.pokerstars.mpsrv.PYROddsFormat[] r4 = com.pokerstars.mpsrv.PYROddsFormat.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f30924a = r4
                com.pokerstars.mpsrv.PYROddsFormat r5 = com.pokerstars.mpsrv.PYROddsFormat.PYRODF_Unknown     // Catch:{ NoSuchFieldError -> 0x010e }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x010e }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x010e }
            L_0x010e:
                int[] r1 = f30924a     // Catch:{ NoSuchFieldError -> 0x0118 }
                com.pokerstars.mpsrv.PYROddsFormat r4 = com.pokerstars.mpsrv.PYROddsFormat.PYRODF_Decimal     // Catch:{ NoSuchFieldError -> 0x0118 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0118 }
                r1[r4] = r0     // Catch:{ NoSuchFieldError -> 0x0118 }
            L_0x0118:
                int[] r0 = f30924a     // Catch:{ NoSuchFieldError -> 0x0122 }
                com.pokerstars.mpsrv.PYROddsFormat r1 = com.pokerstars.mpsrv.PYROddsFormat.PYRODF_Fractional     // Catch:{ NoSuchFieldError -> 0x0122 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0122 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0122 }
            L_0x0122:
                int[] r0 = f30924a     // Catch:{ NoSuchFieldError -> 0x012c }
                com.pokerstars.mpsrv.PYROddsFormat r1 = com.pokerstars.mpsrv.PYROddsFormat.PYRODF_American     // Catch:{ NoSuchFieldError -> 0x012c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x012c }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x012c }
            L_0x012c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.MfRAMService.t.<clinit>():void");
        }
    }

    class u extends MfPokerSettingsDelegate {
        u() {
        }

        public void d(boolean z10) {
            MfLobbyService.n1().P();
            vf.q.f40310c.Z();
        }
    }

    class v extends i3<t6>.a {
        v() {
            super();
        }

        /* renamed from: b */
        public void a(@NonNull t6 t6Var) {
            t6Var.z();
        }
    }

    class w extends MfAuthorizationServiceDelegate {
        w() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e() {
            MfRAMService.this.A6();
        }

        public void c() {
            if (MfRAMService.this.Y2() && MfRAMService.this.B3()) {
                f0.M.postDelayed(new q6(this), 2500);
                u6.b(true);
            }
            MfRAMService.this.b1();
        }
    }

    class x extends MfConfigServiceDelegate {
        x() {
        }

        public void e() {
            MfRAMService.this.a6();
        }

        public void g() {
            MfRAMService.this.f30824w = 1;
            MfRAMService.this.e6();
        }
    }

    class y extends i3<t6>.a {
        y() {
            super();
        }

        /* renamed from: b */
        public void a(@NonNull t6 t6Var) {
            t6Var.p();
        }
    }

    class z extends i3<t6>.a {
        z() {
            super();
        }

        /* renamed from: b */
        public void a(@NonNull t6 t6Var) {
            t6Var.n();
        }
    }

    private MfRAMService() {
        boolean z10 = false;
        this.f30801g = false;
        this.f30803h = false;
        this.f30805i = false;
        this.f30807j = null;
        this.f30824w = 0;
        this.B = new AtomicInteger(0);
        this.C = new ArrayList<>();
        this.D = new HashMap<>();
        this.E = new HashMap<>();
        this.L = c0.SHOW_ALL;
        this.O = false;
        this.P = 0;
        this.R = false;
        this.S = a7();
        this.X = 0;
        this.Y = PYROddsFormat.PYRODF_Decimal;
        this.Z = false;
        this.f30795a0 = "";
        this.f30800f0 = Boolean.FALSE;
        this.f30802g0 = false;
        this.f30804h0 = false;
        this.f30806i0 = false;
        this.f30808j0 = "";
        this.f30812l0 = false;
        this.f30811l = new u();
        if (!(PYREnvironment.PYRE_PR == g.x(w.p()) ? true : z10) || g.w()) {
            f0.N1("WARNING - DO NOT DISTRIBUTE\nNOT A PRODUCTION BUILD", 1);
        }
        this.f30809k = O2(f4.l().h());
        PlatformApplication.getInstance().startPlatform(this.f30809k);
        F5(this.f30809k);
        this.f30815n = I5();
        this.f30816o = H5();
        this.f30796c = G5();
        this.f30797d = J5();
        this.f30798e = new i5();
        this.T = p3();
        c8.f31045a.b(this);
    }

    @NonNull
    private String A2(@NonNull tf.q qVar, @NonNull String str) {
        String o10 = qVar.o();
        o10.hashCode();
        char c10 = 65535;
        switch (o10.hashCode()) {
            case 3152:
                if (o10.equals("br")) {
                    c10 = 0;
                    break;
                }
                break;
            case 3248:
                if (o10.equals("eu")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3512287:
                if (o10.equals("ruso")) {
                    c10 = 2;
                    break;
                }
                break;
            case 3599546:
                if (o10.equals("usmi")) {
                    c10 = 3;
                    break;
                }
                break;
            case 3599578:
                if (o10.equals("usnj")) {
                    c10 = 4;
                    break;
                }
                break;
            case 3599631:
                if (o10.equals("uspa")) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 2:
                return "com";
            case 1:
                if (!str.equalsIgnoreCase("gr")) {
                    return o10;
                }
                return o10 + "_gr";
            case 3:
                return "mi";
            case 4:
                return "nj";
            case 5:
                return "pa";
            default:
                return o10;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A5(Object obj, Object obj2, Error error) {
        JsonObject jsonObject;
        String str;
        if (obj2 instanceof JsonObject) {
            jsonObject = (JsonObject) obj2;
        } else {
            jsonObject = null;
        }
        if (error == null) {
            str = "";
        } else {
            str = error.getMessage();
        }
        if (error == null) {
            L6(r0.c0(jsonObject));
        } else {
            a3.f30956a.I(this, new l5(str));
        }
    }

    /* access modifiers changed from: private */
    public void A6() {
        we.h.g(z2.n("TEMP_TXTMOB_MIGRATION_MESSAGE"), (Fragment) null, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B5(String str, Object obj, Object obj2, Error error) {
        boolean z10;
        if (obj2 != null && g9.o(error, obj2)) {
            f4.l().C(str, (String) obj2);
        }
        if (this.B.decrementAndGet() == 0) {
            b(new v());
        }
        if (this.B.get() >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        we.j.f(z10);
    }

    @NonNull
    private String C2(@NonNull tf.q qVar, @NonNull String str) {
        String o10 = qVar.o();
        o10.hashCode();
        char c10 = 65535;
        switch (o10.hashCode()) {
            case 3152:
                if (o10.equals("br")) {
                    c10 = 0;
                    break;
                }
                break;
            case 3248:
                if (o10.equals("eu")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3512287:
                if (o10.equals("ruso")) {
                    c10 = 2;
                    break;
                }
                break;
            case 3599546:
                if (o10.equals("usmi")) {
                    c10 = 3;
                    break;
                }
                break;
            case 3599578:
                if (o10.equals("usnj")) {
                    c10 = 4;
                    break;
                }
                break;
            case 3599631:
                if (o10.equals("uspa")) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 2:
                return "com";
            case 1:
                if (!str.equalsIgnoreCase("gr")) {
                    return o10;
                }
                return o10 + "_gr";
            case 3:
                return "mi";
            case 4:
                return "nj";
            case 5:
                return "pa";
            default:
                return o10;
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String C5() {
        return "Mf - Requested to set the OddsFormat to unknown value";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String D5(le.i iVar) {
        return "RAMS - set new selectedCountry: " + iVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E5(a1 a1Var, Object obj, Object obj2, Error error) {
        if (error == null) {
            JsonObject G2 = w1.G((String) obj2);
            if (B3()) {
                r0.f0().t(r0.d0(G2, 0, (String) null)).enqueue(new d(a1Var, G2));
            } else if (a1Var != null) {
                a1Var.a((Object) null, (Object) null, new Error(-2, "Unexpected error (not logged in)"));
            }
        } else if (a1Var != null) {
            a1Var.a((Object) null, obj2, error);
        }
    }

    private void F5(Settings settings) {
        a3 a3Var = a3.f30956a;
        a3Var.I(this, new r5(this));
        f fVar = f.STARTUP;
        a3Var.H(this, fVar, new r4(settings));
        a3Var.H(this, fVar, new y4(settings));
        a3Var.H(this, fVar, new z4(settings));
        a3Var.H(this, fVar, new a5(settings));
        a3Var.H(this, fVar, new b5(settings));
        a3Var.H(this, fVar, new c5(settings));
        a3Var.H(this, fVar, new d5(settings));
        a3Var.H(this, fVar, new e5(settings));
        a3Var.H(this, fVar, new f5());
        a3Var.H(this, fVar, new s5(settings));
        a3Var.H(this, fVar, new t5(settings));
        a3Var.H(this, fVar, new u5(settings));
        a3Var.H(this, fVar, new v5(settings));
        a3Var.H(this, fVar, new l4(settings));
        gf.p p10 = ff.a.c().p();
        if (p10 != null) {
            if (a3.f30957b) {
                a3Var.H(this, fVar, new m4(p10));
                a3Var.H(this, fVar, new n4(p10));
                a3Var.H(this, fVar, new o4(p10));
                a3Var.H(this, fVar, new p4(p10));
                a3Var.H(this, fVar, new q4(p10));
            }
            a3Var.H(this, fVar, new s4(p10));
        }
        a3Var.H(this, fVar, new t4());
        for (String u4Var : f0.y0().getResources().getStringArray(h1.update_urls)) {
            a3.f30956a.H(this, f.STARTUP, new u4(u4Var));
        }
        a3 a3Var2 = a3.f30956a;
        f fVar2 = f.STARTUP;
        a3Var2.H(this, fVar2, new w4());
        a3Var2.H(this, fVar2, new x4());
    }

    private Authentication.Listener G5() {
        return new Authentication.Listener() {

            /* renamed from: a  reason: collision with root package name */
            private boolean f30828a;

            /* renamed from: com.pokerstars.mf.MfRAMService$15$a */
            class a extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ Error f30830b;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                a(Error error) {
                    super();
                    this.f30830b = error;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.b0(this.f30830b, PYRLoginAction.PYRLA_None, "");
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$a0 */
            class a0 extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ long f30832b;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                a0(long j10) {
                    super();
                    this.f30832b = j10;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.l(this.f30832b);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$b */
            class b extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ long f30834b;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                b(long j10) {
                    super();
                    this.f30834b = j10;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.F(this.f30834b);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$b0 */
            class b0 extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ Error f30836b;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                b0(Error error) {
                    super();
                    this.f30836b = error;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.m(this.f30836b);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$c */
            class c extends i3<t6>.a {
                c() {
                    super();
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.q();
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$c0 */
            class c0 extends i3<t6>.a {
                c0() {
                    super();
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.J();
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$d */
            class d extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ Error f30840b;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                d(Error error) {
                    super();
                    this.f30840b = error;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.r(this.f30840b);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$d0 */
            class d0 extends o8.a {
                d0() {
                }

                public void a(int i10, boolean z10) {
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$e */
            class e extends i3<t6>.a {
                e() {
                    super();
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.u();
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$e0 */
            class e0 extends i3<t6>.a {
                e0() {
                    super();
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.Z();
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$f */
            class f extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ Error f30845b;

                /* renamed from: c  reason: collision with root package name */
                final /* synthetic */ VectorString f30846c;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                f(Error error, VectorString vectorString) {
                    super();
                    this.f30845b = error;
                    this.f30846c = vectorString;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.v(this.f30845b, this.f30846c);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$f0 */
            class f0 extends i3<t6>.a {
                f0() {
                    super();
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.P();
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$g */
            class g extends i3<t6>.a {
                g() {
                    super();
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.s();
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$g0 */
            class g0 extends i3<t6>.a {
                g0() {
                    super();
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.L(MfRAMService.this.Z);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$h */
            class h extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ Error f30851b;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                h(Error error) {
                    super();
                    this.f30851b = error;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.t(this.f30851b);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$h0 */
            class h0 extends i3<t6>.a {
                h0() {
                    super();
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.o();
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$i */
            class i extends i3<t6>.a {
                i() {
                    super();
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.x(this);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$i0 */
            class i0 extends i3<t6>.a {
                i0() {
                    super();
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.G();
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$j */
            class j extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ Error f30856b;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                j(Error error) {
                    super();
                    this.f30856b = error;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.y(this.f30856b);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$k */
            class k extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ Error f30858b;

                /* renamed from: c  reason: collision with root package name */
                final /* synthetic */ PYRLoginAction f30859c;

                /* renamed from: d  reason: collision with root package name */
                final /* synthetic */ String f30860d;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                k(Error error, PYRLoginAction pYRLoginAction, String str) {
                    super();
                    this.f30858b = error;
                    this.f30859c = pYRLoginAction;
                    this.f30860d = str;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.b0(this.f30858b, this.f30859c, this.f30860d);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$l */
            class l extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ StarsRewardInfo f30862b;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                l(StarsRewardInfo starsRewardInfo) {
                    super();
                    this.f30862b = starsRewardInfo;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.V(this.f30862b);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$m */
            class m extends i3<t6>.a {
                m() {
                    super();
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.R();
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$n */
            class n extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ RevalidationOptions f30865b;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                n(RevalidationOptions revalidationOptions) {
                    super();
                    this.f30865b = revalidationOptions;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.T(this.f30865b);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$o */
            class o extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ Error f30867b;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                o(Error error) {
                    super();
                    this.f30867b = error;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.S(this.f30867b);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$p */
            class p extends i3<t6>.a {
                p() {
                    super();
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.a0();
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$q */
            class q extends o8.a {
                q() {
                }

                /* access modifiers changed from: private */
                public static /* synthetic */ String c(int i10, boolean z10) {
                    return "UniClient phase " + i10 + " error: " + z10;
                }

                public void a(int i10, boolean z10) {
                    a3.f30956a.u(this, new p6(i10, z10));
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$r */
            class r extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ long f30871b;

                /* renamed from: c  reason: collision with root package name */
                final /* synthetic */ long f30872c;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                r(long j10, long j11) {
                    super();
                    this.f30871b = j10;
                    this.f30872c = j11;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.N(this.f30871b, this.f30872c);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$s */
            class s extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ Error f30874b;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                s(Error error) {
                    super();
                    this.f30874b = error;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.M(this.f30874b);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$t */
            class t extends i3<t6>.a {
                t() {
                    super();
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.h();
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$u */
            class u extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ Error f30877b;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                u(Error error) {
                    super();
                    this.f30877b = error;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.i(this.f30877b);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$v */
            class v extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ String f30879b;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                v(String str) {
                    super();
                    this.f30879b = str;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.c0(this.f30879b);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$w */
            class w extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ long f30881b;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                w(long j10) {
                    super();
                    this.f30881b = j10;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.f(this.f30881b);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$x */
            class x extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ Error f30883b;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                x(Error error) {
                    super();
                    this.f30883b = error;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.g(this.f30883b);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$y */
            class y extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ long f30885b;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                y(long j10) {
                    super();
                    this.f30885b = j10;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.j(this.f30885b);
                }
            }

            /* renamed from: com.pokerstars.mf.MfRAMService$15$z */
            class z extends i3<t6>.a {

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ Error f30887b;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                z(Error error) {
                    super();
                    this.f30887b = error;
                }

                /* renamed from: b */
                public void a(@NonNull t6 t6Var) {
                    t6Var.k(this.f30887b);
                }
            }

            /* access modifiers changed from: private */
            public /* synthetic */ void A() {
                MfRAMService.this.b(new g0());
            }

            /* access modifiers changed from: private */
            public static /* synthetic */ void B(Object obj, Object obj2, Error error) {
            }

            /* access modifiers changed from: private */
            public /* synthetic */ void C() {
                MfRAMService.this.b(new f0());
            }

            /* access modifiers changed from: private */
            public static /* synthetic */ String E(String str) {
                return "onWebTokenUpdated: IDP " + str;
            }

            private void F() {
                z0.e(MfRAMService.this.f30807j, ld.f0.A0().getAppName(), (Fragment) null, "sn.license-mismatch");
            }

            private void _notifyCookieListeners(PYRWebTokenType pYRWebTokenType, @Nullable String str, @Nullable Error error) {
                int ordinal = pYRWebTokenType.ordinal();
                List<a1> list = (List) MfRAMService.this.D.get(Integer.valueOf(ordinal));
                MfRAMService.this.E.put(Integer.valueOf(ordinal), str);
                if (list != null && list.size() > 0) {
                    MfRAMService.this.D.put(Integer.valueOf(ordinal), new ArrayList());
                    for (a1 a1Var : list) {
                        if (we.j.e(a1Var)) {
                            a1Var.a((Object) null, str, error);
                        }
                    }
                }
            }

            private void p() {
                if (k1.KEEP_COOKIES.off()) {
                    CookieManager.getInstance().removeAllCookies((ValueCallback) null);
                } else {
                    MfStarsCRM.o().n(MfRAMService.this.H1().getHost());
                }
                if (!MfRAMService.this.d3()) {
                    MfRAMService.this.E.clear();
                }
                MfRAMService.this.f30817p = null;
                MfRAMService.this.f30813m = null;
                MfRAMService.this.K6((Uri) null);
                z.f31853c.m();
                MfRAMService.this.C = new ArrayList();
            }

            /* access modifiers changed from: private */
            public /* synthetic */ void q(long j10) {
                MfRAMService.this.b(new b(j10));
                MfRAMService.this.U0();
            }

            /* access modifiers changed from: private */
            public static /* synthetic */ String s() {
                return "Perform Login after UniClient switch";
            }

            /* access modifiers changed from: private */
            public /* synthetic */ Unit t() {
                a3.f30956a.u(this, new f6());
                le.c0 H0 = ld.f0.A0().H0();
                if (H0 == null) {
                    return null;
                }
                String c10 = H0.c();
                String a10 = H0.a();
                MfRAMService mfRAMService = MfRAMService.this;
                mfRAMService.X = mfRAMService.T5(c10, a10);
                return null;
            }

            /* access modifiers changed from: private */
            public static /* synthetic */ String u() {
                return "MPSR - onLogin";
            }

            /* access modifiers changed from: private */
            public /* synthetic */ void v(long j10, String str, Object obj, Object obj2, Error error) {
                MfRAMService.this.g1(j10, str);
            }

            /* access modifiers changed from: private */
            public static /* synthetic */ String w() {
                return "MPSR - onLogout";
            }

            /* access modifiers changed from: private */
            public static /* synthetic */ void x(Object obj, Object obj2, Error error) {
            }

            /* access modifiers changed from: private */
            public static /* synthetic */ String y() {
                return "Uniclient - Forcing back PYRL_CAON after logout received";
            }

            /* access modifiers changed from: private */
            public /* synthetic */ void z(StarsRewardInfo starsRewardInfo) {
                MfRAMService.this.b(new l(starsRewardInfo));
                MfRAMService.this.U0();
            }

            public void onActionRequested(@NonNull ActionRequest actionRequest) {
            }

            public void onBduaError(@NonNull Error error) {
                k1.BDUA.on();
            }

            public void onBduaUpdated(long j10, @NonNull Bdua bdua) {
                if (k1.BDUA.on()) {
                    vf.d.b(bdua);
                    MfLobbyService.n1().P();
                    MfRAMService.this.b(new h0());
                }
            }

            public void onCanCreateNewAccount(long j10) {
                MfRAMService.this.b(new c());
            }

            public void onCanCreateNewAccountError(@NonNull Error error) {
                MfRAMService.this.b(new d(error));
            }

            public void onChangeCustomPin(long j10) {
                MfRAMService.this.b(new w(j10));
            }

            public void onChangeCustomPinError(@NonNull Error error) {
                MfRAMService.this.b(new x(error));
            }

            public void onChangePassword(long j10) {
                super.onChangePassword(j10);
                MfRAMService.this.b(new t());
            }

            public void onChangePasswordError(@NonNull Error error) {
                super.onChangePasswordError(error);
                MfRAMService.this.b(new u(error));
            }

            public void onChangePinState(long j10) {
                MfRAMService.this.b(new y(j10));
            }

            public void onChangePinStateError(@NonNull Error error) {
                MfRAMService.this.b(new z(error));
            }

            public void onCheckEmail(long j10) {
                MfRAMService.this.b(new g());
            }

            public void onCheckEmailError(@NonNull Error error) {
                MfRAMService.this.b(new h(error));
            }

            public void onCheckUserName(long j10) {
                MfRAMService.this.b(new e());
            }

            public void onCheckUserNameError(@NonNull Error error, @Nullable VectorString vectorString) {
                MfRAMService.this.b(new f(error, vectorString));
            }

            public void onCreateCustomPin(long j10) {
                MfRAMService.this.b(new a0(j10));
            }

            public void onCreateCustomPinError(@NonNull Error error) {
                MfRAMService.this.b(new b0(error));
            }

            public void onCreateNewAccount(long j10) {
                MfRAMService.this.b(new i());
                sd.c.f28159a.D("sn.registration-success", (Pair<String, ? extends Object>) null);
                sd.a.e("user", "signup", FirebaseAnalytics.Param.SUCCESS);
            }

            public void onCreateNewAccountError(@NonNull Error error) {
                MfRAMService.this.b(new j(error));
                sd.a.e("user", "signup", "failure");
            }

            public void onIceDataUpdated(long j10) {
                MfLobbyService.n1().Q(new n6(this, j10));
            }

            public void onLastLoginInfoUpdated(long j10, @NonNull LastLoginInfo lastLoginInfo) {
                MfRAMService mfRAMService = MfRAMService.this;
                if (mfRAMService.d1(mfRAMService.f30821t, lastLoginInfo)) {
                    MfRAMService mfRAMService2 = MfRAMService.this;
                    mfRAMService2.f30819r = mfRAMService2.f30820s;
                    MfRAMService mfRAMService3 = MfRAMService.this;
                    mfRAMService3.f30820s = mfRAMService3.W1();
                    if (MfRAMService.this.f30819r == null && 0 < lastLoginInfo.getEpochTime()) {
                        MfRAMService.this.f30821t = lastLoginInfo;
                    }
                    MfRAMService.this.b(new i0());
                }
            }

            public void onLicenseMismatch(@NonNull LicenseMismatchInfo licenseMismatchInfo) {
                boolean z10;
                boolean z11;
                boolean z12;
                boolean z13;
                int i10;
                String str;
                String appName = ld.f0.A0().getAppName();
                PYRLicense licenseId = licenseMismatchInfo.getLicenseId();
                PYRLicense J = tf.q.l().J();
                tf.q f10 = tf.q.f(licenseId);
                String stateCode = licenseMismatchInfo.getStateCode();
                String countryCode = licenseMismatchInfo.getCountryCode();
                tf.q qVar = tf.q.f39879u0;
                PYRLicense J2 = qVar.J();
                PYRLicense pYRLicense = PYRLicense.PYRL_CAON;
                if (J2 != pYRLicense || (!(licenseId == PYRLicense.PYRL_COM || licenseId == PYRLicense.PYRL_EU) || !stateCode.equalsIgnoreCase("on") || !countryCode.equalsIgnoreCase(OTCCPAGeolocationConstants.CA))) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                a3.f30956a.e(this, new b6(J2, z10, countryCode, stateCode));
                if (!f10.o().equals(tf.b0.F0.o()) || !l1.f().equals("SC")) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                String str2 = "PokerStars";
                if (z11) {
                    appName = str2;
                }
                String o10 = f10.o();
                if (k1.UNI_CLIENT.on() || (k1.CAON_UNI_CLIENT.on() && (J != pYRLicense || z10))) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12 || !tf.q.l().n().contains(o10)) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z13 && z12 && ((i10 = t.f30929f[licenseId.ordinal()]) == 1 || i10 == 2)) {
                    PYRLicense t12 = MfLobbyService.n1().t1(MfRAMService.this.S1(), MfRAMService.this.T1());
                    tf.q f11 = tf.q.f(t12);
                    if (f11 != null) {
                        str = f11.o();
                    } else {
                        str = "";
                    }
                    PYRLicense J3 = tf.q.l().J();
                    if (tf.q.l().n().contains(str) && t12 != J3 && (PYRLicense.PYRL_USMI == t12 || PYRLicense.PYRL_USPA == t12)) {
                        o10 = str;
                        z13 = false;
                    }
                }
                if (z13) {
                    String D1 = MfLobbyService.n1().D1(o10);
                    if (D1 != null) {
                        String k02 = f10.k0();
                        if (!p1.u(k02)) {
                            k02 = f10.o().toUpperCase(Locale.ROOT);
                        }
                        String str3 = WebComponentsConstants.EXTERNAL_PREFIX + D1;
                        String k03 = tf.q.l().k0();
                        if (k03 == null) {
                            k03 = tf.q.l().o();
                        }
                        if (f10 instanceof tf.h) {
                            k03 = k03.toUpperCase(Locale.ROOT);
                        } else {
                            str2 = appName;
                        }
                        z0.f(z2.p("TXTMOB_XpXThis_account_is_registered__ELL", k02, str3, str2, k03), str2, (Fragment) null, "sn.license-mismatch", true);
                    } else if (!j1.a(licenseMismatchInfo)) {
                        F();
                    }
                } else {
                    o8.J(o10, new q(), new c6(this));
                }
                sd.a.e("uni", "license-mismatch", String.format("%s.%s", new Object[]{qVar.o(), o10}));
            }

            public void onLimitedModeChanged() {
                MfRAMService.this.b(new p());
            }

            public void onLogin(long j10, @NonNull String str) {
                a3.f30956a.I(this, new d6());
                MfRAMService.this.f30818q = str;
                xf.d.k(false);
                this.f30828a = true;
                MfRAMService.this.M2();
                MfRAMService.this.Z5();
                MfRAMService.this.u6((le.i) null);
                MfRAMService.this.x6((j0) null);
                MfRAMService.this.f30827z = Long.valueOf(j10);
                MfLobbyService.n1().L();
                if (!k1.CANADA_FIX.on() || !MfRAMService.this.g3() || !k1.CANADA_MT_RULE.on()) {
                    MfRAMService.this.g1(j10, str);
                } else {
                    MfRAMService.this.V0(new e6(this, j10, str));
                }
                if (v1.b()) {
                    MfLobbyServiceExt.j();
                }
                if (k1.GRAPH_QL_API.on()) {
                    Authentication.requestWebToken(PYRWebTokenType.PYRT_IDP);
                    if (k1.WINNINGS_NOTIFICATION.on() && MfRAMService.this.f30814m0 == null) {
                        MfRAMService.this.f30814m0 = new q9();
                    }
                }
            }

            public void onLoginError(@NonNull Error error, @NonNull PYRLoginAction pYRLoginAction, @NonNull String str) {
                MfRAMService.this.f30807j = error.getErrStr();
                if (error.getRequestId() == MfRAMService.this.X) {
                    ld.f0.A0().K0(error, pYRLoginAction, str);
                } else {
                    MfRAMService.this.b(new k(error, pYRLoginAction, str));
                }
                sd.a.e("user", "login", "failure");
                MfRAMService.this.L2(com.pokerstars.casinog.analytics.reporting.b.Login, false);
            }

            public void onLogout(long j10) {
                boolean z10;
                a3 a3Var = a3.f30956a;
                a3Var.I(this, new j6());
                MfRAMService.this.L2(com.pokerstars.casinog.analytics.reporting.b.Logout, true);
                d1.a();
                MfRAMService.this.f30818q = null;
                MfRAMService.this.f30819r = null;
                MfRAMService.this.f30820s = null;
                MfRAMService.this.f30821t = null;
                MfRAMService.this.f30798e.s1();
                MfRAMService.this.Q = false;
                MfRAMService.this.R = false;
                MfRAMService.this.f30800f0 = Boolean.FALSE;
                String Q = MfRAMService.this.f30813m;
                p();
                MfLobbyService n12 = MfLobbyService.n1();
                if (!MfRAMService.R1().g3() || (!b2.h("casino-aux-state.logout") && (!k1.CANADA_FIX.on() || n12.N().size() != 0 || !k1.CANADA_MT_RULE.on()))) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    MfRAMService.this.W0(new k6());
                }
                if (k1.RESET_TO_LOBBY_ON_LOGOUT.on()) {
                    g3.N("MfLobbyMainFragment", (Navigator.OnCompletedListener) null);
                }
                n12.P();
                MfRAMService.this.b(new c0());
                MfRAMService.this.L6(new ArrayList());
                if (p1.u(Q)) {
                    we.h.g(Q, g3.r(), true);
                }
                if (v1.b()) {
                    MfLobbyServiceExt.j();
                }
                PYRLicense J = tf.q.f39879u0.J();
                PYRLicense pYRLicense = PYRLicense.PYRL_CAON;
                if (J == pYRLicense && tf.q.l().J() != pYRLicense) {
                    a3Var.d(this, f.UNICLIENT, new l6());
                    o8.I(tf.d.f39816v0.o(), new d0());
                }
                MfRAMService.this.f30812l0 = false;
                if (MfRAMService.this.f30814m0 != null) {
                    MfRAMService.this.f30814m0.e();
                    MfRAMService.this.f30814m0 = null;
                }
                gf.g h10 = ff.a.c().h();
                if (h10 != null) {
                    h10.a();
                }
            }

            public void onMitIdUpdated(@NonNull String str) {
                MfRAMService.this.b(new v(str));
            }

            public void onPlayerAvatarImageError(@NonNull Error error) {
                super.onPlayerAvatarImageError(error);
                MfRAMService.this.b(new s(error));
            }

            public void onPlayerAvatarImageUpdated(long j10, long j11) {
                super.onPlayerAvatarImageUpdated(j10, j11);
                MfRAMService.this.b(new r(j10, j11));
            }

            public void onRecoverPin(long j10) {
                ld.f0.N1(z2.n("TXTCLI_Your_PokerStars_PIN_has_been_s_ELL"), 1);
            }

            public void onRecoverPinError(@NonNull Error error) {
                ld.f0.N1(error.getErrStr(), 1);
            }

            public void onReportPlayerInactivityTimeout(long j10) {
                u6.a();
            }

            public void onReportPlayerInactivityTimeoutError(@NonNull Error error) {
                u6.a();
            }

            public void onRevalidation(long j10) {
                MfRAMService.this.b(new m());
            }

            public void onRevalidationOptions(long j10, @NonNull RevalidationOptions revalidationOptions) {
                MfRAMService.this.b(new n(revalidationOptions));
            }

            public void onRevalidationOptionsError(@NonNull Error error) {
                MfRAMService.this.b(new o(error));
            }

            public void onShowInActiveLeaderBoardsError(@NonNull Error error) {
            }

            public void onStarsRewardInfoUpdated(@NonNull StarsRewardInfo starsRewardInfo) {
                PYRStarsRewardStatus starsRewardStatus = starsRewardInfo.getStarsRewardStatus();
                long starsRewardCount = starsRewardInfo.getStarsRewardCount();
                if (MfRAMService.this.f30822u != starsRewardStatus || starsRewardCount != MfRAMService.this.f30823v || MfRAMService.this.f30825x != starsRewardInfo.getBarProgress()) {
                    MfRAMService.this.f30822u = starsRewardStatus;
                    MfRAMService.this.f30823v = starsRewardCount;
                    MfRAMService.this.f30826y = starsRewardInfo.getBarTarget();
                    MfRAMService.this.f30825x = starsRewardInfo.getBarProgress();
                    MfLobbyService.n1().Q(new m6(this, starsRewardInfo));
                }
            }

            public void onUserInfoUpdated(long j10, @NonNull UserInfo userInfo) {
                boolean z10;
                gf.r q10 = ff.a.c().q();
                if (q10 != null) {
                    q10.a(userInfo);
                }
                d1.i(userInfo);
                if (k1.GOOGLE_TAG_MANAGER.on()) {
                    le.p.f26979a.g(userInfo);
                }
                MfRAMService.this.P3();
                if (MfRAMService.f1(MfRAMService.this.f30817p, userInfo) || MfRAMService.this.c1() || MfRAMService.this.I2()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    if (!(MfRAMService.this.f30817p == null || MfRAMService.this.f30817p.getIsRealMoneyOk() == userInfo.getIsRealMoneyOk())) {
                        MfRAMService.this.L2(com.pokerstars.casinog.analytics.reporting.b.Rmok, userInfo.getIsRealMoneyOk());
                    }
                    MfRAMService.this.f30817p = userInfo;
                    f4 l10 = f4.l();
                    l10.z("mfprefs_is_vip_casino_player", userInfo.getIsCasinoVIP());
                    l10.z("mfprefs_is_vip_poker_player", userInfo.getIsVIP());
                    l10.z("mfprefs_is_vip_sports_player", userInfo.getIsSportsVIP());
                    l10.z("mfprefs_is_german_player", "de".equalsIgnoreCase(userInfo.getCountryCode()));
                    MfLobbyService.n1().P();
                    MfRAMService.this.b(new e0());
                    MfRAMService mfRAMService = MfRAMService.this;
                    mfRAMService.T = mfRAMService.p3();
                    MfRAMService.this.b1();
                    gf.j k10 = ff.a.c().k();
                    if (k10 != null) {
                        k10.i(userInfo.getWebId());
                    }
                }
                if (this.f30828a) {
                    this.f30828a = false;
                    MfRAMService.this.v1(PYRWebTokenType.PYRT_RationalWebServices, true, new a6());
                    f4.l().C("mfprefs_starsid", MfRAMService.R1().x2());
                    uf.e eVar = uf.e.f40058a;
                    if (eVar.d().b() && !MfRAMService.this.C3()) {
                        eVar.n();
                    }
                }
                if (MfRAMService.this.Y != userInfo.getOddsFormat()) {
                    MfRAMService.this.Y = userInfo.getOddsFormat();
                    MfLobbyService.n1().Q(new g6(this));
                }
                if (MfRAMService.this.Z != userInfo.getAutoAcceptPrice()) {
                    MfRAMService.this.Z = userInfo.getAutoAcceptPrice();
                    MfLobbyService.n1().Q(new h6(this));
                }
            }

            public void onWebAuthParamsError(@NonNull Error error, @NonNull PYRWebTokenType pYRWebTokenType) {
                _notifyCookieListeners(pYRWebTokenType, (String) null, error);
                MfRAMService.this.b(new a(error));
            }

            public void onWebAuthParamsUpdated(long j10, @NonNull PYRWebTokenType pYRWebTokenType, @NonNull String str) {
                _notifyCookieListeners(pYRWebTokenType, str, (Error) null);
            }

            public void onWebTokenError(@NonNull Error error, @NonNull PYRWebTokenType pYRWebTokenType) {
                a3.f30956a.g(this, f.IDP_CLIENT, e.ERROR, new i6(pYRWebTokenType, error));
            }

            public void onWebTokenUpdated(long j10, @NonNull PYRWebTokenType pYRWebTokenType, @NonNull String str, @NonNull String str2, @NonNull String str3) {
                gf.g h10 = ff.a.c().h();
                if (pYRWebTokenType == PYRWebTokenType.PYRT_IDP && h10 != null) {
                    a3.f30956a.e(this, new o6(str2));
                    f4.l().C("Bearer", str2);
                    if (k1.WINNINGS_NOTIFICATION.on()) {
                        if (MfRAMService.this.f30814m0 != null) {
                            MfRAMService.this.f30814m0.g();
                        }
                        if (k1.WS_SUBSCRIPTION_ENABLED.on()) {
                            h10.b(str2);
                            h10.d();
                        }
                    }
                }
            }
        };
    }

    private MfAuthorizationServiceDelegate H5() {
        return new w();
    }

    /* access modifiers changed from: private */
    public boolean I2() {
        return this.T != p3();
    }

    private MfConfigServiceDelegate I5() {
        return new x();
    }

    public static boolean J2() {
        return f30794n0 != null;
    }

    public static boolean J3() {
        return PlatformApplication.getInstance().isStarted() && Authorization.isNewUkAgeVerificationFlowDisabled();
    }

    private Regulator.Listener J5() {
        return new e();
    }

    /* access modifiers changed from: private */
    public void L2(com.pokerstars.casinog.analytics.reporting.b bVar, boolean z10) {
        MfAppHealthClient o10 = MfAppHealthClient.o();
        if (o10.p()) {
            o10.A(bVar, z10);
        }
    }

    /* access modifiers changed from: private */
    public void L6(@Nullable ArrayList<String> arrayList) {
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        this.C = arrayList;
        s1.T();
        b(new a0());
    }

    /* access modifiers changed from: private */
    public void M2() {
        f4 l10 = f4.l();
        l10.B("mfprefs_app_login_counter", l10.n("mfprefs_app_login_counter") + 1);
    }

    @NonNull
    private Settings O2(@NonNull tf.q qVar) {
        String str;
        PYRLocale pYRLocale;
        Settings settings = new Settings();
        PYREnvironment pYREnvironment = g.f31173q;
        settings.setEnvironment(pYREnvironment);
        settings.setLicense(qVar.J());
        settings.setBrand(PYRBrand.PYRB_StarsCasino);
        settings.setClientType(PYRClientType.PYRC_Casino);
        settings.setProductId(PYRProductId.PYRP_Casino);
        settings.setStarsDomainName(qVar.i0());
        settings.setAppDomainName(qVar.h());
        if (q0.d()) {
            str = "googlestore";
        } else {
            str = settings.getAppDomainName();
        }
        settings.setReferenceDomainName(str);
        settings.setTranslationFileName("translations");
        settings.setWithPoker(qVar.B0());
        ArrayList arrayList = new ArrayList(Arrays.asList(new PYRAppFeatures[]{PYRAppFeatures.PYRAF_Deal2, PYRAppFeatures.PYRAF_Hermes, PYRAppFeatures.PYRAF_BrowserStackProxy, PYRAppFeatures.PYRAF_LivePerson}));
        if (pYREnvironment != PYREnvironment.PYRE_PR && f4.l().j("mfprefs_geo_comply_emulator", false)) {
            arrayList.add(PYRAppFeatures.PYRAF_GeoComplyEmulator);
        }
        SrvUtils.setAppFeatures(settings, arrayList);
        VectorString vectorString = new VectorString();
        vectorString.add("pokerstarscasinouk");
        settings.setUrlSchemeNames(vectorString);
        try {
            pYRLocale = Configuration.getLocaleFromSystemLocale(f0.D0());
        } catch (Exception e10) {
            d1.f(e10);
            pYRLocale = PYRLocale.PYRI_EN;
        }
        settings.setLocale(pYRLocale);
        settings.setTimeZone(PYRTimeZone.PYRTZ_Default);
        settings.setDownloadSource(w.o());
        settings.setInternalBuild(false);
        return settings;
    }

    @NonNull
    private Uri Q5(@NonNull String str, @NonNull String str2, boolean z10) {
        String r10 = f4.l().r(str2);
        if (!p1.u(r10) || !g9.o((Error) null, r10)) {
            r10 = g9.n().w(str);
        }
        String C2 = p1.C(r10);
        if (z10) {
            C2 = p1.s(C2);
        }
        return UrlUtils.safeParseUri("MfRAMService.readEndPoint()", C2);
    }

    @NonNull
    public static MfRAMService R1() {
        if (f30794n0 == null) {
            f30794n0 = new MfRAMService();
        }
        return f30794n0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T4() {
        b(new y());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U4(a1 a1Var, Object obj, Object obj2, Error error) {
        JsonObject G2 = w1.G((String) obj2);
        r0.f0().t(r0.d0(G2, 0, (String) null)).enqueue(new b(a1Var, G2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String V4() {
        return "Mf - Vegas status changed to: " + this.S;
    }

    private boolean W3(@NonNull PKRFeatureVisibilityType pKRFeatureVisibilityType) {
        return X3(pKRFeatureVisibilityType, (String) null);
    }

    private boolean X0() {
        if (!tf.q.l().W() || !Authentication.isLoggedIn()) {
            return true;
        }
        UserInfo userInfo = this.f30817p;
        if (userInfo == null || userInfo.hasUserFlag(PYRUserFlags.PYRFLG_EverHadElevatedRiskLevel)) {
            return false;
        }
        return true;
    }

    private boolean X3(@NonNull PKRFeatureVisibilityType pKRFeatureVisibilityType, @Nullable String str) {
        boolean z10;
        if (!P4() || !PlatformApplication.getInstance().isStarted() || !vf.q.p() || !com.pokerstars.mppoker.Settings.isVisible(pKRFeatureVisibilityType)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (str != null) {
            j1.d(z10, str);
        }
        return z10;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String X4(boolean z10, PYRWebTokenType pYRWebTokenType) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Mf - getCookies ");
        sb2.append(z10 ? "requesting" : "from cache");
        sb2.append("... : ");
        sb2.append(pYRWebTokenType);
        return sb2.toString();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String Y4(le.i iVar) {
        return "RAMS - country: " + iVar;
    }

    private void Z0(@Nullable le.i iVar) {
        tf.q l10 = tf.q.l();
        if (!this.f30801g) {
            return;
        }
        if ((l10 instanceof tf.l) || (l10 instanceof tf.f)) {
            f4 l11 = f4.l();
            boolean z10 = true;
            boolean j10 = l11.j("mfprefs_is_german_player", true);
            if (iVar != null) {
                z10 = iVar.c().equalsIgnoreCase("DE");
            }
            if (j10 != z10) {
                l11.z("mfprefs_is_german_player", z10);
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String Z4(PYRLimitedLoginMode pYRLimitedLoginMode) {
        return "RAMS - Unknown loginMode value: " + pYRLimitedLoginMode;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String a5() {
        return String.format("Poker %s | Casino %s | Sport %s", new Object[]{a3.p(Boolean.valueOf(P4())), a3.p(Boolean.valueOf(O4())), a3.p(Boolean.valueOf(R4()))});
    }

    /* access modifiers changed from: private */
    public void b1() {
        boolean a72 = a7();
        if (this.S != a72) {
            this.S = a72;
            a3.f30956a.u(this, new p5(this));
            s1.N();
            MfLobbyService.n1().T2();
        }
    }

    private long b2() {
        if (tf.q.l().B0()) {
            return (long) vf.q.E().size();
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public boolean c1() {
        boolean z10 = this.f30804h0;
        boolean z11 = this.f30802g0;
        boolean z12 = this.f30806i0;
        String str = this.f30808j0;
        if (P2() == z10 && Q2() == z11 && F4() == z12 && str.equals(n1())) {
            return false;
        }
        return true;
    }

    private void c6() {
        this.f30817p = null;
    }

    /* access modifiers changed from: private */
    public boolean d1(LastLoginInfo lastLoginInfo, LastLoginInfo lastLoginInfo2) {
        boolean z10 = true;
        boolean z11 = (lastLoginInfo == null) == (lastLoginInfo2 != null);
        if (z11 || lastLoginInfo == null) {
            return z11;
        }
        if (lastLoginInfo.getEpochTime() == lastLoginInfo2.getEpochTime() && e1(lastLoginInfo.getIp(), lastLoginInfo2.getIp())) {
            z10 = false;
        }
        return z10;
    }

    /* access modifiers changed from: private */
    public boolean d3() {
        return b2.i("cdlumt-new-logout", true);
    }

    private void d6(@NonNull String str, @NonNull String str2) {
        this.B.incrementAndGet();
        g9.n().x(str, PYRWebTokenType.PYRT_None, new h5(this, str2));
    }

    private static boolean e1(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    /* access modifiers changed from: private */
    public static boolean f1(UserInfo userInfo, UserInfo userInfo2) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13 = true;
        if (userInfo == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (userInfo2 == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 != z11) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12 || userInfo == null) {
            return z12;
        }
        if (userInfo.getImageId() == userInfo2.getImageId() && userInfo.getIsRealMoneyOk() == userInfo2.getIsRealMoneyOk() && userInfo.getParticipateInUpcomingLeaderBoards() == userInfo2.getParticipateInUpcomingLeaderBoards() && userInfo.getIsSelfExcluded() == userInfo2.getIsSelfExcluded() && userInfo.getIsAgeVerified() == userInfo2.getIsAgeVerified() && userInfo.getIsBannedByRegulator() == userInfo2.getIsBannedByRegulator() && userInfo.getOddsFormat() == userInfo2.getOddsFormat() && userInfo.getAutoAcceptPrice() == userInfo2.getAutoAcceptPrice() && e1(userInfo.getUserId(), userInfo2.getUserId()) && e1(userInfo.getWebId(), userInfo2.getWebId()) && e1(userInfo.getEmail(), userInfo2.getEmail()) && e1(userInfo.getFirstName(), userInfo2.getFirstName()) && e1(userInfo.getStreet(), userInfo2.getStreet()) && e1(userInfo.getCity(), userInfo2.getCity()) && e1(userInfo.getPhone(), userInfo2.getPhone()) && e1(userInfo.getStateCode(), userInfo2.getStateCode()) && e1(userInfo.getZipCode(), userInfo2.getZipCode()) && e1(userInfo.getCountryCode(), userInfo2.getCountryCode()) && userInfo.getFirstDeposit() == userInfo2.getFirstDeposit() && userInfo.getDateOfBirth() == userInfo2.getDateOfBirth() && e1(userInfo.getCitizenship(), userInfo2.getCitizenship()) && e1(userInfo.getMobilePhone(), userInfo2.getMobilePhone()) && e1(userInfo.getUserFlagsJson(), userInfo2.getUserFlagsJson()) && e1(userInfo.getBirthName(), userInfo2.getBirthName()) && e1(userInfo.getCityOfBirth(), userInfo2.getCityOfBirth()) && e1(userInfo.getStreetName(), userInfo2.getStreetName()) && e1(userInfo.getHouseNumber(), userInfo2.getHouseNumber()) && e1(userInfo.getCountryOfBirth(), userInfo2.getCountryOfBirth()) && e1(userInfo.getStateOfBirth(), userInfo2.getStateOfBirth()) && e1(userInfo.getCityOfBirth(), userInfo2.getCityOfBirth()) && e1(userInfo.getGender(), userInfo2.getGender()) && userInfo.getDocumentType() == userInfo2.getDocumentType() && e1(userInfo.getDocumentNumber(), userInfo2.getDocumentNumber()) && userInfo.getDocumentIssueDate() == userInfo2.getDocumentIssueDate() && userInfo.getDocumentExpiryDate() == userInfo2.getDocumentExpiryDate() && e1(userInfo.getDocumentPlaceOfIssue(), userInfo2.getDocumentPlaceOfIssue()) && userInfo.getDocumentIssuingAuthority() == userInfo2.getDocumentIssuingAuthority() && userInfo.getChallengeQuestionId1() == userInfo2.getChallengeQuestionId1() && userInfo.getChallengeQuestionId2() == userInfo2.getChallengeQuestionId2() && e1(userInfo.getNationalDocument(), userInfo2.getNationalDocument())) {
            z13 = false;
        }
        return z13;
    }

    /* access modifiers changed from: private */
    public void g1(long j10, @NonNull String str) {
        MfLobbyService.n1().P();
        if (tf.q.l().s0()) {
            k1(str);
        } else {
            R5();
            Authentication.requestLastLoginInfo();
            if (l1.i() && k1.BDUA.on()) {
                Authentication.requestBdua(true);
            }
            z.H();
            b(new f(str));
        }
        sd.a.e("user", "login", FirebaseAnalytics.Param.SUCCESS);
        L2(com.pokerstars.casinog.analytics.reporting.b.Login, true);
    }

    private void k1(@NonNull String str) {
        if (this.f30827z != null) {
            this.f30827z = null;
            b(new i(str));
        }
    }

    public static boolean k3() {
        return PlatformApplication.getInstance().isStarted() && Authorization.isCreateAccountCongratsPromoVisible();
    }

    public static boolean l4() {
        return PlatformApplication.getInstance().isStarted() && Authorization.isShowLastLoginInfoVisible();
    }

    /* access modifiers changed from: private */
    /* renamed from: x1 */
    public void W4(@NonNull PYRWebTokenType pYRWebTokenType, boolean z10, @NonNull a1 a1Var) {
        boolean z11 = false;
        if (!we.j.e(a1Var)) {
            return;
        }
        if (B3()) {
            int ordinal = pYRWebTokenType.ordinal();
            List list = this.D.get(Integer.valueOf(ordinal));
            if (list == null) {
                list = new ArrayList();
            }
            List synchronizedList = Collections.synchronizedList(list);
            synchronizedList.add(a1Var);
            this.D.put(Integer.valueOf(ordinal), synchronizedList);
            if (synchronizedList.size() == 1) {
                if (z10 || !p1.u(this.E.get(Integer.valueOf(ordinal)))) {
                    z11 = true;
                }
                a3.f30956a.e(this, new i5(z11, pYRWebTokenType));
                if (z11) {
                    Authentication.requestWebAuthParams(pYRWebTokenType, true);
                    return;
                }
                this.D.put(Integer.valueOf(ordinal), new ArrayList());
                a1Var.a((Object) null, this.E.get(Integer.valueOf(ordinal)), (Error) null);
                return;
            }
            return;
        }
        a1Var.a((Object) null, (Object) null, new Error(-2, "Not Logged In"));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String z5(String str) {
        return "RAMS - FSB.update error: " + str;
    }

    @NonNull
    public Uri A1() {
        gf.g h10 = ff.a.c().h();
        if (h10 == null) {
            return Uri.EMPTY;
        }
        Uri Q5 = Q5(h10.g(), "B5949CF2ED844A64932D1C10F619D374_idpHttp", false);
        if (Q5.getHost() == null) {
            Q5 = UrlUtils.safeParseUri("getEndpointIdpAPI()", h10.c());
        }
        String A2 = w1.A(MfLobbyService.n1().t0(), "graphQL", "APIPath");
        if (A2 != null) {
            return Q5.buildUpon().appendEncodedPath(A2).build();
        }
        return Q5;
    }

    public boolean A3() {
        return this.f30803h;
    }

    public boolean A4() {
        return X3(PKRFeatureVisibilityType.PKRSVT_Swap, "isSwapVisible");
    }

    @NonNull
    public Uri B1() {
        gf.g h10 = ff.a.c().h();
        if (h10 == null) {
            return Uri.EMPTY;
        }
        Uri Q5 = Q5(h10.f(), "B5949CF2ED844A64932D1C10F619D374_idpWebsocket", false);
        if (Q5.getHost() == null) {
            Q5 = UrlUtils.safeParseUri("getEndpointIdpWebsocket()", h10.h());
        }
        String A2 = w1.A(MfLobbyService.n1().t0(), "graphQL", "socketPath");
        if (A2 != null) {
            return Q5.buildUpon().appendEncodedPath(A2).build();
        }
        return Q5;
    }

    @NonNull
    public String B2(@NonNull tf.q qVar) {
        return C2(qVar, q2().c());
    }

    public boolean B3() {
        return PlatformApplication.getInstance().isStarted() && Authentication.isLoggedIn();
    }

    public boolean B4() {
        return X3(PKRFeatureVisibilityType.PKRSVT_Tempest, "isTempestVisible");
    }

    public void B6(@NonNull tf.q qVar) {
        PlatformApplication.getInstance().startPlatform(this.f30809k);
        if (qVar.B0()) {
            vf.q.n0(qVar);
        }
    }

    @NonNull
    public Uri C1() {
        return Q5("ngc_cmt", "B5949CF2ED844A64932D1C10F619D374_cws", true);
    }

    public boolean C3() {
        boolean z10 = false;
        if (PlatformApplication.getInstance().isStarted()) {
            try {
                if (Authentication.getMigrationTargetSiteId() != PYRLicense.PYRL_NONE) {
                    z10 = true;
                }
            } catch (IllegalArgumentException e10) {
                d1.f(e10);
            }
        }
        j1.d(z10, "isMigrationActive");
        return z10;
    }

    public boolean C4() {
        boolean z10;
        if (!PlatformApplication.getInstance().isStarted() || !Subscription.isTheDealMiniGameVisible() || !k1.THE_DEAL_MINI_GAME.on()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isTheDealMiniGameVisible");
        return z10;
    }

    public void C6(@NonNull tf.q qVar) {
        if (P4()) {
            vf.q.o0();
        }
        PlatformApplication.getInstance().stopPlatform();
        c6();
        this.f30809k = O2(qVar);
    }

    @NonNull
    public Uri D1() {
        return Q5("ngc_dacms_2", "B5949CF2ED844A64932D1C10F619D374_dacms2", true);
    }

    @NonNull
    public String D2() {
        String str;
        if (P4()) {
            int i10 = t.f30926c[vf.b0.f40106c.r().ordinal()];
            if (i10 == 1) {
                str = "TXTCLI_Never";
            } else if (i10 == 2) {
                str = "TXTCLI_Always";
            }
            return z2.n(str);
        }
        str = "TXTCLI_When_you_have_money_invested_i_ELL";
        return z2.n(str);
    }

    public boolean D3() {
        return PlatformApplication.getInstance().isStarted() && Authorization.isMiniGameTicketsVisible() && k1.SINGLE_REEL_GAMES.on();
    }

    public boolean D4() {
        return W3(PKRFeatureVisibilityType.PKRSVT_Hub) && k1.THE_HUB.on();
    }

    /* access modifiers changed from: package-private */
    public void D6(@NonNull tf.q qVar, int i10, o8.a aVar) {
        int i11 = 4;
        boolean z10 = false;
        if (i10 == 0) {
            boolean B3 = B3();
            if (!B3 && this.f30809k.getLicense() != qVar.J()) {
                z10 = true;
            }
            if (z10) {
                i11 = 1;
            }
            aVar.a(i11, B3);
        } else if (i10 == 1) {
            C6(qVar);
            aVar.a(2, false);
        } else if (i10 == 2) {
            B6(qVar);
            aVar.a(3, false);
        } else if (i10 == 3) {
            aVar.a(4, false);
        } else if (i10 == 4) {
            we.j.a("UniClient license switch failure.", (Throwable) null);
        }
    }

    @NonNull
    public Uri E1() {
        return UrlUtils.safeParseUri("MfRAMService.getEndpoint_geoComplyEmulator()", "http://10.30.11.171:8080/");
    }

    public int E2() {
        z zVar = z.f31853c;
        return (int) (b2() + O1() + Y1() + ((long) zVar.v()) + ((long) zVar.t()) + ((long) zVar.x()) + ((long) zVar.w()) + l2() + ((long) zVar.y()));
    }

    public boolean E3() {
        return PlatformApplication.getInstance().isStarted() && Authorization.isMyStarsRewardsStoreVisible();
    }

    public boolean E4() {
        return W3(PKRFeatureVisibilityType.PKRSVT_Throwables);
    }

    @NonNull
    public String E6() {
        return MfLobbyService.n1().Z1();
    }

    public void F() {
        if (f0.A0().Q1()) {
            MfLobbyService n12 = MfLobbyService.n1();
            if (B3()) {
                long n10 = f4.l().n("mfprefs_last_user_interaction");
                long currentTimeMillis = System.currentTimeMillis();
                if (n12.h0() + n10 < currentTimeMillis && !this.f30812l0) {
                    if (k1.AUTO_LOGOUT_REPORTING.on()) {
                        this.f30812l0 = true;
                        Authentication.reportPlayerInactivityTimeout();
                    } else {
                        u6.a();
                    }
                }
                if (k1.NPS.on()) {
                    long j10 = (currentTimeMillis - n10) / 1000;
                    if (j10 >= ((long) e1.f()) && !this.f30805i) {
                        this.f30805i = true;
                        n12.P2();
                    } else if (j10 < ((long) e1.f())) {
                        this.f30805i = false;
                    }
                }
            }
        }
    }

    @NonNull
    public Uri F1() {
        return Q5(w1.O(w1.u(MfLobbyService.n1().t0(), "withLivePerson.urlTag").get("messenger"), "ps-messenger"), "B5949CF2ED844A64932D1C10F619D374_livePerson", false);
    }

    @Nullable
    public UserInfo F2() {
        if (B3()) {
            return this.f30817p;
        }
        return null;
    }

    public boolean F3() {
        return P4() && PlatformApplication.getInstance().isStarted() && Authorization.isMyStarsTMoneyVisible();
    }

    public boolean F4() {
        boolean z10;
        if (!PlatformApplication.getInstance().isStarted() || !Regulator.isUserAMLSuspended()) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.f30806i0 = z10;
        j1.d(z10, "userAMLSuspended");
        return this.f30806i0;
    }

    @NonNull
    public String F6() {
        return MfLobbyService.n1().a2();
    }

    @NonNull
    public Uri G1() {
        return Q5("ngc_starscrm", "B5949CF2ED844A64932D1C10F619D374_starsCrm", false);
    }

    @NonNull
    public String G2() {
        String str;
        if (!PlatformApplication.getInstance().isStarted() || F2() == null) {
            str = null;
        } else {
            str = F2().getCountryCode();
        }
        return p1.C(str);
    }

    public boolean G3() {
        return P4() && PlatformApplication.getInstance().isStarted() && Authorization.isMyStarsTournamnentTicketsVisible();
    }

    public boolean G4() {
        return false;
    }

    @NonNull
    public String G6() {
        return MfLobbyService.n1().c2();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Uri H1() {
        return Q5("ngc_starscrm_wrapper", "B5949CF2ED844A64932D1C10F619D374_starsCrmWrapper", false);
    }

    public long H2() {
        UserInfo userInfo = this.f30817p;
        if (userInfo != null) {
            return userInfo.getUserIntId();
        }
        return 0;
    }

    public boolean H3() {
        return PlatformApplication.getInstance().isStarted() && Authorization.isMyStarsVisible();
    }

    public boolean H4() {
        boolean z10;
        if (!PlatformApplication.getInstance().isStarted() || !Regulator.isVerifyAccountCTAVisible()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "verifyAccountCTAVisible");
        return z10;
    }

    public long H6() {
        return MfLobbyService.n1().d2();
    }

    @Nullable
    public Uri I1() {
        if (B3()) {
            return this.A;
        }
        return null;
    }

    public boolean I3() {
        boolean z10;
        if (!PlatformApplication.getInstance().isStarted() || !B3() || !Regulator.isNetDepositLimitVisible()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isNetDepositLimitVisible");
        return z10;
    }

    public boolean I4() {
        return W3(PKRFeatureVisibilityType.PKRSVT_VideoChat);
    }

    public void I6() {
        String str;
        boolean p10 = xf.d.p((MfLobbyService.n1().h0() / 1000) / 60);
        if (p10) {
            str = "auto-logout";
        } else {
            str = "regular";
        }
        sd.a.e("user", "logout", str);
        if (p10) {
            L2(com.pokerstars.casinog.analytics.reporting.b.AutoLogout, true);
        }
    }

    @NonNull
    public String J1(@NonNull tf.q qVar) {
        String c10 = q2().c();
        if (!qVar.o().equalsIgnoreCase("eu") || !c10.equalsIgnoreCase("gr")) {
            return A2(qVar, c10);
        }
        return "gr";
    }

    public boolean J4() {
        UserInfo userInfo = this.f30817p;
        if (userInfo == null) {
            return f4.l().i("mfprefs_is_vip_casino_player");
        }
        return userInfo.getIsCasinoVIP();
    }

    public void J6() {
        b(new b0());
    }

    @NonNull
    public String K1(@NonNull tf.q qVar) {
        String c10 = q2().c();
        if (!qVar.o().equalsIgnoreCase("eu") || !c10.equalsIgnoreCase("gr")) {
            return C2(qVar, c10);
        }
        return "gr";
    }

    public boolean K2() {
        return p1.u(e2(""));
    }

    public boolean K3() {
        return tf.q.l() instanceof tf.d;
    }

    public boolean K4() {
        UserInfo userInfo = this.f30817p;
        if (userInfo == null) {
            return f4.l().i("mfprefs_is_vip_poker_player");
        }
        return userInfo.getIsVIP();
    }

    public void K5() {
        b(new r());
    }

    public void K6(@Nullable Uri uri) {
        this.A = uri;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public ArrayList<String> L1() {
        return this.C;
    }

    public boolean L3(@NonNull PYROddsFormat pYROddsFormat) {
        UserInfo userInfo = this.f30817p;
        if (userInfo == null) {
            return false;
        }
        return Objects.equals(N6(userInfo.getOddsFormat()), pYROddsFormat);
    }

    public boolean L4() {
        UserInfo userInfo = this.f30817p;
        if (userInfo == null) {
            return f4.l().i("mfprefs_is_vip_sports_player");
        }
        return userInfo.getIsSportsVIP();
    }

    public void L5() {
        b(new q());
    }

    @NonNull
    public String M1() {
        String str;
        if (PlatformApplication.getInstance().isStarted()) {
            str = Configuration.getCountryCode();
        } else {
            str = null;
        }
        if (!p1.u(str)) {
            str = S1();
        }
        if (!p1.u(str)) {
            str = Locale.getDefault().getCountry();
        }
        return p1.C(str);
    }

    public boolean M3() {
        return f4.l().i("mfprefs_odds_visible");
    }

    public boolean M4() {
        UserInfo userInfo;
        if (!v1.l() || !PlatformApplication.getInstance().isStarted() || !B3() || (userInfo = this.f30817p) == null || !userInfo.hasUserFlag(PYRUserFlags.PYRFLG_EverHadElevatedRiskLevel)) {
            return false;
        }
        return true;
    }

    public void M5() {
        b(new s());
    }

    public void M6(@Nullable a1 a1Var) {
        R1().v1(PYRWebTokenType.PYRT_RationalWebServices, true, new n5(this, a1Var));
    }

    @NonNull
    public String N1() {
        return PlatformApplication.getInstance().isStarted() ? Configuration.getRegion() : "";
    }

    public void N2() {
        this.P++;
    }

    @NonNull
    public Boolean N3() {
        return Boolean.valueOf(PYREnvironment.PYRE_PR == g.x(w.p()));
    }

    public boolean N4() {
        return PlatformApplication.getInstance().isStarted() && Authorization.isWebTargetedNewsVisible();
    }

    public void N5() {
        b(new k());
    }

    @NonNull
    public PYROddsFormat N6(@Nullable PYROddsFormat pYROddsFormat) {
        if (!k1.AMERICAN_ODDS.on() && pYROddsFormat == PYROddsFormat.PYRODF_American) {
            return PYROddsFormat.PYRODF_Decimal;
        }
        if (pYROddsFormat == null) {
            return PYROddsFormat.PYRODF_Unknown;
        }
        return pYROddsFormat;
    }

    public boolean O0() {
        return PlatformApplication.getInstance().isStarted() && Authorization.allowEmailLogin();
    }

    public long O1() {
        if (B3()) {
            return Authentication.getIceNumChanges();
        }
        return 0;
    }

    public boolean O3() {
        boolean z10;
        if (!PlatformApplication.getInstance().isStarted() || !tf.q.l().t0()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isPeriodicSessionReminderVisible");
        return z10;
    }

    public boolean O4() {
        return tf.q.l().A0();
    }

    public void O5(long j10) {
        b(new p(j10));
    }

    public boolean O6(@NonNull PYRClientType pYRClientType) {
        int i10 = t.f30928e[pYRClientType.ordinal()];
        if (i10 == 1) {
            return y4();
        }
        if (i10 == 2) {
            return h3();
        }
        if (i10 == 3) {
            return true;
        }
        we.j.f(false);
        return true;
    }

    @NonNull
    public PYRBrand P0() {
        return W6() ? PYRBrand.PYRB_PokerStarsVegas : this.f30809k.getBrand();
    }

    @NonNull
    public String P1(@NonNull String str) {
        UserInfo userInfo = this.f30817p;
        if (userInfo == null || userInfo.getImageId() == 0) {
            return str;
        }
        return MfLobbyService.n1().k0() + userInfo.getImageId();
    }

    public boolean P2() {
        boolean z10;
        if (!PlatformApplication.getInstance().isStarted() || !Regulator.isAMLVerifyAccountCTAVisible()) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.f30804h0 = z10;
        j1.d(z10, "aMLVerifyAccountCTAVisible");
        return this.f30804h0;
    }

    public boolean P3() {
        return P4() && (Q3() || vf.b0.f40106c.n("playmoneylobby"));
    }

    public boolean P4() {
        return tf.q.l().B0();
    }

    public void P5() {
        MfLobbyService.n1().P();
        U0();
        b(new o());
    }

    public boolean P6() {
        return PlatformApplication.getInstance().isStarted() && k1.BETSTARS_C2L_HACK.on();
    }

    public void Q0() {
        int i10 = this.f30824w - 1;
        this.f30824w = i10;
        if (i10 == 0) {
            this.f30801g = true;
            Z0(this.F);
            f0.M.post(new m5(this));
        }
    }

    @NonNull
    public String Q1(long j10) {
        return MfLobbyService.n1().k0() + j10;
    }

    public boolean Q2() {
        boolean z10;
        if (!PlatformApplication.getInstance().isStarted() || !Regulator.isAMLVerifyAccountVisible()) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.f30802g0 = z10;
        j1.d(z10, "aMLVerifyAccountVisible");
        return this.f30802g0;
    }

    public boolean Q3() {
        return PlatformApplication.getInstance().isStarted() && Authorization.isPlayMoneyOnly();
    }

    public boolean Q4() {
        return B3() && k1.SOTD_V2.on();
    }

    public boolean Q6() {
        return b2.i("casino-game-info", false);
    }

    public boolean R0() {
        return P4() && k1.HOME_GAMES_VISIBLE.on();
    }

    public boolean R2() {
        boolean z10;
        if (!PlatformApplication.getInstance().isStarted() || !Authorization.isAccountCreationRMFVisible()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isAccountCreationRMFVisible");
        return z10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r1.f30817p;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean R3() {
        /*
            r1 = this;
            boolean r0 = r1.B3()
            if (r0 == 0) goto L_0x0012
            com.pokerstars.mpsrv.UserInfo r0 = r1.f30817p
            if (r0 == 0) goto L_0x0012
            boolean r0 = r0.getIsBannedByRegulator()
            if (r0 == 0) goto L_0x0012
            r0 = 1
            goto L_0x0013
        L_0x0012:
            r0 = 0
        L_0x0013:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.MfRAMService.R3():boolean");
    }

    public boolean R4() {
        return tf.q.l().D0();
    }

    public void R5() {
        if (R1().B3() && !tf.q.l().s0() && f0.A0().w0() == 0) {
            z.D();
            if (O4()) {
                r0.h0(new v4(this));
            }
        }
    }

    public boolean R6() {
        return PlatformApplication.getInstance().isStarted() && k1.DEAL2_PORTRAIT_SUPPORT.on();
    }

    public boolean S0() {
        return X3(PKRFeatureVisibilityType.PKRSVT_HomeGames, "PKRSettings.isVisible:PKRSVT_HomeGames");
    }

    @NonNull
    public String S1() {
        return PlatformApplication.getInstance().isStarted() ? Configuration.getIpCountryCode() : "";
    }

    public boolean S2() {
        return PlatformApplication.getInstance().isStarted() && Authorization.isAccountHistoryStatementVisible();
    }

    public boolean S3() {
        return this.Q;
    }

    public boolean S4() {
        boolean z10;
        UserInfo userInfo;
        if (!(tf.q.l() instanceof tf.y) || (userInfo = this.f30817p) == null || userInfo.getNetDepositLimitGroup() == PYRNetDepositLimitGroup.PYRNDLG_ExistingUser) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isYoungUser");
        return z10;
    }

    public void S5() {
        if (PlatformApplication.getInstance().isStarted()) {
            Authentication.canCreateNewAccount();
        }
    }

    public boolean S6() {
        return g3() && k1.LIVE_CASINO_EVENTS.on();
    }

    public boolean T0() {
        return P4() && PlatformApplication.getInstance().isStarted() && k1.SIDE_GAMES.on();
    }

    @NonNull
    public String T1() {
        return PlatformApplication.getInstance().isStarted() ? Configuration.getIpRegion() : "";
    }

    public boolean T2() {
        return W3(PKRFeatureVisibilityType.PKRSVT_AllInCashOut);
    }

    public boolean T3() {
        return this.R;
    }

    public long T5(@NonNull String str, @NonNull String str2) {
        f0.A0().K1(new le.c0(str, str2));
        i1.f28208m.c(str, str2);
        return Authentication.login(str, str2);
    }

    public boolean T6() {
        if (!PlatformApplication.getInstance().isStarted() || !k1.NATIVE_CHANGE_PASSWORD.on() || Configuration.hasLicenseConfigFeature(PYRLicenseConfigFeature.PYRLCF_StrongChangePassword) || Configuration.hasLicenseConfigFeature(PYRLicenseConfigFeature.PYRLCF_WebLogin)) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public void U0() {
        int i10;
        if (B3()) {
            i10 = E2();
        } else {
            i10 = 0;
        }
        b(new n(i10));
    }

    @NonNull
    public String U1() {
        LastLoginInfo lastLoginInfo = this.f30821t;
        return lastLoginInfo != null ? lastLoginInfo.getIp() : "";
    }

    public boolean U2(@NonNull c0 c0Var) {
        return Objects.equals(this.L, c0Var);
    }

    public boolean U3() {
        return true;
    }

    public long U5(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        f0.A0().K1(new le.c0(str, str2, str3));
        return Authentication.loginPin(str, str2, str3);
    }

    public boolean U6() {
        return PlatformApplication.getInstance().isStarted() && k1.OVERLAY_LOTTIE_ANIMATION.on();
    }

    public void V0(@Nullable a1 a1Var) {
        v1(PYRWebTokenType.PYRT_RationalWebServices, true, new j5(this, a1Var));
    }

    @Nullable
    public Long V1() {
        LastLoginInfo lastLoginInfo = this.f30821t;
        if (lastLoginInfo != null) {
            return Long.valueOf(lastLoginInfo.getEpochTime());
        }
        return null;
    }

    public boolean V2() {
        return this.O;
    }

    public boolean V3() {
        boolean z10;
        if (!PlatformApplication.getInstance().isStarted() || !B3() || !Regulator.isPokerLimitVisible()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isPokerLimitVisible");
        return z10;
    }

    public long V5(@NonNull String str, @NonNull String str2, @Nullable String str3, int i10, int i11, int i12) {
        return Authentication.loginAuthExtra(str, str2, p1.C(str3), i10, i11, i12);
    }

    public boolean V6() {
        return PlatformApplication.getInstance().isStarted() && k1.POKER_PORTRAIT_SUPPORT.on();
    }

    public void W0(@Nullable a1 a1Var) {
        c cVar = new c(a1Var);
        if (d3()) {
            JsonObject w12 = R1().w1(PYRWebTokenType.PYRT_RationalWebServices);
            this.E.clear();
            r0.f0().v(r0.d0(w12, 0, (String) null)).enqueue(cVar);
            return;
        }
        r0.f0().h().enqueue(cVar);
    }

    @NonNull
    public PYRLimitedLoginMode W1() {
        if (PlatformApplication.getInstance().isStarted()) {
            return Authentication.getLimitedLoginMode();
        }
        return PYRLimitedLoginMode.PYRLLM_LoggedOut;
    }

    public boolean W2() {
        return PlatformApplication.getInstance().isStarted() && Authorization.isBankIdSignupVisible();
    }

    public long W5(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) {
        return Authentication.loginRSA(str, str2, str3, str4);
    }

    public boolean W6() {
        boolean z10;
        if ((tf.q.l() instanceof tf.h) || !a7()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "MfEnvironment.withPureVegasBrandingActive");
        return z10;
    }

    public int X1() {
        return this.P + 1;
    }

    public boolean X2() {
        return this.f30801g;
    }

    public void X5() {
        if (B3()) {
            Authentication.requestLogout(false);
        }
    }

    public boolean X6() {
        return k1.TRACKER_ENABLED.on();
    }

    public long Y0(@NonNull String str) {
        return Authentication.checkEmail(p1.C(str));
    }

    public long Y1() {
        return z.f31853c.u();
    }

    public boolean Y2() {
        return k1.BRAND_MIGRATION_ENABLED.on() || k1.BRAND_MIGRATION_MAINTENANCE_ENABLED.on();
    }

    public boolean Y3() {
        return P4();
    }

    public long Y5(int i10, int i11, int i12) {
        return Authentication.reloginWithExtra(i10, i11, i12);
    }

    public boolean Y6() {
        return PlatformApplication.getInstance().isStarted() && k1.UNI_CLIENT_IP_LICENSE_SWITCH.on();
    }

    public int Z1() {
        return z.f31853c.w();
    }

    public boolean Z2() {
        return PlatformApplication.getInstance().isStarted() && Authorization.isCasinoVisible() && !l1.g("casino");
    }

    public boolean Z3() {
        return W3(PKRFeatureVisibilityType.PKRSVT_ShowPrestige);
    }

    public void Z5() {
        f4.l().B("mfprefs_last_user_interaction", System.currentTimeMillis());
    }

    public boolean Z6() {
        return O4() && tf.q.l().E0();
    }

    public long a1(@NonNull String str) {
        return Authentication.checkUserName(p1.C(str));
    }

    public int a2() {
        return z.f31853c.y();
    }

    public boolean a3() {
        return B3() && k1.CASINO_BONUS_GAME.on();
    }

    public boolean a4() {
        return X3(PKRFeatureVisibilityType.PKRSVT_ProgressivePlus, "isProgressiveVisible");
    }

    public void a6() {
        this.D.clear();
        this.E.clear();
    }

    public boolean a7() {
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if ((tf.q.l() instanceof tf.h) || Authorization.isGermanyWhiteListingEnabled()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!Z6() || (PlatformApplication.getInstance().isStarted() && B3() && !z10)) {
            z11 = false;
        } else {
            z11 = true;
        }
        UserInfo userInfo = this.f30817p;
        if (userInfo == null ? !(!z11 || !f4.l().i("mfprefs_is_german_player")) : !(!z11 || !"de".equalsIgnoreCase(userInfo.getCountryCode()))) {
            z12 = true;
        }
        j1.d(z12, "MfEnvironment.isVegasBrandingActive");
        return z12;
    }

    public boolean b3() {
        boolean z10;
        if (!PlatformApplication.getInstance().isStarted() || !Authorization.isCasinoLimitsVisible()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isCasinoLimitsVisible");
        return z10;
    }

    public boolean b4() {
        return B3() && F2() != null && F2().getIsRealMoneyOk();
    }

    public void b6() {
        this.B.lazySet(0);
    }

    @NonNull
    public PYROddsFormat c2() {
        return this.Y;
    }

    public boolean c3() {
        boolean z10;
        if (!PlatformApplication.getInstance().isStarted() || !Authorization.isCasinoLiveGamesVisible()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isCasinoLiveGamesVisible");
        return z10;
    }

    public boolean c4() {
        return PlatformApplication.getInstance().isStarted() && k1.RESPONSIBLE_GAMING_MESSAGE.on();
    }

    @NonNull
    public String d2() {
        String str;
        if (this.f30817p == null) {
            return "";
        }
        int i10 = t.f30924a[N6(this.Y).ordinal()];
        if (i10 == 3) {
            str = "TXTMOB_Fractional";
        } else if (i10 != 4) {
            str = "TXTMOB_Decimal";
        } else {
            str = "TXTMOB_American";
        }
        return z2.n(str).toUpperCase(Locale.ROOT);
    }

    public boolean d4() {
        return PlatformApplication.getInstance().isStarted() && B3() && Regulator.isRestrictDailyLoginTimeVisible();
    }

    @NonNull
    public String e2(@NonNull String str) {
        UserInfo userInfo = this.f30817p;
        if (userInfo != null) {
            return p1.C(userInfo.getPhone());
        }
        return str;
    }

    public boolean e3() {
        return g3() && k1.CASINO_RACES.on() && !M4() && X0();
    }

    public boolean e4() {
        boolean z10;
        if (!PlatformApplication.getInstance().isStarted() || !Regulator.isRestrictLossLimitVisible()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isRestrictLossLimitVisible");
        return z10;
    }

    public void e6() {
        K6((Uri) null);
        d6("ngc_cmt", "B5949CF2ED844A64932D1C10F619D374_cws");
        d6("ngc_dacms_2", "B5949CF2ED844A64932D1C10F619D374_dacms2");
        d6("ngc_starscrm", "B5949CF2ED844A64932D1C10F619D374_starsCrm");
        d6("ngc_starscrm_wrapper", "B5949CF2ED844A64932D1C10F619D374_starsCrmWrapper");
        d6("ps-messenger", "B5949CF2ED844A64932D1C10F619D374_livePerson");
        gf.g h10 = ff.a.c().h();
        if (h10 != null) {
            d6(h10.g(), "B5949CF2ED844A64932D1C10F619D374_idpHttp");
            d6(h10.f(), "B5949CF2ED844A64932D1C10F619D374_idpWebsocket");
        }
    }

    @NonNull
    public String f2() {
        UserInfo userInfo = this.f30817p;
        return userInfo != null ? w1.V(userInfo.getDateOfBirth()) : "";
    }

    public boolean f3() {
        boolean z10;
        if (!PlatformApplication.getInstance().isStarted() || !Authorization.isCasinoSessionReminderVisible()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isCasinoSessionReminderVisible");
        return z10;
    }

    public boolean f4() {
        boolean z10;
        if (!PlatformApplication.getInstance().isStarted() || !B3() || !Regulator.isRestrictNumberOfLoginsVisible()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isRestrictNumberOfLoginsVisible");
        return z10;
    }

    public void f6() {
        this.B.lazySet(0);
        this.f30815n.g();
    }

    @NonNull
    public String g2() {
        UserInfo userInfo = this.f30817p;
        return userInfo != null ? w1.V(userInfo.getEulaSignedDate()) : "";
    }

    public boolean g3() {
        boolean z10;
        if (h3() || l1.g("casino")) {
            z10 = true;
        } else {
            z10 = false;
        }
        j1.d(z10, "isCasinoVisible");
        return z10;
    }

    public boolean g4() {
        boolean z10;
        if (!PlatformApplication.getInstance().isStarted() || !Regulator.isRestrictPlayingTimeExtendedVisible()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isRestrictPlayingTimeExtendedVisible");
        return z10;
    }

    /* access modifiers changed from: package-private */
    public int g6() {
        int i10;
        int i11;
        if (B3()) {
            i10 = 1;
        } else {
            i10 = 2;
        }
        int i12 = 0;
        if (C3()) {
            i11 = 0;
        } else {
            i11 = 32;
        }
        int i13 = i10 | i11;
        if (F2() != null && F2().getIsRealMoneyOk()) {
            i12 = 8;
        }
        return i13 | i12;
    }

    public long h1(@NonNull SignUpInfo signUpInfo, boolean z10) {
        if (Y2()) {
            A6();
            return 0;
        } else if (B3()) {
            return 0;
        } else {
            return Authentication.createNewAccount(signUpInfo, z10);
        }
    }

    @NonNull
    public String h2() {
        UserInfo userInfo = this.f30817p;
        return userInfo != null ? userInfo.getGender() : "";
    }

    public boolean h3() {
        boolean z10;
        if (!O4() || !PlatformApplication.getInstance().isStarted() || !Authorization.isCasinoVisible()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isCasinoVisibleRaw");
        return z10;
    }

    public boolean h4() {
        return PlatformApplication.getInstance().isStarted() && B3() && Regulator.isRestrictTimeBetweenLoginsVisible();
    }

    public void h6() {
        b(new m());
    }

    @NonNull
    public String i1(@Nullable String str) {
        String str2;
        BalanceInfoEx o10 = z.f31853c.o();
        if (o10 == null || !p1.u(str)) {
            str2 = null;
        } else {
            str2 = str.toUpperCase(Locale.ROOT);
            if (!str2.equals(e1.USD.getCode()) && !str2.equals(e1.CAD.getCode()) && !str2.equals(e1.GBP.getCode()) && !str2.equals(e1.EUR.getCode()) && !str2.equals(e1.DKK.getCode()) && !str2.equals(e1.RON.getCode())) {
                str2 = o10.getDefaultCurrency();
            }
        }
        if (!p1.u(str2)) {
            str2 = e1.USD.getCode();
        }
        return str2.toUpperCase(Locale.ROOT);
    }

    @NonNull
    public String i2() {
        if (this.f30817p == null) {
            return "";
        }
        return this.f30817p.getFirstName() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + this.f30817p.getLastName();
    }

    public boolean i3() {
        if (!PlatformApplication.getInstance().isStarted() || !Authorization.isChestPageEnabled() || !k1.MPC.on() || !tf.q.l().p0(m2())) {
            return false;
        }
        return true;
    }

    public boolean i4() {
        boolean z10;
        if (!PlatformApplication.getInstance().isStarted() || !B3() || !Regulator.isRestrictVolumeOfBetVisible()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isRestrictVolumeOfBetVisible");
        return z10;
    }

    public void i6() {
        b(new l());
    }

    public void j1(@Nullable String str) {
        b(new g(str));
    }

    @NonNull
    public String j2() {
        UserInfo userInfo = this.f30817p;
        return userInfo != null ? userInfo.getCityOfBirth() : "";
    }

    public boolean j3() {
        boolean z10;
        if (!PlatformApplication.getInstance().isStarted() || !Authorization.isConnectedAccountsVisible()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isConnectedAccountsVisible");
        return z10;
    }

    public boolean j4() {
        return B3() && PYRStarsRewardStatus.PYRRS_OptedIn == m2();
    }

    public void j6(@NonNull c0 c0Var) {
        if (this.L != c0Var) {
            this.L = c0Var;
            MfLobbyService.n1().P();
            b(new z());
        }
    }

    @NonNull
    public String k2() {
        UserInfo userInfo = this.f30817p;
        return userInfo != null ? w1.V(userInfo.getAccountRegistrationDate()) : "";
    }

    public boolean k4() {
        return X3(PKRFeatureVisibilityType.PKRSVT_SAGFlash, "isSAGFlashVisible");
    }

    public void k6(boolean z10) {
        Authentication.setAutoAcceptPriceChangesFlag(z10);
    }

    public void l1() {
        if (we.j.g(!B3(), "Cancelling login flow while already logged in.")) {
            b(new j());
        }
    }

    public long l2() {
        if (B3()) {
            return this.f30823v;
        }
        return 0;
    }

    public boolean l3() {
        return X3(PKRFeatureVisibilityType.PKRSVT_DeepWaterHoldem, "isDeepWaterHoldemVisible");
    }

    public void l6(boolean z10) {
        this.O = z10;
    }

    public void m1(@Nullable String str) {
        if (!p1.u(str)) {
            str = z2.n("TXTMOB_Our_Servers_are_currently_unde_ELL");
        }
        b(new h(str));
    }

    @Nullable
    public PYRStarsRewardStatus m2() {
        return B3() ? this.f30822u : PYRStarsRewardStatus.PYRRS_Unknown;
    }

    public boolean m3() {
        return f4.l().i("mfprefs_details_visible");
    }

    public boolean m4() {
        return W3(PKRFeatureVisibilityType.PKRSVT_ShowStackInBB);
    }

    public void m6(@NonNull String str) {
        this.f30795a0 = str;
    }

    @NonNull
    public String n1() {
        int i10 = t.f30930g[Regulator.getAMLNudgeStatus().ordinal()];
        if (i10 == 1) {
            this.f30808j0 = "vs";
        } else if (i10 != 2) {
            this.f30808j0 = StyleConstants.PropertyNames.HIDDEN;
        } else {
            this.f30808j0 = "vtr";
        }
        return this.f30808j0;
    }

    @NonNull
    public Boolean n2() {
        return this.f30800f0;
    }

    public boolean n3() {
        UserInfo userInfo;
        if (!tf.q.l().W() || !B3() || (userInfo = this.f30817p) == null || (!userInfo.hasUserFlag(PYRUserFlags.PYRFLG_EverHadElevatedRiskLevel) && !this.f30817p.hasUserFlag(PYRUserFlags.PYRFLG_PromoBanCoolOffPeriodActive))) {
            return false;
        }
        return true;
    }

    public boolean n4(@NonNull String str) {
        return Regulator.showStateListForRegistration(str);
    }

    public void n6(boolean z10) {
        this.f30803h = z10;
    }

    @NonNull
    public String o1(@NonNull String str) {
        UserInfo userInfo = this.f30817p;
        if (userInfo != null) {
            return we.a.d(userInfo);
        }
        return str;
    }

    @NonNull
    public String o2() {
        String str = "TXTCLI_Always";
        if (P4()) {
            int i10 = t.f30925b[vf.b0.f40106c.q().ordinal()];
            if (i10 == 1) {
                str = "TXTCLI_Never";
            } else if (i10 == 2) {
                str = "TXTCLI_By_Table_Xdefault_is_ONX";
            } else if (i10 == 3) {
                str = "TXTCLI_By_Table_Xdefault_is_OFFX";
            }
        }
        return z2.n(str);
    }

    public boolean o3() {
        return X3(PKRFeatureVisibilityType.PKRSVT_EarlyBird, "isEarlyBirdVisible");
    }

    public boolean o4() {
        return X3(PKRFeatureVisibilityType.PKRSVT_ShowtimeHoldem, "isShowtimeHoldemVisible");
    }

    public void o6(boolean z10) {
        if (B3()) {
            Authentication.marketingOptIn(z10);
        }
    }

    @NonNull
    public String p1() {
        return String.valueOf(tf.q.f39879u0.g());
    }

    @Nullable
    public le.g p2() {
        return this.H;
    }

    public boolean p3() {
        return !PlatformApplication.getInstance().isStarted() || !B3() || Regulator.isEmailVerified();
    }

    public boolean p4() {
        return X3(PKRFeatureVisibilityType.PKRSVT_ShowtimeOmaha, "isShowtimeOmahaVisible");
    }

    public void p6(@NonNull PYROddsFormat pYROddsFormat) {
        if (pYROddsFormat != this.Y) {
            int i10 = t.f30924a[pYROddsFormat.ordinal()];
            if (i10 == 1) {
                a3.f30956a.E(this, new o5());
            } else if (i10 == 2 || i10 == 3 || i10 == 4) {
                Authentication.setOddsFormat(pYROddsFormat);
            }
        }
    }

    @NonNull
    public String q1() {
        String str;
        int i10 = t.f30927d[this.L.ordinal()];
        if (i10 == 2) {
            str = "TXTCLI_Block_Pop_Up_Announcements";
        } else if (i10 != 3) {
            str = "TXTCLI_Show_All";
        } else {
            str = "TXTCLI_Block_Pop_Up_and_Chat_Announce_ELL";
        }
        return z2.n(str);
    }

    @NonNull
    public le.i q2() {
        le.i iVar = this.F;
        if (iVar != null) {
            return iVar;
        }
        String G2 = G2();
        if (!p1.u(G2)) {
            G2 = S1();
        }
        if (!p1.u(G2)) {
            G2 = ag.q.o(f0.y0());
        }
        boolean z10 = false;
        boolean z11 = true;
        if (!p1.u(G2)) {
            G2 = tf.q.l().G();
            z10 = true;
        }
        if (!p1.u(G2)) {
            if (PlatformApplication.getInstance().isStarted()) {
                G2 = Configuration.getCountryCode();
            } else {
                G2 = "";
            }
        }
        if (!p1.u(G2)) {
            G2 = Locale.getDefault().getCountry();
        } else {
            z11 = z10;
        }
        le.i iVar2 = new le.i(tf.q.l().K0(G2));
        a3.f30956a.t(this, f.RAMS, new k4(iVar2));
        if (!z11 && PlatformApplication.getInstance().isStarted() && p1.u(Configuration.getCountryCode())) {
            u6(iVar2);
        }
        Z0(iVar2);
        return iVar2;
    }

    public boolean q3() {
        boolean z10;
        UserInfo F2 = R1().F2();
        if (!x4() || !v1.h() || (F2 != null && (F2.hasUserPrivileges(PYRUserPrivileges.PYRPRV_NoEwlSportsPlay) || F2.hasUserPrivileges(PYRUserPrivileges.PYRPRV_NoSportsPlay)))) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isExchangeLossLimitsVisible");
        return z10;
    }

    public boolean q4() {
        return tf.q.l() instanceof tf.x;
    }

    public void q6(boolean z10) {
        this.Q = z10;
    }

    public boolean r1() {
        return this.Z;
    }

    @Nullable
    public le.i r2() {
        return this.f30810k0;
    }

    public boolean r3() {
        return PlatformApplication.getInstance().isStarted() && g3() && Authorization.isFreeSpinsBonusesVisible();
    }

    public boolean r4() {
        return false;
    }

    public void r6(boolean z10) {
        this.R = z10;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0094, code lost:
        if (r0.equals("nl") == false) goto L_0x008c;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String s1(@androidx.annotation.NonNull tf.q r7) {
        /*
            r6 = this;
            le.i r0 = r6.q2()
            java.lang.String r0 = r0.c()
            java.lang.String r7 = r7.o()
            r7.hashCode()
            int r1 = r7.hashCode()
            r2 = 2
            r3 = 1
            r4 = 0
            r5 = -1
            switch(r1) {
                case 3139: goto L_0x0048;
                case 3248: goto L_0x003d;
                case 3599546: goto L_0x0032;
                case 3599578: goto L_0x0027;
                case 3599631: goto L_0x001c;
                default: goto L_0x001a;
            }
        L_0x001a:
            r1 = -1
            goto L_0x0052
        L_0x001c:
            java.lang.String r1 = "uspa"
            boolean r1 = r7.equals(r1)
            if (r1 != 0) goto L_0x0025
            goto L_0x001a
        L_0x0025:
            r1 = 4
            goto L_0x0052
        L_0x0027:
            java.lang.String r1 = "usnj"
            boolean r1 = r7.equals(r1)
            if (r1 != 0) goto L_0x0030
            goto L_0x001a
        L_0x0030:
            r1 = 3
            goto L_0x0052
        L_0x0032:
            java.lang.String r1 = "usmi"
            boolean r1 = r7.equals(r1)
            if (r1 != 0) goto L_0x003b
            goto L_0x001a
        L_0x003b:
            r1 = 2
            goto L_0x0052
        L_0x003d:
            java.lang.String r1 = "eu"
            boolean r1 = r7.equals(r1)
            if (r1 != 0) goto L_0x0046
            goto L_0x001a
        L_0x0046:
            r1 = 1
            goto L_0x0052
        L_0x0048:
            java.lang.String r1 = "be"
            boolean r1 = r7.equals(r1)
            if (r1 != 0) goto L_0x0051
            goto L_0x001a
        L_0x0051:
            r1 = 0
        L_0x0052:
            switch(r1) {
                case 0: goto L_0x007e;
                case 1: goto L_0x0063;
                case 2: goto L_0x005f;
                case 3: goto L_0x005b;
                case 4: goto L_0x0057;
                default: goto L_0x0055;
            }
        L_0x0055:
            goto L_0x00f6
        L_0x0057:
            java.lang.String r7 = "pa"
            goto L_0x00f6
        L_0x005b:
            java.lang.String r7 = "nj"
            goto L_0x00f6
        L_0x005f:
            java.lang.String r7 = "mi"
            goto L_0x00f6
        L_0x0063:
            java.lang.String r1 = "gr"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 == 0) goto L_0x00f6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r7)
            java.lang.String r7 = "_gr"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            goto L_0x00f6
        L_0x007e:
            java.lang.String r0 = ld.f0.E0()
            r0.hashCode()
            int r1 = r0.hashCode()
            switch(r1) {
                case 3201: goto L_0x00a2;
                case 3276: goto L_0x0097;
                case 3518: goto L_0x008e;
                default: goto L_0x008c;
            }
        L_0x008c:
            r2 = -1
            goto L_0x00ac
        L_0x008e:
            java.lang.String r1 = "nl"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x00ac
            goto L_0x008c
        L_0x0097:
            java.lang.String r1 = "fr"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x00a0
            goto L_0x008c
        L_0x00a0:
            r2 = 1
            goto L_0x00ac
        L_0x00a2:
            java.lang.String r1 = "de"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x00ab
            goto L_0x008c
        L_0x00ab:
            r2 = 0
        L_0x00ac:
            switch(r2) {
                case 0: goto L_0x00e5;
                case 1: goto L_0x00d3;
                case 2: goto L_0x00c1;
                default: goto L_0x00af;
            }
        L_0x00af:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r7)
            java.lang.String r7 = "_en"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            goto L_0x00f6
        L_0x00c1:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r7)
            java.lang.String r7 = "_nl"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            goto L_0x00f6
        L_0x00d3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r7)
            java.lang.String r7 = "_fr"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            goto L_0x00f6
        L_0x00e5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r7)
            java.lang.String r7 = "_de"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
        L_0x00f6:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.MfRAMService.s1(tf.q):java.lang.String");
    }

    @Nullable
    public m8 s2() {
        return this.K;
    }

    public boolean s3() {
        return PlatformApplication.getInstance().isStarted() && Authorization.isFreemiumVisible();
    }

    public boolean s4() {
        return X3(PKRFeatureVisibilityType.PKRSVT_SplitHoldem, "isSplitHoldemVisible");
    }

    public void s6(@NonNull Boolean bool) {
        this.f30800f0 = bool;
    }

    @NonNull
    public String t1() {
        return MfLobbyService.n1().P0();
    }

    @Nullable
    public j0 t2() {
        return this.I;
    }

    public boolean t3() {
        return X3(PKRFeatureVisibilityType.PKRSVT_Fusion, "isFusionVisible");
    }

    public boolean t4() {
        return X3(PKRFeatureVisibilityType.PKRSVT_SplitOmaha, "isSplitOmahaVisible");
    }

    public void t6(@Nullable le.g gVar) {
        this.H = gVar;
    }

    @NonNull
    public String u1() {
        return (w.t() || PYREnvironment.PYRE_PR != g.x(w.p())) ? "staging" : "public";
    }

    @Nullable
    public k0 u2() {
        return this.G;
    }

    public boolean u3() {
        return PlatformApplication.getInstance().isStarted() && Authorization.isIceLeaderBoardVisible();
    }

    public boolean u4() {
        return PlatformApplication.getInstance().isStarted() && Authorization.isSportsVisible() && !l1.j();
    }

    public void u6(@Nullable le.i iVar) {
        this.F = iVar;
        a3.f30956a.t(this, f.RAMS, new q5(iVar));
        Z0(iVar);
    }

    public void v1(@NonNull PYRWebTokenType pYRWebTokenType, boolean z10, @NonNull a1 a1Var) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            W4(pYRWebTokenType, z10, a1Var);
        } else {
            f0.M.post(new g5(this, pYRWebTokenType, z10, a1Var));
        }
    }

    @NonNull
    public String v2() {
        return w1.E(Configuration.getServerTime()).u("yyyy-MM-dd HH:mm:ss zzz");
    }

    public boolean v3() {
        return PlatformApplication.getInstance().isStarted() && Authorization.isIceVisible();
    }

    public boolean v4() {
        boolean z10;
        if (!R4() || !PlatformApplication.getInstance().isStarted() || !Authorization.isSportsLimitsVisible()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isSportsLimitsVisible");
        return z10;
    }

    public void v6(@Nullable le.i iVar) {
        this.f30810k0 = iVar;
    }

    @Nullable
    public JsonObject w1(@NonNull PYRWebTokenType pYRWebTokenType) {
        String str = this.E.get(Integer.valueOf(pYRWebTokenType.ordinal()));
        if (p1.u(str)) {
            return w1.G(str);
        }
        return null;
    }

    @NonNull
    public Settings w2() {
        return this.f30809k;
    }

    public boolean w3() {
        return PlatformApplication.getInstance().isStarted() && Authorization.isInstantBonusesVisible();
    }

    public boolean w4() {
        boolean z10;
        if (!R4() || !PlatformApplication.getInstance().isStarted() || !Authorization.isSportsOptionsVisible()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isSportsOptionsVisible");
        return z10;
    }

    public void w6(@Nullable m8 m8Var) {
        this.K = m8Var;
    }

    @NonNull
    public String x2() {
        UserInfo userInfo = this.f30817p;
        if (userInfo != null) {
            return userInfo.getUserId();
        }
        String str = this.f30818q;
        if (str != null) {
            return str;
        }
        return "";
    }

    public boolean x3() {
        return w.s() && v1.e() && x4();
    }

    public boolean x4() {
        boolean z10;
        if (!R4() || (!y4() && !l1.j())) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isSportsVisible");
        return z10;
    }

    public void x6(@Nullable j0 j0Var) {
        this.I = j0Var;
    }

    @NonNull
    public String y1() {
        return this.f30795a0;
    }

    @NonNull
    public String y2() {
        String str;
        if (!PlatformApplication.getInstance().isStarted() || F2() == null) {
            str = null;
        } else {
            str = F2().getStateCode();
        }
        if (!p1.u(str)) {
            str = T1();
        }
        if (!p1.u(str)) {
            str = N1();
        }
        return p1.C(str);
    }

    public boolean y3() {
        return X3(PKRFeatureVisibilityType.PKRSVT_LevelUpWithLex, "isLevelUpWithLexVisible");
    }

    public boolean y4() {
        boolean z10;
        if (!PlatformApplication.getInstance().isStarted() || !Authorization.isSportsVisible()) {
            z10 = false;
        } else {
            z10 = true;
        }
        j1.d(z10, "isSportsVisibleRaw");
        return z10;
    }

    public void y6(@Nullable k0 k0Var) {
        this.G = k0Var;
    }

    @NonNull
    public String z1(@NonNull String str) {
        UserInfo userInfo = this.f30817p;
        if (userInfo != null) {
            return p1.C(userInfo.getEmail());
        }
        return str;
    }

    @NonNull
    public String z2(@NonNull tf.q qVar) {
        return A2(qVar, q2().c());
    }

    public boolean z3() {
        PYRLimitedLoginMode pYRLimitedLoginMode;
        if (PlatformApplication.getInstance().isStarted()) {
            pYRLimitedLoginMode = Authentication.getLimitedLoginMode();
        } else {
            pYRLimitedLoginMode = PYRLimitedLoginMode.PYRLLM_LoggedOut;
        }
        int i10 = t.f30931h[pYRLimitedLoginMode.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return false;
        }
        a3.f30956a.H(this, f.RAMS, new k5(pYRLimitedLoginMode));
        return true;
    }

    public boolean z4() {
        if (!PlatformApplication.getInstance().isStarted() || !B3() || PYRRewardType.PYRRT_Stars != Authorization.getRewardType()) {
            return false;
        }
        return true;
    }

    public boolean z6() {
        return PlatformApplication.getInstance().isStarted() && Regulator.showEmailVerificationBeforeCashier();
    }
}
