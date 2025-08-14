package hf;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import ce.c1;
import ce.h0;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.c7;
import com.pokerstars.casinog.fragments.d9;
import com.pokerstars.casinog.fragments.g3;
import com.pokerstars.casinog.fragments.m9;
import com.pokerstars.casinog.fragments.p9;
import com.pokerstars.casinog.fragments.pb;
import com.pokerstars.casinog.fragments.s9;
import com.pokerstars.casinog.fragments.wd;
import com.pokerstars.casinog.fragments.x7;
import com.pokerstars.casinog.fragments.z9;
import com.pokerstars.mf.MfDialogServiceDelegate;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.MfStarsCRM;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.s1;
import com.pokerstars.mf.t;
import com.pokerstars.mf.t1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.v6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.NavigatorScreenDescription;
import com.pokerstars.mpbba.api.ScreenType;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.api.components.WebRamFragment;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRPanicSelfExcludeStatus;
import com.pokerstars.mpsrv.StarsRewardInfo;
import gf.h;
import he.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import jf.l;
import jf.z0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import ld.f0;
import vf.q;
import we.g0;
import we.j;
import we.p1;
import wf.b0;

public class u0 extends b {

    /* renamed from: c  reason: collision with root package name */
    private static MfDialogServiceDelegate f38656c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private static t6 f38657d;

    /* renamed from: e  reason: collision with root package name */
    private static Class<? extends HashMap> f38658e;

    /* renamed from: f  reason: collision with root package name */
    private static final com.pokerstars.mf.c f38659f = new com.pokerstars.mf.c();

    /* renamed from: a  reason: collision with root package name */
    protected final v6 f38660a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    protected final JsonObject f38661b;

    class a extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v6 f38662a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Fragment f38663b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ y6.b f38664c;

        a(v6 v6Var, Fragment fragment, y6.b bVar) {
            this.f38662a = v6Var;
            this.f38663b = fragment;
            this.f38664c = bVar;
        }

        public void V(StarsRewardInfo starsRewardInfo) {
            u0.this.B0(this.f38662a, this.f38663b, this.f38664c);
            b();
        }
    }

    class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v6 f38666a;

        b(v6 v6Var) {
            this.f38666a = v6Var;
        }

        private void d0() {
            if (s1.B() && t1.n()) {
                b();
                i.D(u0.this.f38661b, this.f38666a, g3.r());
            }
        }

        public void C() {
            d0();
        }

        public void E() {
            d0();
        }
    }

    class c extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v6 f38668a;

        c(v6 v6Var) {
            this.f38668a = v6Var;
        }

        public void E() {
            b();
            i.D(u0.this.f38661b, this.f38668a, g3.r());
        }
    }

    class d extends MfDialogServiceDelegate {
        d() {
        }

        public void c(int i10, @NonNull String str) {
            u0.this.W(i10, str);
        }
    }

    class e extends MfDialogServiceDelegate {
        e() {
        }

        public void c(int i10, @NonNull String str) {
            u0.this.X(i10, str);
        }
    }

    class f extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v6 f38672a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Fragment f38673b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ y6.b f38674c;

        f(v6 v6Var, Fragment fragment, y6.b bVar) {
            this.f38672a = v6Var;
            this.f38673b = fragment;
            this.f38674c = bVar;
        }

        public void X(long j10) {
            if (q.E().isEmpty()) {
                String c10 = le.u0.c();
                if (j.d(c10, new Object[0])) {
                    i.x(c1.R1(c10, (String) null, "sn.prompt-no-tickets"), this.f38672a, y6.b.DIALOG, this.f38673b, u0.this.f38661b);
                }
            } else {
                i.x(wd.b1(), this.f38672a, u0.this.H(this.f38674c), this.f38673b, u0.this.f38661b);
            }
            b();
        }
    }

    public u0(@NonNull JsonObject jsonObject) {
        v6 e10 = y6.d().e(w1.z(jsonObject, "d"));
        if (e10 == null || !w1.I(jsonObject.get("login"), false)) {
            this.f38660a = e10;
        } else {
            this.f38660a = new v6(e10, 1);
        }
        this.f38661b = jsonObject;
    }

    public static void A0(@Nullable Fragment fragment) {
        String str;
        JsonObject I = I("sn.set-gaming-limits");
        if (g0.F()) {
            str = "@wide-screen-dialog";
        } else {
            str = "@platform-screen-full-screen";
        }
        E(I, str);
        i.j().g(fragment, I);
    }

    /* access modifiers changed from: private */
    public void B0(v6 v6Var, Fragment fragment, y6.b bVar) {
        if (MfRAMService.R1().i3()) {
            if (fragment instanceof he.e) {
                bVar = y6.b.PUSHED;
            } else if (fragment instanceof he.f) {
                g3.d(fragment);
                fragment = null;
            }
            i.x(new s9().init(), v6Var, bVar, fragment, this.f38661b);
        }
    }

    private boolean C0(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -2034453358:
                if (str.equals("sn.transaction-history")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1407525628:
                if (str.equals("sn.manage-currencies")) {
                    c10 = 1;
                    break;
                }
                break;
            case 198985546:
                if (str.equals("sn.balances")) {
                    c10 = 2;
                    break;
                }
                break;
            case 1039138352:
                if (str.equals("sn.cashier")) {
                    c10 = 3;
                    break;
                }
                break;
            case 1039144616:
                if (str.equals("sn.cashout")) {
                    c10 = 4;
                    break;
                }
                break;
            case 2038606347:
                if (str.equals("sn.deposit")) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return MfRAMService.R1().z6();
            default:
                return false;
        }
    }

    public static void D(@NonNull JsonObject jsonObject, boolean z10) {
        jsonObject.addProperty("login", Boolean.valueOf(z10));
    }

    private void D0(@Nullable Fragment fragment, @NonNull v6 v6Var, @NonNull y6.b bVar, @Nullable Fragment fragment2) {
        if (j.e(fragment)) {
            i.x(fragment, v6Var, bVar, fragment2, this.f38661b);
        }
    }

    public static void E(@NonNull JsonObject jsonObject, @NonNull String str) {
        if (j.e(jsonObject) && p1.u(str)) {
            jsonObject.addProperty(TtmlNode.TAG_STYLE, str);
        }
    }

    private void E0(@NonNull v6 v6Var, @Nullable Fragment fragment) {
        h i10 = ff.a.c().i();
        if (i10 != null) {
            i10.b(v6Var, fragment, this.f38661b);
        }
    }

    public static void F(@NonNull JsonObject jsonObject, @Nullable String str) {
        jsonObject.addProperty("target", str);
    }

    /* access modifiers changed from: private */
    /* renamed from: F0 */
    public void x0(String str) {
        if (l1.i()) {
            x7 p12 = x7.p1();
            Fragment r10 = g3.r();
            if (!(r10 == null || r10 == p12)) {
                g3.j(r10);
            }
            p12.Q1(str);
            return;
        }
        i.K(str);
    }

    private void G(@Nullable Fragment fragment) {
        if (g0.D() && fragment == null) {
            this.f38661b.addProperty(TtmlNode.TAG_STYLE, "@wide-screen-dialog");
        }
    }

    private void G0(String str) {
        Fragment r10 = g3.r();
        if (r10 instanceof m9) {
            g3.f(r10, Navigator.AnimationType.SYMMETRIC, new f0(this, str));
        } else {
            x0(str);
        }
    }

    /* access modifiers changed from: private */
    @NonNull
    public y6.b H(@NonNull y6.b bVar) {
        if (y6.b.PUSHED != bVar || !g0.F()) {
            return bVar;
        }
        return y6.b.DIALOG;
    }

    private void H0(Fragment fragment) {
        we.h.g(z2.n("TXTMOB_UnfortunatelyX_you_are_unable__ELL"), fragment, true);
    }

    @NonNull
    public static JsonObject I(@NonNull String str) {
        return K(str, (String) null, y6.b.PUSHED);
    }

    private void I0(@NonNull v6 v6Var, @Nullable Fragment fragment, @NonNull y6.b bVar, @NonNull Bundle bundle) {
        WebRamFragment initRamScreen = new p9().initRamScreen(bundle);
        if (initRamScreen != null) {
            i.x(initRamScreen, v6Var, bVar, fragment, this.f38661b);
        }
    }

    @NonNull
    public static JsonObject J(@NonNull String str, @NonNull y6.b bVar) {
        return K(str, (String) null, bVar);
    }

    @NonNull
    public static JsonObject K(@NonNull String str, @Nullable String str2, @NonNull y6.b bVar) {
        JsonObject N = N(str, bVar);
        if (p1.u(str2)) {
            N.addProperty("params", str2);
        }
        return N;
    }

    private void K0(@NonNull WebComponentsEnums.WebCashierMode webCashierMode, @NonNull JsonObject jsonObject, @Nullable Fragment fragment) {
        i y02 = new i(webCashierMode).y0();
        if (!g0.F() || fragment != null) {
            i.x(y02, this.f38660a, y6.b.ADAPT, fragment, jsonObject);
        } else {
            g3.F(y02, Navigator.AnimationType.NONE, (Navigator.OnCompletedListener) null);
        }
    }

    @NonNull
    public static JsonObject L(@NonNull String str, @Nullable JsonElement jsonElement, @NonNull y6.b bVar) {
        JsonObject N = N(str, bVar);
        N.add("params", jsonElement);
        return N;
    }

    private void L0(@NonNull v6 v6Var, @Nullable Fragment fragment, @NonNull y6.b bVar, @NonNull String str, int i10, @Nullable JsonObject jsonObject) {
        M0(v6Var, fragment, bVar, str, i10, jsonObject, (Bundle) null);
    }

    private void M() {
        Fragment r10 = g3.r();
        if (r10 instanceof pb) {
            g3.f(r10, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }
    }

    private void M0(@NonNull v6 v6Var, @Nullable Fragment fragment, @NonNull y6.b bVar, @NonNull String str, int i10, @Nullable JsonObject jsonObject, @Nullable Bundle bundle) {
        PYRPanicSelfExcludeStatus pYRPanicSelfExcludeStatus;
        String str2;
        String str3;
        String str4 = str;
        Bundle bundle2 = bundle;
        PYRPanicSelfExcludeStatus pYRPanicSelfExcludeStatus2 = PYRPanicSelfExcludeStatus.PYRPSE_StatusNone;
        String V = V(str4);
        String S = S(str4);
        if (bundle2 != null) {
            String string = bundle2.getString("ng_license");
            String string2 = bundle2.getString("ng_brand");
            pYRPanicSelfExcludeStatus = (PYRPanicSelfExcludeStatus) bundle2.getSerializable("panicStatus");
            str3 = string;
            str2 = string2;
        } else {
            pYRPanicSelfExcludeStatus = pYRPanicSelfExcludeStatus2;
            str3 = null;
            str2 = null;
        }
        boolean T = T(str4);
        boolean U = U(str4);
        if (V != null && S != null) {
            i.x(c1.T1(V, v6Var.e(), S, i10, jsonObject, str3, str2, (le.g0) null, pYRPanicSelfExcludeStatus, T, U), v6Var, bVar, fragment, this.f38661b);
        }
    }

    @NonNull
    private static JsonObject N(@NonNull String str, @NonNull y6.b bVar) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("uuid", "action-sn-show");
        jsonObject.addProperty("d", str);
        jsonObject.addProperty("mode", bVar.f31848id);
        return jsonObject;
    }

    private void N0(@Nullable WebRamFragment webRamFragment, @NonNull y6.b bVar, @Nullable Fragment fragment) {
        O0(webRamFragment, bVar, fragment, (Navigator.DialogPriority) null);
    }

    private void O() {
        MfDialogServiceDelegate mfDialogServiceDelegate = f38656c;
        if (mfDialogServiceDelegate != null) {
            mfDialogServiceDelegate.b();
            f38656c = null;
        }
    }

    private void O0(@Nullable WebRamFragment webRamFragment, @NonNull y6.b bVar, @Nullable Fragment fragment, @Nullable Navigator.DialogPriority dialogPriority) {
        WebRamFragment webRamFragment2;
        String z10 = w1.z(this.f38661b, "title");
        if (!(webRamFragment == null || p1.u(z10) || webRamFragment.getNavigationBarDelegate() == null)) {
            this.f38661b.addProperty("title", webRamFragment.getNavigationBarDelegate().getTitleText());
        }
        WebRamFragment l32 = MfLobbyService.n1().l3(this.f38660a.d(), this.f38661b);
        if (l32 != null) {
            webRamFragment2 = l32;
        } else {
            webRamFragment2 = webRamFragment;
        }
        if (webRamFragment2 != null) {
            i.z(webRamFragment2, this.f38660a, bVar, fragment, this.f38661b, (Navigator.AnimationType) null, (Object) null, dialogPriority);
        }
    }

    @NonNull
    private y6.b P0(@Nullable Fragment fragment, @NonNull y6.b bVar) {
        if (fragment instanceof de.h) {
            return H(bVar);
        }
        if (!g0.F() || fragment != null) {
            return bVar;
        }
        return y6.b.OVERLAY;
    }

    @Nullable
    private HashMap<String, String> Q() {
        JsonElement s10 = w1.s(this.f38661b, "params");
        if (f38658e == null) {
            f38658e = new HashMap().getClass();
        }
        if (s10 == null) {
            return null;
        }
        return (HashMap) w1.j(s10, f38658e);
    }

    private String S(@NonNull String str) {
        String z10 = w1.z(MfLobbyService.n1().h2(str), "sn");
        if (p1.u(z10)) {
            return z10;
        }
        return null;
    }

    private boolean T(String str) {
        return !w1.p(MfLobbyService.n1().h2(str), "autoDismissDisabled", false);
    }

    private boolean U(String str) {
        return !w1.p(MfLobbyService.n1().h2(str), "closeBoxHidden", false);
    }

    @Nullable
    private String V(@NonNull String str) {
        String z10 = w1.z(MfLobbyService.n1().h2(str), "uri");
        if (p1.u(z10)) {
            return z10;
        }
        return null;
    }

    /* access modifiers changed from: private */
    public void W(int i10, @NonNull String str) {
        if (i10 == 103) {
            str.hashCode();
            if (str.equals("EVENT_DIALOG_RESUMED")) {
                return;
            }
            if (!str.equals("EVENT_LEAVE_ACCEPTED")) {
                O();
                M();
                f4.l().z("mfprefs_touchid_on", false);
                return;
            }
            O();
            M();
            if (t.B(f0.y0())) {
                f4.l().z("mfprefs_touchid_on", true);
            } else {
                i.j().J("sn.fingerprint.enrollment");
            }
        }
    }

    /* access modifiers changed from: private */
    public void X(int i10, @NonNull String str) {
        if (i10 == 104) {
            str.hashCode();
            char c10 = 65535;
            switch (str.hashCode()) {
                case -976275034:
                    if (str.equals("EVENT_LEAVE_CANCELED")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -965423298:
                    if (str.equals("EVENT_DIALOG_CLOSED")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 367659557:
                    if (str.equals("EVENT_DIALOG_RESUMED")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 1295340724:
                    if (str.equals("EVENT_LEAVE_ACCEPTED")) {
                        c10 = 3;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                case 1:
                    O();
                    M();
                    f4.l().z("mfprefs_touchid_on", false);
                    return;
                case 2:
                    if (t.B(f0.y0())) {
                        O();
                        M();
                        l.j0().y();
                        return;
                    }
                    return;
                case 3:
                    t.E(f0.y0());
                    return;
                default:
                    return;
            }
        }
    }

    private void Y() {
        if (!k1.POWER_PATH.off()) {
            he.h.D0(new d0(this));
        }
    }

    private boolean Z(@NonNull JsonArray jsonArray) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = 1;
            if (i10 >= jsonArray.size()) {
                break;
            }
            if (s1.m(w1.N(w1.L(w1.L(jsonArray.get(i10)).get(ProductAction.ACTION_DETAIL)).get("pageId"))) <= 0) {
                i12 = 0;
            }
            i11 += i12;
            i10++;
        }
        if (i11 > 1) {
            return true;
        }
        return false;
    }

    private boolean a0(@Nullable String str) {
        JsonArray r02 = MfLobbyService.n1().r0();
        int i10 = 0;
        while (i10 < r02.size()) {
            JsonObject L = w1.L(r02.get(i10));
            String N = w1.N(L.get("catId"));
            boolean I = w1.I(L.get("visibility"), true);
            if (N == null || !N.equalsIgnoreCase(str) || !I) {
                i10++;
            } else {
                JsonArray H = w1.H(L.get(FirebaseAnalytics.Param.ITEMS));
                if (H.size() <= 0 || !Z(H)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String b0(v6 v6Var) {
        return "MF - executing screen display for: " + v6Var;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0(MfStarsCRM mfStarsCRM, String str, v6 v6Var, Object obj, Object obj2, Error error) {
        if (error == null && p1.u(obj2) && obj2 != null) {
            mfStarsCRM.B(str);
            if (!c7.J1()) {
                i.M(h0.Y1(obj2.toString(), v6Var.e(), "sn.stars-crm-post-login"), v6Var, this.f38661b);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0(MfStarsCRM mfStarsCRM, String str, v6 v6Var, Object obj, Object obj2, Error error) {
        if (error == null && p1.u(obj2) && obj2 != null) {
            mfStarsCRM.B(str);
            mfStarsCRM.D("MOBILENGPOSTLOGIN", new a0(this, mfStarsCRM, str, v6Var));
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String e0() {
        return "Search Casino games from MfGamesCache";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f0(Fragment fragment, v6 v6Var, Fragment fragment2, Navigator.ActionResult actionResult) {
        if (fragment != null) {
            i.x(fragment, v6Var, y6.b.ADAPT, fragment2, this.f38661b);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit g0(WeakReference weakReference, v6 v6Var, Fragment fragment, Fragment fragment2) {
        g3.f((Fragment) weakReference.get(), Navigator.AnimationType.FADE_IN_OUT, new h0(this, fragment2, v6Var, fragment));
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0(WeakReference weakReference, v6 v6Var, Fragment fragment, Navigator.ActionResult actionResult) {
        b0.i(new c0(this, weakReference, v6Var, fragment));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i0(v6 v6Var, Object obj, Object obj2, Error error) {
        if (error != null || !p1.u(obj2)) {
            l.j0().g0(z0.class);
        } else {
            i.M(c1.R1((String) obj2, v6Var.e(), "sn.whatsnew"), v6Var, this.f38661b);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0(v6 v6Var, Object obj, Object obj2, Error error) {
        if (error != null || !p1.u(obj2)) {
            l.j0().g0(z0.class);
        } else {
            i.M(z9.Z1((String) obj2, v6Var.e()), v6Var, this.f38661b);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String k0(v6 v6Var) {
        return "Mf - Skip due to migration: " + v6Var.e();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit l0(v6 v6Var, y6.b bVar, Fragment fragment, Fragment fragment2) {
        if (fragment2 == null) {
            return null;
        }
        i.x(fragment2, v6Var, bVar, fragment, this.f38661b);
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String m0(v6 v6Var) {
        return "Mf - Unknown screen : " + v6Var.e();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0(Fragment fragment, v6 v6Var, Fragment fragment2, Navigator.ActionResult actionResult) {
        if (fragment != null) {
            i.x(fragment, v6Var, y6.b.ADAPT, fragment2, this.f38661b);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit o0(WeakReference weakReference, v6 v6Var, Fragment fragment, Fragment fragment2) {
        g3.f((Fragment) weakReference.get(), Navigator.AnimationType.FADE_IN_OUT, new j0(this, fragment2, v6Var, fragment));
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0(WeakReference weakReference, v6 v6Var, Fragment fragment, Navigator.ActionResult actionResult) {
        b0.c(new b0(this, weakReference, v6Var, fragment));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q0(d9 d9Var, v6 v6Var, y6.b bVar) {
        i.x(d9Var, v6Var, bVar, g3.r(), this.f38661b);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit r0(v6 v6Var, Fragment fragment, Fragment fragment2) {
        if (fragment2 == null) {
            return null;
        }
        i.x(fragment2, v6Var, y6.b.ADAPT, fragment, this.f38661b);
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String s0(String str, Error error) {
        return "Poker Category Info Resolver Tag " + str + "not resolved: " + error.getMessage();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t0(String str, v6 v6Var, Object obj, Object obj2, Error error) {
        String B = p1.B(obj2);
        if (error != null) {
            a3.f30956a.Q(this, new e0(str, error));
        } else if (p1.u(B)) {
            i.p(v6Var, B);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit v0(he.h hVar) {
        z0(hVar, ScreenType.SECONDARY, true, new i0());
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w0(Fragment fragment, ScreenType screenType, Function0 function0, Navigator.ActionResult actionResult) {
        if (actionResult != Navigator.ActionResult.SUCCESS) {
            z0(fragment, screenType, false, (Function0<Object>) null);
        } else if (function0 != null) {
            function0.invoke();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y0(String str, Navigator.ActionResult actionResult) {
        f0.M.postDelayed(new k0(this, str), 500);
    }

    private void z0(@NonNull Fragment fragment, @NonNull ScreenType screenType, boolean z10, Function0<Object> function0) {
        String str;
        ArrayList<? extends NavigatorScreenDescription> children = g3.s().getChildren();
        if (!z10 || children.size() <= 0) {
            str = null;
        } else {
            str = ((NavigatorScreenDescription) children.get(0)).getScreenTag();
        }
        if (str != null) {
            Navigator.PresentationRequest presentationRequest = new Navigator.PresentationRequest(screenType, fragment, Navigator.AnimationType.DEFAULT, new l0(this, fragment, screenType, function0));
            presentationRequest.setParentFragmentTag(str);
            g3.w(presentationRequest);
            return;
        }
        g3.w(new Navigator.PresentationRequest(ScreenType.OVERLAY, fragment));
    }

    public void J0(@NonNull v6 v6Var, @NonNull String str, @Nullable Fragment fragment, @NonNull y6.b bVar) {
        String O = w1.O(this.f38661b.get("title"), "");
        if (TextUtils.isEmpty(O) && "sn.menu-responsible-gaming".equals(str)) {
            O = "TXTCLI_Responsible_Gaming_1";
        }
        i.x(com.pokerstars.casinog.fragments.g3.p1(O, y6.k(str), true, str, g3.i.NONE), v6Var, bVar, fragment, this.f38661b);
    }

    /* access modifiers changed from: package-private */
    public boolean P() {
        return w1.p(this.f38661b, "autoCloseParent", false);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public String R() {
        return w1.z(this.f38661b, "toast");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v4, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v15, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v18, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v21, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v24, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v27, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v30, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v33, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v36, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v39, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v42, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v45, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v48, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v51, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v54, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v57, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v60, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v63, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v66, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v69, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v72, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v75, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v78, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v81, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v84, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v87, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v90, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v93, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v96, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v99, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v102, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v105, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v108, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v111, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v114, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v117, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v120, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v123, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v126, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v129, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v132, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v135, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v138, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v141, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v144, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v147, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v150, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v153, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v156, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v159, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v162, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v165, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v168, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v171, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v174, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v177, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v180, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v183, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v186, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v189, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v192, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v195, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v198, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v201, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v204, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v207, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v210, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v213, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v216, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v219, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v222, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v225, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v228, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v231, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v234, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v237, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v240, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v243, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v246, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v249, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v252, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v255, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v258, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v261, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v264, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v267, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v270, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v273, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v276, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v279, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v282, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v285, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v288, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v291, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v294, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v297, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v300, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v303, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v306, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v309, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v312, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v315, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v318, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v321, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v324, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v327, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v330, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v333, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v336, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v339, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v342, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v345, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v348, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v351, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v354, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v357, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v360, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v363, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v366, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v369, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v372, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v375, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v378, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v381, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v384, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v387, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v390, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v393, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v396, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v399, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v402, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v405, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v408, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v411, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v414, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v417, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v420, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v423, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v426, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v429, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v432, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v435, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v438, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v441, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v444, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v447, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v450, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v453, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v456, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v459, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v462, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v465, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v468, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v471, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v474, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v477, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v480, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v483, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v486, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v489, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v492, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v495, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v498, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v501, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v504, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v507, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v510, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v513, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v516, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v519, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v522, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v525, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v528, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v531, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v534, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v537, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v540, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v543, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v546, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v549, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v552, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v555, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v558, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v561, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v564, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v567, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v570, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v573, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v576, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v579, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v582, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v585, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v588, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v591, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v594, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v597, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v600, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v603, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v606, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v609, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v612, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v615, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v618, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v621, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v624, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v627, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v630, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v633, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v636, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v639, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v642, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v645, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v648, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v651, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v654, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v657, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v660, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v663, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v666, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v669, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v672, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v675, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v678, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v681, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v684, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v687, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v690, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v693, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v696, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v699, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v702, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v705, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v708, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v711, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v714, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v717, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v720, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v723, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v726, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v729, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v732, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v733, resolved type: char} */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:1242:0x1f7e, code lost:
        if (r3.equals("sn.the-rail") == false) goto L_0x1f2e;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:1075:0x1a31  */
    /* JADX WARNING: Removed duplicated region for block: B:1076:0x1a3c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(@androidx.annotation.Nullable androidx.fragment.app.Fragment r27) {
        /*
            r26 = this;
            r8 = r26
            r0 = r27
            com.pokerstars.mf.v6 r1 = r8.f38660a
            com.pokerstars.mf.a3 r2 = com.pokerstars.mf.a3.f30956a
            hf.v r3 = new hf.v
            r3.<init>(r1)
            r2.e(r8, r3)
            if (r1 != 0) goto L_0x0017
            r26.H0(r27)
            goto L_0x2226
        L_0x0017:
            java.lang.String r3 = r1.d()
            com.pokerstars.mf.v6 r4 = hf.i.f38602e
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L_0x002e
            java.lang.String r4 = r4.d()
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L_0x002c
            goto L_0x002e
        L_0x002c:
            r4 = 0
            goto L_0x002f
        L_0x002e:
            r4 = 1
        L_0x002f:
            if (r4 == 0) goto L_0x0055
            androidx.fragment.app.Fragment r7 = com.pokerstars.mf.g3.r()
            boolean r9 = r7 instanceof com.pokerstars.mf.i4
            if (r9 == 0) goto L_0x0055
            com.pokerstars.mf.i4 r7 = (com.pokerstars.mf.i4) r7
            java.lang.String r4 = r7.i0()
            boolean r7 = we.p1.u(r4)
            if (r7 == 0) goto L_0x0054
            boolean r4 = r4.equals(r3)
            if (r4 == 0) goto L_0x0054
            boolean r4 = r1.b()
            if (r4 == 0) goto L_0x0052
            goto L_0x0054
        L_0x0052:
            r4 = 0
            goto L_0x0055
        L_0x0054:
            r4 = 1
        L_0x0055:
            if (r4 == 0) goto L_0x2226
            boolean r4 = r1.a()
            r7 = 32
            r9 = 8
            r10 = 0
            if (r4 != 0) goto L_0x00da
            hf.i r2 = hf.i.j()
            boolean r3 = r1.f(r6)
            if (r3 == 0) goto L_0x007f
            com.pokerstars.mf.MfRAMService r3 = com.pokerstars.mf.MfRAMService.R1()
            boolean r3 = r3.B3()
            if (r3 != 0) goto L_0x007f
            boolean r1 = r26.P()
            hf.i.r(r8, r0, r1)
            goto L_0x2226
        L_0x007f:
            boolean r0 = r1.f(r7)
            if (r0 == 0) goto L_0x0098
            com.pokerstars.mf.MfRAMService r0 = com.pokerstars.mf.MfRAMService.R1()
            boolean r0 = r0.C3()
            if (r0 == 0) goto L_0x0098
            jf.l r0 = jf.l.j0()
            r0.d0()
            goto L_0x2226
        L_0x0098:
            boolean r0 = r1.f(r9)
            if (r0 == 0) goto L_0x00c4
            com.pokerstars.mf.MfRAMService r0 = com.pokerstars.mf.MfRAMService.R1()
            com.pokerstars.mpsrv.UserInfo r0 = r0.F2()
            if (r0 == 0) goto L_0x00b6
            com.pokerstars.mf.MfRAMService r0 = com.pokerstars.mf.MfRAMService.R1()
            com.pokerstars.mpsrv.UserInfo r0 = r0.F2()
            boolean r0 = r0.getIsRealMoneyOk()
            if (r0 != 0) goto L_0x00c4
        L_0x00b6:
            java.lang.String r0 = "sn.rmf"
            com.google.gson.JsonObject r0 = I(r0)
            r2.g(r10, r0)
            hf.i.H(r10)
            goto L_0x2226
        L_0x00c4:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "Show screen requirement missing: "
            r0.append(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            we.j.g(r5, r0)
            goto L_0x2226
        L_0x00da:
            boolean r4 = r8.C0(r3)
            if (r4 == 0) goto L_0x00e8
            com.pokerstars.casinog.fragments.i5 r0 = com.pokerstars.casinog.fragments.i5.i0()
            r0.onVerifyEmail(r10)
            return
        L_0x00e8:
            boolean r4 = r26.P()
            if (r4 == 0) goto L_0x00f7
            if (r0 == 0) goto L_0x00f7
            com.pokerstars.mpbba.api.Navigator$AnimationType r4 = com.pokerstars.mpbba.api.Navigator.AnimationType.SYMMETRIC
            com.pokerstars.mf.g3.f(r0, r4, r10)
            r4 = r10
            goto L_0x00f8
        L_0x00f7:
            r4 = r0
        L_0x00f8:
            com.google.gson.JsonObject r11 = r8.f38661b
            hf.i.f(r11)
            com.google.gson.JsonObject r11 = r8.f38661b
            java.lang.String r12 = "withNavBar"
            boolean r11 = com.pokerstars.mf.w1.p(r11, r12, r5)
            com.google.gson.JsonObject r12 = r8.f38661b
            java.lang.String r13 = "mode"
            java.lang.String r12 = com.pokerstars.mf.w1.z(r12, r13)
            java.lang.String r12 = we.p1.C(r12)
            com.pokerstars.mf.y6$b r12 = com.pokerstars.mf.y6.b.from(r12)
            com.google.gson.JsonObject r13 = r8.f38661b
            java.lang.String r14 = hf.i.f38600c
            r9 = 0
            long r9 = com.pokerstars.mf.w1.w(r13, r14, r9)
            java.lang.String r13 = r26.R()
            boolean r14 = android.text.TextUtils.isEmpty(r13)
            if (r14 != 0) goto L_0x012c
            ld.f0.N1(r13, r6)
        L_0x012c:
            r3.hashCode()
            int r13 = r3.hashCode()
            r19 = 2
            switch(r13) {
                case -2145452704: goto L_0x0e36;
                case -2118128128: goto L_0x0e2a;
                case -2116584071: goto L_0x0e1e;
                case -2116405339: goto L_0x0e12;
                case -2116371724: goto L_0x0e06;
                case -2116164393: goto L_0x0dfa;
                case -2086210305: goto L_0x0dee;
                case -2074605704: goto L_0x0de2;
                case -2063841598: goto L_0x0dd4;
                case -2039260713: goto L_0x0dc6;
                case -2038552289: goto L_0x0db8;
                case -2034453358: goto L_0x0daa;
                case -2030737029: goto L_0x0d9c;
                case -2004126779: goto L_0x0d8e;
                case -1995228149: goto L_0x0d80;
                case -1991703557: goto L_0x0d72;
                case -1988521358: goto L_0x0d64;
                case -1949205809: goto L_0x0d56;
                case -1931607108: goto L_0x0d48;
                case -1926580119: goto L_0x0d3a;
                case -1914494799: goto L_0x0d2c;
                case -1887412264: goto L_0x0d1e;
                case -1880158114: goto L_0x0d10;
                case -1847791990: goto L_0x0d02;
                case -1847720122: goto L_0x0cf4;
                case -1831213916: goto L_0x0ce6;
                case -1802403138: goto L_0x0cd8;
                case -1795658118: goto L_0x0cca;
                case -1790269453: goto L_0x0cbc;
                case -1736710857: goto L_0x0cae;
                case -1679530175: goto L_0x0ca0;
                case -1668190782: goto L_0x0c92;
                case -1652594008: goto L_0x0c84;
                case -1617479767: goto L_0x0c76;
                case -1605719455: goto L_0x0c68;
                case -1602296100: goto L_0x0c5a;
                case -1574732033: goto L_0x0c4c;
                case -1535756968: goto L_0x0c3e;
                case -1516885846: goto L_0x0c30;
                case -1503363258: goto L_0x0c22;
                case -1439134848: goto L_0x0c14;
                case -1432249429: goto L_0x0c06;
                case -1407525628: goto L_0x0bf8;
                case -1400212089: goto L_0x0bea;
                case -1383953087: goto L_0x0bdc;
                case -1366829071: goto L_0x0bce;
                case -1361614470: goto L_0x0bc0;
                case -1357093770: goto L_0x0bb2;
                case -1335958642: goto L_0x0ba4;
                case -1326639066: goto L_0x0b96;
                case -1293304785: goto L_0x0b88;
                case -1255840817: goto L_0x0b7a;
                case -1255483970: goto L_0x0b6c;
                case -1208385567: goto L_0x0b5e;
                case -1189564870: goto L_0x0b50;
                case -1188066088: goto L_0x0b42;
                case -1179031933: goto L_0x0b34;
                case -1179026922: goto L_0x0b26;
                case -1175329114: goto L_0x0b18;
                case -1170089865: goto L_0x0b0a;
                case -1162178963: goto L_0x0afc;
                case -1122967614: goto L_0x0aee;
                case -1121331589: goto L_0x0ae0;
                case -1120918111: goto L_0x0ad2;
                case -1090788352: goto L_0x0ac4;
                case -1057635050: goto L_0x0ab6;
                case -1040952259: goto L_0x0aa8;
                case -1024006383: goto L_0x0a9a;
                case -1014565172: goto L_0x0a8c;
                case -1006786558: goto L_0x0a7e;
                case -997474578: goto L_0x0a70;
                case -991310346: goto L_0x0a62;
                case -984232995: goto L_0x0a54;
                case -963109589: goto L_0x0a46;
                case -922981526: goto L_0x0a38;
                case -906062635: goto L_0x0a2a;
                case -899556093: goto L_0x0a1c;
                case -899553160: goto L_0x0a0e;
                case -899544200: goto L_0x0a00;
                case -899540470: goto L_0x09f2;
                case -892960612: goto L_0x09e4;
                case -875855306: goto L_0x09d6;
                case -861605423: goto L_0x09c8;
                case -844590397: goto L_0x09ba;
                case -841903443: goto L_0x09ac;
                case -828153778: goto L_0x099e;
                case -817964590: goto L_0x0990;
                case -806288887: goto L_0x0982;
                case -802759515: goto L_0x0974;
                case -789656463: goto L_0x0966;
                case -786995372: goto L_0x0958;
                case -781972578: goto L_0x094a;
                case -774223631: goto L_0x093c;
                case -756163217: goto L_0x092e;
                case -753159606: goto L_0x0920;
                case -752727889: goto L_0x0912;
                case -736520618: goto L_0x0904;
                case -726277130: goto L_0x08f6;
                case -693166694: goto L_0x08e8;
                case -685941046: goto L_0x08da;
                case -650824967: goto L_0x08cc;
                case -595918861: goto L_0x08be;
                case -568623812: goto L_0x08b0;
                case -530484741: goto L_0x08a2;
                case -513973923: goto L_0x0894;
                case -477745520: goto L_0x0886;
                case -467484514: goto L_0x0878;
                case -464115821: goto L_0x086a;
                case -431147002: goto L_0x085c;
                case -426636509: goto L_0x084e;
                case -387181501: goto L_0x0840;
                case -368442292: goto L_0x0832;
                case -361734017: goto L_0x0824;
                case -325452511: goto L_0x0816;
                case -320517864: goto L_0x0808;
                case -315177702: goto L_0x07fa;
                case -306397181: goto L_0x07ec;
                case -299633904: goto L_0x07de;
                case -278523070: goto L_0x07d0;
                case -276272004: goto L_0x07c2;
                case -247693984: goto L_0x07b4;
                case -236868416: goto L_0x07a6;
                case -236358844: goto L_0x0798;
                case -212476599: goto L_0x078a;
                case -170785341: goto L_0x077c;
                case -169434272: goto L_0x076e;
                case -167374519: goto L_0x0760;
                case -163194109: goto L_0x0752;
                case -159528164: goto L_0x0744;
                case -148556597: goto L_0x0736;
                case -104006912: goto L_0x0728;
                case -71384717: goto L_0x071a;
                case 15683729: goto L_0x070c;
                case 25707107: goto L_0x06fe;
                case 39344001: goto L_0x06f0;
                case 41948778: goto L_0x06e2;
                case 42950949: goto L_0x06d4;
                case 54191673: goto L_0x06c6;
                case 81924075: goto L_0x06b8;
                case 100743945: goto L_0x06aa;
                case 111306653: goto L_0x069c;
                case 124757867: goto L_0x068e;
                case 198985546: goto L_0x0680;
                case 237380924: goto L_0x0672;
                case 245597523: goto L_0x0664;
                case 255691399: goto L_0x0656;
                case 287988469: goto L_0x0648;
                case 332407955: goto L_0x063a;
                case 356679410: goto L_0x062c;
                case 397224712: goto L_0x061e;
                case 403203332: goto L_0x0610;
                case 419467367: goto L_0x0602;
                case 420770344: goto L_0x05f4;
                case 425651676: goto L_0x05e6;
                case 435532333: goto L_0x05d8;
                case 443279555: goto L_0x05ca;
                case 510020841: goto L_0x05bc;
                case 523734446: goto L_0x05ae;
                case 526994718: goto L_0x05a0;
                case 540222180: goto L_0x0592;
                case 540576621: goto L_0x0584;
                case 553339489: goto L_0x0576;
                case 555953812: goto L_0x0568;
                case 557298390: goto L_0x055a;
                case 561684475: goto L_0x054c;
                case 562758977: goto L_0x053e;
                case 586219475: goto L_0x0530;
                case 586664582: goto L_0x0522;
                case 590335245: goto L_0x0514;
                case 625024491: goto L_0x0506;
                case 625024492: goto L_0x04f8;
                case 625024493: goto L_0x04ea;
                case 657378045: goto L_0x04dc;
                case 677362497: goto L_0x04ce;
                case 759824718: goto L_0x04c0;
                case 772604687: goto L_0x04b2;
                case 780647050: goto L_0x04a4;
                case 833208248: goto L_0x0496;
                case 873928487: goto L_0x0488;
                case 878320459: goto L_0x047a;
                case 905665660: goto L_0x046c;
                case 963441001: goto L_0x045e;
                case 989802256: goto L_0x0450;
                case 1002860099: goto L_0x0442;
                case 1039138352: goto L_0x0434;
                case 1039144616: goto L_0x0426;
                case 1052349061: goto L_0x0418;
                case 1073438293: goto L_0x040a;
                case 1087356023: goto L_0x03fc;
                case 1090811711: goto L_0x03ee;
                case 1095693864: goto L_0x03e0;
                case 1139359111: goto L_0x03d2;
                case 1166279971: goto L_0x03c4;
                case 1182815107: goto L_0x03b6;
                case 1192181827: goto L_0x03a8;
                case 1203964779: goto L_0x039a;
                case 1272086609: goto L_0x038c;
                case 1280440298: goto L_0x037e;
                case 1284641533: goto L_0x0370;
                case 1310001049: goto L_0x0362;
                case 1328596752: goto L_0x0354;
                case 1330351928: goto L_0x0346;
                case 1358858682: goto L_0x0338;
                case 1421462706: goto L_0x032a;
                case 1444445810: goto L_0x031c;
                case 1452965455: goto L_0x030e;
                case 1455688407: goto L_0x0300;
                case 1458256612: goto L_0x02f2;
                case 1467182099: goto L_0x02e4;
                case 1507398527: goto L_0x02d6;
                case 1523123153: goto L_0x02c8;
                case 1607363812: goto L_0x02ba;
                case 1652405355: goto L_0x02ac;
                case 1656981287: goto L_0x029e;
                case 1667629161: goto L_0x0290;
                case 1723297221: goto L_0x0282;
                case 1755819356: goto L_0x0274;
                case 1765971148: goto L_0x0266;
                case 1772742776: goto L_0x0258;
                case 1794954301: goto L_0x024a;
                case 1808868359: goto L_0x023c;
                case 1815507653: goto L_0x022e;
                case 1819350267: goto L_0x0220;
                case 1834637032: goto L_0x0212;
                case 1840694405: goto L_0x0204;
                case 1864760223: goto L_0x01f6;
                case 1880408228: goto L_0x01e8;
                case 1904349209: goto L_0x01da;
                case 1911223556: goto L_0x01cc;
                case 1932314040: goto L_0x01be;
                case 1954833167: goto L_0x01b0;
                case 1954900590: goto L_0x01a3;
                case 1959533496: goto L_0x0196;
                case 2006592568: goto L_0x0189;
                case 2011690402: goto L_0x017c;
                case 2038606347: goto L_0x016f;
                case 2044408501: goto L_0x0162;
                case 2103724860: goto L_0x0155;
                case 2145358468: goto L_0x0148;
                case 2146473689: goto L_0x013b;
                default: goto L_0x0138;
            }
        L_0x0138:
            r13 = -1
            goto L_0x0e41
        L_0x013b:
            java.lang.String r13 = "sn.menu-history"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0144
            goto L_0x0138
        L_0x0144:
            r13 = 239(0xef, float:3.35E-43)
            goto L_0x0e41
        L_0x0148:
            java.lang.String r13 = "sn.prompt-justify-geo-location"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0151
            goto L_0x0138
        L_0x0151:
            r13 = 238(0xee, float:3.34E-43)
            goto L_0x0e41
        L_0x0155:
            java.lang.String r13 = "sn.migrate-to-poker"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x015e
            goto L_0x0138
        L_0x015e:
            r13 = 237(0xed, float:3.32E-43)
            goto L_0x0e41
        L_0x0162:
            java.lang.String r13 = "sn.restrict-playing-timelimit-extended"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x016b
            goto L_0x0138
        L_0x016b:
            r13 = 236(0xec, float:3.31E-43)
            goto L_0x0e41
        L_0x016f:
            java.lang.String r13 = "sn.deposit"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0178
            goto L_0x0138
        L_0x0178:
            r13 = 235(0xeb, float:3.3E-43)
            goto L_0x0e41
        L_0x017c:
            java.lang.String r13 = "sn.mystars"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0185
            goto L_0x0138
        L_0x0185:
            r13 = 234(0xea, float:3.28E-43)
            goto L_0x0e41
        L_0x0189:
            java.lang.String r13 = "sn.accept.eula"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0192
            goto L_0x0138
        L_0x0192:
            r13 = 233(0xe9, float:3.27E-43)
            goto L_0x0e41
        L_0x0196:
            java.lang.String r13 = "sn.migrate-playstore"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x019f
            goto L_0x0138
        L_0x019f:
            r13 = 232(0xe8, float:3.25E-43)
            goto L_0x0e41
        L_0x01a3:
            java.lang.String r13 = "sn.contact.support"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x01ac
            goto L_0x0138
        L_0x01ac:
            r13 = 231(0xe7, float:3.24E-43)
            goto L_0x0e41
        L_0x01b0:
            java.lang.String r13 = "sn.tournament.inplayhorizontal"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x01ba
            goto L_0x0138
        L_0x01ba:
            r13 = 230(0xe6, float:3.22E-43)
            goto L_0x0e41
        L_0x01be:
            java.lang.String r13 = "sn.feedback"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x01c8
            goto L_0x0138
        L_0x01c8:
            r13 = 229(0xe5, float:3.21E-43)
            goto L_0x0e41
        L_0x01cc:
            java.lang.String r13 = "sn.set-poker-playing-time-limit-settings"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x01d6
            goto L_0x0138
        L_0x01d6:
            r13 = 228(0xe4, float:3.2E-43)
            goto L_0x0e41
        L_0x01da:
            java.lang.String r13 = "sn.login-security-settings"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x01e4
            goto L_0x0138
        L_0x01e4:
            r13 = 227(0xe3, float:3.18E-43)
            goto L_0x0e41
        L_0x01e8:
            java.lang.String r13 = "sn.burger-menu"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x01f2
            goto L_0x0138
        L_0x01f2:
            r13 = 226(0xe2, float:3.17E-43)
            goto L_0x0e41
        L_0x01f6:
            java.lang.String r13 = "sn.revalidation"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0200
            goto L_0x0138
        L_0x0200:
            r13 = 225(0xe1, float:3.15E-43)
            goto L_0x0e41
        L_0x0204:
            java.lang.String r13 = "sn.chests"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x020e
            goto L_0x0138
        L_0x020e:
            r13 = 224(0xe0, float:3.14E-43)
            goto L_0x0e41
        L_0x0212:
            java.lang.String r13 = "sn.casino"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x021c
            goto L_0x0138
        L_0x021c:
            r13 = 223(0xdf, float:3.12E-43)
            goto L_0x0e41
        L_0x0220:
            java.lang.String r13 = "sn.accumulated-buyin-limit"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x022a
            goto L_0x0138
        L_0x022a:
            r13 = 222(0xde, float:3.11E-43)
            goto L_0x0e41
        L_0x022e:
            java.lang.String r13 = "sn.wizard-sit-n-go"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0238
            goto L_0x0138
        L_0x0238:
            r13 = 221(0xdd, float:3.1E-43)
            goto L_0x0e41
        L_0x023c:
            java.lang.String r13 = "sn.prompt-migrate-source-app"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0246
            goto L_0x0138
        L_0x0246:
            r13 = 220(0xdc, float:3.08E-43)
            goto L_0x0e41
        L_0x024a:
            java.lang.String r13 = "sn.restrict-withdrawal-cancellation"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0254
            goto L_0x0138
        L_0x0254:
            r13 = 219(0xdb, float:3.07E-43)
            goto L_0x0e41
        L_0x0258:
            java.lang.String r13 = "sn.set-gaming-limits"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0262
            goto L_0x0138
        L_0x0262:
            r13 = 218(0xda, float:3.05E-43)
            goto L_0x0e41
        L_0x0266:
            java.lang.String r13 = "sn.verify-account"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0270
            goto L_0x0138
        L_0x0270:
            r13 = 217(0xd9, float:3.04E-43)
            goto L_0x0e41
        L_0x0274:
            java.lang.String r13 = "sn.change.sports.limits"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x027e
            goto L_0x0138
        L_0x027e:
            r13 = 216(0xd8, float:3.03E-43)
            goto L_0x0e41
        L_0x0282:
            java.lang.String r13 = "sn.sportsrules"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x028c
            goto L_0x0138
        L_0x028c:
            r13 = 215(0xd7, float:3.01E-43)
            goto L_0x0e41
        L_0x0290:
            java.lang.String r13 = "sn.caon_unsupported_province"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x029a
            goto L_0x0138
        L_0x029a:
            r13 = 214(0xd6, float:3.0E-43)
            goto L_0x0e41
        L_0x029e:
            java.lang.String r13 = "sn.casino.bonus.game"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x02a8
            goto L_0x0138
        L_0x02a8:
            r13 = 213(0xd5, float:2.98E-43)
            goto L_0x0e41
        L_0x02ac:
            java.lang.String r13 = "sn.prompt-migrate-success"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x02b6
            goto L_0x0138
        L_0x02b6:
            r13 = 212(0xd4, float:2.97E-43)
            goto L_0x0e41
        L_0x02ba:
            java.lang.String r13 = "sn.pending.funds"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x02c4
            goto L_0x0138
        L_0x02c4:
            r13 = 211(0xd3, float:2.96E-43)
            goto L_0x0e41
        L_0x02c8:
            java.lang.String r13 = "sn.instant.spins"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x02d2
            goto L_0x0138
        L_0x02d2:
            r13 = 210(0xd2, float:2.94E-43)
            goto L_0x0e41
        L_0x02d6:
            java.lang.String r13 = "sn.instant.bonus"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x02e0
            goto L_0x0138
        L_0x02e0:
            r13 = 209(0xd1, float:2.93E-43)
            goto L_0x0e41
        L_0x02e4:
            java.lang.String r13 = "sn.change.deposit.limits"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x02ee
            goto L_0x0138
        L_0x02ee:
            r13 = 208(0xd0, float:2.91E-43)
            goto L_0x0e41
        L_0x02f2:
            java.lang.String r13 = "sn.poker-progressive"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x02fc
            goto L_0x0138
        L_0x02fc:
            r13 = 207(0xcf, float:2.9E-43)
            goto L_0x0e41
        L_0x0300:
            java.lang.String r13 = "sn.unsupported-play-store-state"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x030a
            goto L_0x0138
        L_0x030a:
            r13 = 206(0xce, float:2.89E-43)
            goto L_0x0e41
        L_0x030e:
            java.lang.String r13 = "sn.settings-business-events"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0318
            goto L_0x0138
        L_0x0318:
            r13 = 205(0xcd, float:2.87E-43)
            goto L_0x0e41
        L_0x031c:
            java.lang.String r13 = "sn.poker-commission"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0326
            goto L_0x0138
        L_0x0326:
            r13 = 204(0xcc, float:2.86E-43)
            goto L_0x0e41
        L_0x032a:
            java.lang.String r13 = "sn.live_person_auth"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0334
            goto L_0x0138
        L_0x0334:
            r13 = 203(0xcb, float:2.84E-43)
            goto L_0x0e41
        L_0x0338:
            java.lang.String r13 = "sn.web-info"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0342
            goto L_0x0138
        L_0x0342:
            r13 = 202(0xca, float:2.83E-43)
            goto L_0x0e41
        L_0x0346:
            java.lang.String r13 = "sn.change.poker.table.limits"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0350
            goto L_0x0138
        L_0x0350:
            r13 = 201(0xc9, float:2.82E-43)
            goto L_0x0e41
        L_0x0354:
            java.lang.String r13 = "sn.menu-personal-details"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x035e
            goto L_0x0138
        L_0x035e:
            r13 = 200(0xc8, float:2.8E-43)
            goto L_0x0e41
        L_0x0362:
            java.lang.String r13 = "sn.automaticwithdrawlimit"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x036c
            goto L_0x0138
        L_0x036c:
            r13 = 199(0xc7, float:2.79E-43)
            goto L_0x0e41
        L_0x0370:
            java.lang.String r13 = "sn.weak-password"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x037a
            goto L_0x0138
        L_0x037a:
            r13 = 198(0xc6, float:2.77E-43)
            goto L_0x0e41
        L_0x037e:
            java.lang.String r13 = "sn.stars-crm-post-login"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0388
            goto L_0x0138
        L_0x0388:
            r13 = 197(0xc5, float:2.76E-43)
            goto L_0x0e41
        L_0x038c:
            java.lang.String r13 = "sn.native.signup.provinces"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0396
            goto L_0x0138
        L_0x0396:
            r13 = 196(0xc4, float:2.75E-43)
            goto L_0x0e41
        L_0x039a:
            java.lang.String r13 = "sn.mpc-issued"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x03a4
            goto L_0x0138
        L_0x03a4:
            r13 = 195(0xc3, float:2.73E-43)
            goto L_0x0e41
        L_0x03a8:
            java.lang.String r13 = "sn.change.exclusion"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x03b2
            goto L_0x0138
        L_0x03b2:
            r13 = 194(0xc2, float:2.72E-43)
            goto L_0x0e41
        L_0x03b6:
            java.lang.String r13 = "sn.eula-info"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x03c0
            goto L_0x0138
        L_0x03c0:
            r13 = 193(0xc1, float:2.7E-43)
            goto L_0x0e41
        L_0x03c4:
            java.lang.String r13 = "sn.restrict-volume-of-bets"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x03ce
            goto L_0x0138
        L_0x03ce:
            r13 = 192(0xc0, float:2.69E-43)
            goto L_0x0e41
        L_0x03d2:
            java.lang.String r13 = "sn.env-switch"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x03dc
            goto L_0x0138
        L_0x03dc:
            r13 = 191(0xbf, float:2.68E-43)
            goto L_0x0e41
        L_0x03e0:
            java.lang.String r13 = "sn.games.search"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x03ea
            goto L_0x0138
        L_0x03ea:
            r13 = 190(0xbe, float:2.66E-43)
            goto L_0x0e41
        L_0x03ee:
            java.lang.String r13 = "sn.menu-login-security"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x03f8
            goto L_0x0138
        L_0x03f8:
            r13 = 189(0xbd, float:2.65E-43)
            goto L_0x0e41
        L_0x03fc:
            java.lang.String r13 = "sn.prompt-migrate-ruso"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0406
            goto L_0x0138
        L_0x0406:
            r13 = 188(0xbc, float:2.63E-43)
            goto L_0x0e41
        L_0x040a:
            java.lang.String r13 = "sn.tournament.tickets"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0414
            goto L_0x0138
        L_0x0414:
            r13 = 187(0xbb, float:2.62E-43)
            goto L_0x0e41
        L_0x0418:
            java.lang.String r13 = "sn.settings-time-bank"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0422
            goto L_0x0138
        L_0x0422:
            r13 = 186(0xba, float:2.6E-43)
            goto L_0x0e41
        L_0x0426:
            java.lang.String r13 = "sn.cashout"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0430
            goto L_0x0138
        L_0x0430:
            r13 = 185(0xb9, float:2.59E-43)
            goto L_0x0e41
        L_0x0434:
            java.lang.String r13 = "sn.cashier"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x043e
            goto L_0x0138
        L_0x043e:
            r13 = 184(0xb8, float:2.58E-43)
            goto L_0x0e41
        L_0x0442:
            java.lang.String r13 = "sn.change.language"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x044c
            goto L_0x0138
        L_0x044c:
            r13 = 183(0xb7, float:2.56E-43)
            goto L_0x0e41
        L_0x0450:
            java.lang.String r13 = "sn.poker-rules"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x045a
            goto L_0x0138
        L_0x045a:
            r13 = 182(0xb6, float:2.55E-43)
            goto L_0x0e41
        L_0x045e:
            java.lang.String r13 = "sn.casinoraces.leaderboard"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0468
            goto L_0x0138
        L_0x0468:
            r13 = 181(0xb5, float:2.54E-43)
            goto L_0x0e41
        L_0x046c:
            java.lang.String r13 = "sn.native.signup"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0476
            goto L_0x0138
        L_0x0476:
            r13 = 180(0xb4, float:2.52E-43)
            goto L_0x0e41
        L_0x047a:
            java.lang.String r13 = "sn.cross-operator-inactive-status"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0484
            goto L_0x0138
        L_0x0484:
            r13 = 179(0xb3, float:2.51E-43)
            goto L_0x0e41
        L_0x0488:
            java.lang.String r13 = "sn.join.club"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0492
            goto L_0x0138
        L_0x0492:
            r13 = 178(0xb2, float:2.5E-43)
            goto L_0x0e41
        L_0x0496:
            java.lang.String r13 = "sn.confirm-limits"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x04a0
            goto L_0x0138
        L_0x04a0:
            r13 = 177(0xb1, float:2.48E-43)
            goto L_0x0e41
        L_0x04a4:
            java.lang.String r13 = "sn.revalidation.sms"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x04ae
            goto L_0x0138
        L_0x04ae:
            r13 = 176(0xb0, float:2.47E-43)
            goto L_0x0e41
        L_0x04b2:
            java.lang.String r13 = "sn.casinorules"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x04bc
            goto L_0x0138
        L_0x04bc:
            r13 = 175(0xaf, float:2.45E-43)
            goto L_0x0e41
        L_0x04c0:
            java.lang.String r13 = "sn.help-center"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x04ca
            goto L_0x0138
        L_0x04ca:
            r13 = 174(0xae, float:2.44E-43)
            goto L_0x0e41
        L_0x04ce:
            java.lang.String r13 = "sn.online-gaming-regulation"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x04d8
            goto L_0x0138
        L_0x04d8:
            r13 = 173(0xad, float:2.42E-43)
            goto L_0x0e41
        L_0x04dc:
            java.lang.String r13 = "sn.rg-history-audit"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x04e6
            goto L_0x0138
        L_0x04e6:
            r13 = 172(0xac, float:2.41E-43)
            goto L_0x0e41
        L_0x04ea:
            java.lang.String r13 = "sn.native.wizard.signup.page3"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x04f4
            goto L_0x0138
        L_0x04f4:
            r13 = 171(0xab, float:2.4E-43)
            goto L_0x0e41
        L_0x04f8:
            java.lang.String r13 = "sn.native.wizard.signup.page2"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0502
            goto L_0x0138
        L_0x0502:
            r13 = 170(0xaa, float:2.38E-43)
            goto L_0x0e41
        L_0x0506:
            java.lang.String r13 = "sn.native.wizard.signup.page1"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0510
            goto L_0x0138
        L_0x0510:
            r13 = 169(0xa9, float:2.37E-43)
            goto L_0x0e41
        L_0x0514:
            java.lang.String r13 = "sn.bank-id-validation"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x051e
            goto L_0x0138
        L_0x051e:
            r13 = 168(0xa8, float:2.35E-43)
            goto L_0x0e41
        L_0x0522:
            java.lang.String r13 = "sn.games.control.center"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x052c
            goto L_0x0138
        L_0x052c:
            r13 = 167(0xa7, float:2.34E-43)
            goto L_0x0e41
        L_0x0530:
            java.lang.String r13 = "sn.freemium"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x053a
            goto L_0x0138
        L_0x053a:
            r13 = 166(0xa6, float:2.33E-43)
            goto L_0x0e41
        L_0x053e:
            java.lang.String r13 = "sn.account.history.statement"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0548
            goto L_0x0138
        L_0x0548:
            r13 = 165(0xa5, float:2.31E-43)
            goto L_0x0e41
        L_0x054c:
            java.lang.String r13 = "sn.migration"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0556
            goto L_0x0138
        L_0x0556:
            r13 = 164(0xa4, float:2.3E-43)
            goto L_0x0e41
        L_0x055a:
            java.lang.String r13 = "sn.games-automation"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0564
            goto L_0x0138
        L_0x0564:
            r13 = 163(0xa3, float:2.28E-43)
            goto L_0x0e41
        L_0x0568:
            java.lang.String r13 = "sn.prompt-fsb-play-or-not"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0572
            goto L_0x0138
        L_0x0572:
            r13 = 162(0xa2, float:2.27E-43)
            goto L_0x0e41
        L_0x0576:
            java.lang.String r13 = "sn.tournament.rebuy"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0580
            goto L_0x0138
        L_0x0580:
            r13 = 161(0xa1, float:2.26E-43)
            goto L_0x0e41
        L_0x0584:
            java.lang.String r13 = "sn.instant.mgtickets"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x058e
            goto L_0x0138
        L_0x058e:
            r13 = 160(0xa0, float:2.24E-43)
            goto L_0x0e41
        L_0x0592:
            java.lang.String r13 = "sn.change.timezone"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x059c
            goto L_0x0138
        L_0x059c:
            r13 = 159(0x9f, float:2.23E-43)
            goto L_0x0e41
        L_0x05a0:
            java.lang.String r13 = "sn.sports-settings"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x05aa
            goto L_0x0138
        L_0x05aa:
            r13 = 158(0x9e, float:2.21E-43)
            goto L_0x0e41
        L_0x05ae:
            java.lang.String r13 = "sn.prompt-panic-acknowledgement"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x05b8
            goto L_0x0138
        L_0x05b8:
            r13 = 157(0x9d, float:2.2E-43)
            goto L_0x0e41
        L_0x05bc:
            java.lang.String r13 = "sn.forgot.pass"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x05c6
            goto L_0x0138
        L_0x05c6:
            r13 = 156(0x9c, float:2.19E-43)
            goto L_0x0e41
        L_0x05ca:
            java.lang.String r13 = "sn.casino.lobbybar"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x05d4
            goto L_0x0138
        L_0x05d4:
            r13 = 155(0x9b, float:2.17E-43)
            goto L_0x0e41
        L_0x05d8:
            java.lang.String r13 = "sn.privacy-center"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x05e2
            goto L_0x0138
        L_0x05e2:
            r13 = 154(0x9a, float:2.16E-43)
            goto L_0x0e41
        L_0x05e6:
            java.lang.String r13 = "sn.session-summary"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x05f0
            goto L_0x0138
        L_0x05f0:
            r13 = 153(0x99, float:2.14E-43)
            goto L_0x0e41
        L_0x05f4:
            java.lang.String r13 = "sn.branded.lobby/wizard-results"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x05fe
            goto L_0x0138
        L_0x05fe:
            r13 = 152(0x98, float:2.13E-43)
            goto L_0x0e41
        L_0x0602:
            java.lang.String r13 = "sn.privacypolicy"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x060c
            goto L_0x0138
        L_0x060c:
            r13 = 151(0x97, float:2.12E-43)
            goto L_0x0e41
        L_0x0610:
            java.lang.String r13 = "sn.privacy-banner"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x061a
            goto L_0x0138
        L_0x061a:
            r13 = 150(0x96, float:2.1E-43)
            goto L_0x0e41
        L_0x061e:
            java.lang.String r13 = "sn.chest.opening.game"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0628
            goto L_0x0138
        L_0x0628:
            r13 = 149(0x95, float:2.09E-43)
            goto L_0x0e41
        L_0x062c:
            java.lang.String r13 = "sn.promo.rewards"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0636
            goto L_0x0138
        L_0x0636:
            r13 = 148(0x94, float:2.07E-43)
            goto L_0x0e41
        L_0x063a:
            java.lang.String r13 = "sn.close_account"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0644
            goto L_0x0138
        L_0x0644:
            r13 = 147(0x93, float:2.06E-43)
            goto L_0x0e41
        L_0x0648:
            java.lang.String r13 = "sn.live_person"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0652
            goto L_0x0138
        L_0x0652:
            r13 = 146(0x92, float:2.05E-43)
            goto L_0x0e41
        L_0x0656:
            java.lang.String r13 = "sn.prompt-multi-state"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0660
            goto L_0x0138
        L_0x0660:
            r13 = 145(0x91, float:2.03E-43)
            goto L_0x0e41
        L_0x0664:
            java.lang.String r13 = "sn.fingerprint.activation"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x066e
            goto L_0x0138
        L_0x066e:
            r13 = 144(0x90, float:2.02E-43)
            goto L_0x0e41
        L_0x0672:
            java.lang.String r13 = "sn.session-summary-notification"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x067c
            goto L_0x0138
        L_0x067c:
            r13 = 143(0x8f, float:2.0E-43)
            goto L_0x0e41
        L_0x0680:
            java.lang.String r13 = "sn.balances"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x068a
            goto L_0x0138
        L_0x068a:
            r13 = 142(0x8e, float:1.99E-43)
            goto L_0x0e41
        L_0x068e:
            java.lang.String r13 = "sn.account-strong-auth"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0698
            goto L_0x0138
        L_0x0698:
            r13 = 141(0x8d, float:1.98E-43)
            goto L_0x0e41
        L_0x069c:
            java.lang.String r13 = "sn.pin-disable"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x06a6
            goto L_0x0138
        L_0x06a6:
            r13 = 140(0x8c, float:1.96E-43)
            goto L_0x0e41
        L_0x06aa:
            java.lang.String r13 = "sn.casino.session.reminder.notification"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x06b4
            goto L_0x0138
        L_0x06b4:
            r13 = 139(0x8b, float:1.95E-43)
            goto L_0x0e41
        L_0x06b8:
            java.lang.String r13 = "sn.tourn-playing-history"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x06c2
            goto L_0x0138
        L_0x06c2:
            r13 = 138(0x8a, float:1.93E-43)
            goto L_0x0e41
        L_0x06c6:
            java.lang.String r13 = "sn.verify-account-idscan"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x06d0
            goto L_0x0138
        L_0x06d0:
            r13 = 137(0x89, float:1.92E-43)
            goto L_0x0e41
        L_0x06d4:
            java.lang.String r13 = "sn.release.bonus"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x06de
            goto L_0x0138
        L_0x06de:
            r13 = 136(0x88, float:1.9E-43)
            goto L_0x0e41
        L_0x06e2:
            java.lang.String r13 = "sn.sports.freebets"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x06ec
            goto L_0x0138
        L_0x06ec:
            r13 = 135(0x87, float:1.89E-43)
            goto L_0x0e41
        L_0x06f0:
            java.lang.String r13 = "sn.menu-responsible-gaming"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x06fa
            goto L_0x0138
        L_0x06fa:
            r13 = 134(0x86, float:1.88E-43)
            goto L_0x0e41
        L_0x06fe:
            java.lang.String r13 = "sn.change.phone"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0708
            goto L_0x0138
        L_0x0708:
            r13 = 133(0x85, float:1.86E-43)
            goto L_0x0e41
        L_0x070c:
            java.lang.String r13 = "sn.change.email"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0716
            goto L_0x0138
        L_0x0716:
            r13 = 132(0x84, float:1.85E-43)
            goto L_0x0e41
        L_0x071a:
            java.lang.String r13 = "sn.tournament.prizes"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0724
            goto L_0x0138
        L_0x0724:
            r13 = 131(0x83, float:1.84E-43)
            goto L_0x0e41
        L_0x0728:
            java.lang.String r13 = "sn.restrict-spend"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0732
            goto L_0x0138
        L_0x0732:
            r13 = 130(0x82, float:1.82E-43)
            goto L_0x0e41
        L_0x0736:
            java.lang.String r13 = "sn.avc-validation"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0740
            goto L_0x0138
        L_0x0740:
            r13 = 129(0x81, float:1.81E-43)
            goto L_0x0e41
        L_0x0744:
            java.lang.String r13 = "sn.menu-help"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x074e
            goto L_0x0138
        L_0x074e:
            r13 = 128(0x80, float:1.794E-43)
            goto L_0x0e41
        L_0x0752:
            java.lang.String r13 = "sn.prompt-unsupported-state"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x075c
            goto L_0x0138
        L_0x075c:
            r13 = 127(0x7f, float:1.78E-43)
            goto L_0x0e41
        L_0x0760:
            java.lang.String r13 = "sn.leaderboards"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x076a
            goto L_0x0138
        L_0x076a:
            r13 = 126(0x7e, float:1.77E-43)
            goto L_0x0e41
        L_0x076e:
            java.lang.String r13 = "sn.share-app"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0778
            goto L_0x0138
        L_0x0778:
            r13 = 125(0x7d, float:1.75E-43)
            goto L_0x0e41
        L_0x077c:
            java.lang.String r13 = "sn.player-guide"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0786
            goto L_0x0138
        L_0x0786:
            r13 = 124(0x7c, float:1.74E-43)
            goto L_0x0e41
        L_0x078a:
            java.lang.String r13 = "sn.cookiepolicy"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0794
            goto L_0x0138
        L_0x0794:
            r13 = 123(0x7b, float:1.72E-43)
            goto L_0x0e41
        L_0x0798:
            java.lang.String r13 = "sn.whatsnew"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x07a2
            goto L_0x0138
        L_0x07a2:
            r13 = 122(0x7a, float:1.71E-43)
            goto L_0x0e41
        L_0x07a6:
            java.lang.String r13 = "sn.exchange-rules"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x07b0
            goto L_0x0138
        L_0x07b0:
            r13 = 121(0x79, float:1.7E-43)
            goto L_0x0e41
        L_0x07b4:
            java.lang.String r13 = "sn.sms-validation"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x07be
            goto L_0x0138
        L_0x07be:
            r13 = 120(0x78, float:1.68E-43)
            goto L_0x0e41
        L_0x07c2:
            java.lang.String r13 = "sn.change.pass"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x07cc
            goto L_0x0138
        L_0x07cc:
            r13 = 119(0x77, float:1.67E-43)
            goto L_0x0e41
        L_0x07d0:
            java.lang.String r13 = "sn.poker-game-info"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x07da
            goto L_0x0138
        L_0x07da:
            r13 = 118(0x76, float:1.65E-43)
            goto L_0x0e41
        L_0x07de:
            java.lang.String r13 = "sn.casino.session.reminder"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x07e8
            goto L_0x0138
        L_0x07e8:
            r13 = 117(0x75, float:1.64E-43)
            goto L_0x0e41
        L_0x07ec:
            java.lang.String r13 = "sn.restrict-daily-login-time"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x07f6
            goto L_0x0138
        L_0x07f6:
            r13 = 116(0x74, float:1.63E-43)
            goto L_0x0e41
        L_0x07fa:
            java.lang.String r13 = "sn.verify-account-complete"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0804
            goto L_0x0138
        L_0x0804:
            r13 = 115(0x73, float:1.61E-43)
            goto L_0x0e41
        L_0x0808:
            java.lang.String r13 = "sn.chest.opening"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0812
            goto L_0x0138
        L_0x0812:
            r13 = 114(0x72, float:1.6E-43)
            goto L_0x0e41
        L_0x0816:
            java.lang.String r13 = "sn.tournament.inplayvertical"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0820
            goto L_0x0138
        L_0x0820:
            r13 = 113(0x71, float:1.58E-43)
            goto L_0x0e41
        L_0x0824:
            java.lang.String r13 = "sn.change.starspin"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x082e
            goto L_0x0138
        L_0x082e:
            r13 = 112(0x70, float:1.57E-43)
            goto L_0x0e41
        L_0x0832:
            java.lang.String r13 = "sn.net.deposit.limits"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x083c
            goto L_0x0138
        L_0x083c:
            r13 = 111(0x6f, float:1.56E-43)
            goto L_0x0e41
        L_0x0840:
            java.lang.String r13 = "sn.poker-powerpath"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x084a
            goto L_0x0138
        L_0x084a:
            r13 = 110(0x6e, float:1.54E-43)
            goto L_0x0e41
        L_0x084e:
            java.lang.String r13 = "sn.tournament.detail"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0858
            goto L_0x0138
        L_0x0858:
            r13 = 109(0x6d, float:1.53E-43)
            goto L_0x0e41
        L_0x085c:
            java.lang.String r13 = "sn.casino.game.card"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0866
            goto L_0x0138
        L_0x0866:
            r13 = 108(0x6c, float:1.51E-43)
            goto L_0x0e41
        L_0x086a:
            java.lang.String r13 = "sn.responsible-gaming-message"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0874
            goto L_0x0138
        L_0x0874:
            r13 = 107(0x6b, float:1.5E-43)
            goto L_0x0e41
        L_0x0878:
            java.lang.String r13 = "sn.sports.bonus.cash"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0882
            goto L_0x0138
        L_0x0882:
            r13 = 106(0x6a, float:1.49E-43)
            goto L_0x0e41
        L_0x0886:
            java.lang.String r13 = "sn.tournament.blinds"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0890
            goto L_0x0138
        L_0x0890:
            r13 = 105(0x69, float:1.47E-43)
            goto L_0x0e41
        L_0x0894:
            java.lang.String r13 = "sn.tournament.add-on"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x089e
            goto L_0x0138
        L_0x089e:
            r13 = 104(0x68, float:1.46E-43)
            goto L_0x0e41
        L_0x08a2:
            java.lang.String r13 = "sn.verify-email"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x08ac
            goto L_0x0138
        L_0x08ac:
            r13 = 103(0x67, float:1.44E-43)
            goto L_0x0e41
        L_0x08b0:
            java.lang.String r13 = "sn.settings-betting-buttons"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x08ba
            goto L_0x0138
        L_0x08ba:
            r13 = 102(0x66, float:1.43E-43)
            goto L_0x0e41
        L_0x08be:
            java.lang.String r13 = "sn.restrict-max-playing-time"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x08c8
            goto L_0x0138
        L_0x08c8:
            r13 = 101(0x65, float:1.42E-43)
            goto L_0x0e41
        L_0x08cc:
            java.lang.String r13 = "sn.prompt-migrate-state"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x08d6
            goto L_0x0138
        L_0x08d6:
            r13 = 100
            goto L_0x0e41
        L_0x08da:
            java.lang.String r13 = "sn.change.tourney.buyin.limits"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x08e4
            goto L_0x0138
        L_0x08e4:
            r13 = 99
            goto L_0x0e41
        L_0x08e8:
            java.lang.String r13 = "sn.account"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x08f2
            goto L_0x0138
        L_0x08f2:
            r13 = 98
            goto L_0x0e41
        L_0x08f6:
            java.lang.String r13 = "sn.see-more-games"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0900
            goto L_0x0138
        L_0x0900:
            r13 = 97
            goto L_0x0e41
        L_0x0904:
            java.lang.String r13 = "sn.settings"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x090e
            goto L_0x0138
        L_0x090e:
            r13 = 96
            goto L_0x0e41
        L_0x0912:
            java.lang.String r13 = "sn.contact.live-support"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x091c
            goto L_0x0138
        L_0x091c:
            r13 = 95
            goto L_0x0e41
        L_0x0920:
            java.lang.String r13 = "sn.hand-playing-history"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x092a
            goto L_0x0138
        L_0x092a:
            r13 = 94
            goto L_0x0e41
        L_0x092e:
            java.lang.String r13 = "sn.homegames"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0938
            goto L_0x0138
        L_0x0938:
            r13 = 93
            goto L_0x0e41
        L_0x093c:
            java.lang.String r13 = "sn.async-confirm-account-details"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0946
            goto L_0x0138
        L_0x0946:
            r13 = 92
            goto L_0x0e41
        L_0x094a:
            java.lang.String r13 = "sn.connected.accounts"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0954
            goto L_0x0138
        L_0x0954:
            r13 = 91
            goto L_0x0e41
        L_0x0958:
            java.lang.String r13 = "sn.newgames"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0962
            goto L_0x0138
        L_0x0962:
            r13 = 90
            goto L_0x0e41
        L_0x0966:
            java.lang.String r13 = "sn.settings-general"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0970
            goto L_0x0138
        L_0x0970:
            r13 = 89
            goto L_0x0e41
        L_0x0974:
            java.lang.String r13 = "sn.enter.starscode"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x097e
            goto L_0x0138
        L_0x097e:
            r13 = 88
            goto L_0x0e41
        L_0x0982:
            java.lang.String r13 = "sn.settings-app-information"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x098c
            goto L_0x0138
        L_0x098c:
            r13 = 87
            goto L_0x0e41
        L_0x0990:
            java.lang.String r13 = "sn.responsiblegaming"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x099a
            goto L_0x0138
        L_0x099a:
            r13 = 86
            goto L_0x0e41
        L_0x099e:
            java.lang.String r13 = "sn.prompt-confirm-state"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x09a8
            goto L_0x0138
        L_0x09a8:
            r13 = 85
            goto L_0x0e41
        L_0x09ac:
            java.lang.String r13 = "sn.settings-leaderboards"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x09b6
            goto L_0x0138
        L_0x09b6:
            r13 = 84
            goto L_0x0e41
        L_0x09ba:
            java.lang.String r13 = "sn.reset.pass"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x09c4
            goto L_0x0138
        L_0x09c4:
            r13 = 83
            goto L_0x0e41
        L_0x09c8:
            java.lang.String r13 = "sn.security-account-balances"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x09d2
            goto L_0x0138
        L_0x09d2:
            r13 = 82
            goto L_0x0e41
        L_0x09d6:
            java.lang.String r13 = "sn.tourn-money"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x09e0
            goto L_0x0138
        L_0x09e0:
            r13 = 81
            goto L_0x0e41
        L_0x09e4:
            java.lang.String r13 = "sn.branded.lobby/search-mtt"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x09ee
            goto L_0x0138
        L_0x09ee:
            r13 = 80
            goto L_0x0e41
        L_0x09f2:
            java.lang.String r13 = "sn.vip"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x09fc
            goto L_0x0138
        L_0x09fc:
            r13 = 79
            goto L_0x0e41
        L_0x0a00:
            java.lang.String r13 = "sn.rmf"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0a0a
            goto L_0x0138
        L_0x0a0a:
            r13 = 78
            goto L_0x0e41
        L_0x0a0e:
            java.lang.String r13 = "sn.ice"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0a18
            goto L_0x0138
        L_0x0a18:
            r13 = 77
            goto L_0x0e41
        L_0x0a1c:
            java.lang.String r13 = "sn.faq"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0a26
            goto L_0x0138
        L_0x0a26:
            r13 = 76
            goto L_0x0e41
        L_0x0a2a:
            java.lang.String r13 = "sn.settings-announcements"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0a34
            goto L_0x0138
        L_0x0a34:
            r13 = 75
            goto L_0x0e41
        L_0x0a38:
            java.lang.String r13 = "sn.sendlogs"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0a42
            goto L_0x0138
        L_0x0a42:
            r13 = 74
            goto L_0x0e41
        L_0x0a46:
            java.lang.String r13 = "sn.change.balance.privacy"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0a50
            goto L_0x0138
        L_0x0a50:
            r13 = 73
            goto L_0x0e41
        L_0x0a54:
            java.lang.String r13 = "sn.login-history"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0a5e
            goto L_0x0138
        L_0x0a5e:
            r13 = 72
            goto L_0x0e41
        L_0x0a62:
            java.lang.String r13 = "sn.homegames-web"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0a6c
            goto L_0x0138
        L_0x0a6c:
            r13 = 71
            goto L_0x0e41
        L_0x0a70:
            java.lang.String r13 = "sn.tax-events"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0a7a
            goto L_0x0138
        L_0x0a7a:
            r13 = 70
            goto L_0x0e41
        L_0x0a7e:
            java.lang.String r13 = "sn.social-casino"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0a88
            goto L_0x0138
        L_0x0a88:
            r13 = 69
            goto L_0x0e41
        L_0x0a8c:
            java.lang.String r13 = "sn.rsa-security-token"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0a96
            goto L_0x0138
        L_0x0a96:
            r13 = 68
            goto L_0x0e41
        L_0x0a9a:
            java.lang.String r13 = "sn.settings-privacy"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0aa4
            goto L_0x0138
        L_0x0aa4:
            r13 = 67
            goto L_0x0e41
        L_0x0aa8:
            java.lang.String r13 = "sn.eula-complaints"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0ab2
            goto L_0x0138
        L_0x0ab2:
            r13 = 66
            goto L_0x0e41
        L_0x0ab6:
            java.lang.String r13 = "sn.playing.balance.limit"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0ac0
            goto L_0x0138
        L_0x0ac0:
            r13 = 65
            goto L_0x0e41
        L_0x0ac4:
            java.lang.String r13 = "sn.tournament.info"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0ace
            goto L_0x0138
        L_0x0ace:
            r13 = 64
            goto L_0x0e41
        L_0x0ad2:
            java.lang.String r13 = "sn.the-rail"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0adc
            goto L_0x0138
        L_0x0adc:
            r13 = 63
            goto L_0x0e41
        L_0x0ae0:
            java.lang.String r13 = "sn.the-deal"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0aea
            goto L_0x0138
        L_0x0aea:
            r13 = 62
            goto L_0x0e41
        L_0x0aee:
            java.lang.String r13 = "sn.native.signup.countries"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0af8
            goto L_0x0138
        L_0x0af8:
            r13 = 61
            goto L_0x0e41
        L_0x0afc:
            java.lang.String r13 = "sn.login.switch.user"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0b06
            goto L_0x0138
        L_0x0b06:
            r13 = 60
            goto L_0x0e41
        L_0x0b0a:
            java.lang.String r13 = "sn.vegas"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0b14
            goto L_0x0138
        L_0x0b14:
            r13 = 59
            goto L_0x0e41
        L_0x0b18:
            java.lang.String r13 = "sn.poker"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0b22
            goto L_0x0138
        L_0x0b22:
            r13 = 58
            goto L_0x0e41
        L_0x0b26:
            java.lang.String r13 = "sn.login"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0b30
            goto L_0x0138
        L_0x0b30:
            r13 = 57
            goto L_0x0e41
        L_0x0b34:
            java.lang.String r13 = "sn.lobby"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0b3e
            goto L_0x0138
        L_0x0b3e:
            r13 = 56
            goto L_0x0e41
        L_0x0b42:
            java.lang.String r13 = "sn.buyin"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0b4c
            goto L_0x0138
        L_0x0b4c:
            r13 = 55
            goto L_0x0e41
        L_0x0b50:
            java.lang.String r13 = "sn.about"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0b5a
            goto L_0x0138
        L_0x0b5a:
            r13 = 54
            goto L_0x0e41
        L_0x0b5e:
            java.lang.String r13 = "sn.buyin-tourn"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0b68
            goto L_0x0138
        L_0x0b68:
            r13 = 53
            goto L_0x0e41
        L_0x0b6c:
            java.lang.String r13 = "sn.revalidation.questions"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0b76
            goto L_0x0138
        L_0x0b76:
            r13 = 52
            goto L_0x0e41
        L_0x0b7a:
            java.lang.String r13 = "sn.change.mcp"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0b84
            goto L_0x0138
        L_0x0b84:
            r13 = 51
            goto L_0x0e41
        L_0x0b88:
            java.lang.String r13 = "sn.restrict-loss-limit"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0b92
            goto L_0x0138
        L_0x0b92:
            r13 = 50
            goto L_0x0e41
        L_0x0b96:
            java.lang.String r13 = "sn.change.casino.limits"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0ba0
            goto L_0x0138
        L_0x0ba0:
            r13 = 49
            goto L_0x0e41
        L_0x0ba4:
            java.lang.String r13 = "sn.casino.history"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0bae
            goto L_0x0138
        L_0x0bae:
            r13 = 48
            goto L_0x0e41
        L_0x0bb2:
            java.lang.String r13 = "sn.wizard-cash-games"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0bbc
            goto L_0x0138
        L_0x0bbc:
            r13 = 47
            goto L_0x0e41
        L_0x0bc0:
            java.lang.String r13 = "sn.prompt-panic-info"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0bca
            goto L_0x0138
        L_0x0bca:
            r13 = 46
            goto L_0x0e41
        L_0x0bce:
            java.lang.String r13 = "sn.cross.operator.deposit.limits"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0bd8
            goto L_0x0138
        L_0x0bd8:
            r13 = 45
            goto L_0x0e41
        L_0x0bdc:
            java.lang.String r13 = "sn.playing.history"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0be6
            goto L_0x0138
        L_0x0be6:
            r13 = 44
            goto L_0x0e41
        L_0x0bea:
            java.lang.String r13 = "sn.deposit-postlogin"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0bf4
            goto L_0x0138
        L_0x0bf4:
            r13 = 43
            goto L_0x0e41
        L_0x0bf8:
            java.lang.String r13 = "sn.manage-currencies"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0c02
            goto L_0x0138
        L_0x0c02:
            r13 = 42
            goto L_0x0e41
        L_0x0c06:
            java.lang.String r13 = "sn.exchange.loss.limits"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0c10
            goto L_0x0138
        L_0x0c10:
            r13 = 41
            goto L_0x0e41
        L_0x0c14:
            java.lang.String r13 = "sn.starsrewards.optin"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0c1e
            goto L_0x0138
        L_0x0c1e:
            r13 = 40
            goto L_0x0e41
        L_0x0c22:
            java.lang.String r13 = "sn.prompt-races-terms"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0c2c
            goto L_0x0138
        L_0x0c2c:
            r13 = 39
            goto L_0x0e41
        L_0x0c30:
            java.lang.String r13 = "sn.starsrewards.details"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0c3a
            goto L_0x0138
        L_0x0c3a:
            r13 = 38
            goto L_0x0e41
        L_0x0c3e:
            java.lang.String r13 = "sn.restrict-playing-time-limit"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0c48
            goto L_0x0138
        L_0x0c48:
            r13 = 37
            goto L_0x0e41
        L_0x0c4c:
            java.lang.String r13 = "sn.avatar-main-screen"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0c56
            goto L_0x0138
        L_0x0c56:
            r13 = 36
            goto L_0x0e41
        L_0x0c5a:
            java.lang.String r13 = "sn.block-self-exclusion-login"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0c64
            goto L_0x0138
        L_0x0c64:
            r13 = 35
            goto L_0x0e41
        L_0x0c68:
            java.lang.String r13 = "sn.tournament.ticket.detail"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0c72
            goto L_0x0138
        L_0x0c72:
            r13 = 34
            goto L_0x0e41
        L_0x0c76:
            java.lang.String r13 = "sn.change.address"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0c80
            goto L_0x0138
        L_0x0c80:
            r13 = 33
            goto L_0x0e41
        L_0x0c84:
            java.lang.String r13 = "sn.activity.summary.report"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0c8e
            goto L_0x0138
        L_0x0c8e:
            r13 = 32
            goto L_0x0e41
        L_0x0c92:
            java.lang.String r13 = "sn.settings-poker"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0c9c
            goto L_0x0138
        L_0x0c9c:
            r13 = 31
            goto L_0x0e41
        L_0x0ca0:
            java.lang.String r13 = "sn.fingerprint.enrollment"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0caa
            goto L_0x0138
        L_0x0caa:
            r13 = 30
            goto L_0x0e41
        L_0x0cae:
            java.lang.String r13 = "sn.rsatoken-action"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0cb8
            goto L_0x0138
        L_0x0cb8:
            r13 = 29
            goto L_0x0e41
        L_0x0cbc:
            java.lang.String r13 = "sn.branded.filter"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0cc6
            goto L_0x0138
        L_0x0cc6:
            r13 = 28
            goto L_0x0e41
        L_0x0cca:
            java.lang.String r13 = "sn.restrict-number-of-logins"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0cd4
            goto L_0x0138
        L_0x0cd4:
            r13 = 27
            goto L_0x0e41
        L_0x0cd8:
            java.lang.String r13 = "sn.occupation"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0ce2
            goto L_0x0138
        L_0x0ce2:
            r13 = 26
            goto L_0x0e41
        L_0x0ce6:
            java.lang.String r13 = "sn.seven-day-accu-buyin-limit"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0cf0
            goto L_0x0138
        L_0x0cf0:
            r13 = 25
            goto L_0x0e41
        L_0x0cf4:
            java.lang.String r13 = "sn.starsrewards.info"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0cfe
            goto L_0x0138
        L_0x0cfe:
            r13 = 24
            goto L_0x0e41
        L_0x0d02:
            java.lang.String r13 = "sn.starsrewards.game"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0d0c
            goto L_0x0138
        L_0x0d0c:
            r13 = 23
            goto L_0x0e41
        L_0x0d10:
            java.lang.String r13 = "sn.wizard"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0d1a
            goto L_0x0138
        L_0x0d1a:
            r13 = 22
            goto L_0x0e41
        L_0x0d1e:
            java.lang.String r13 = "sn.change.exclusion_se24h"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0d28
            goto L_0x0138
        L_0x0d28:
            r13 = 21
            goto L_0x0e41
        L_0x0d2c:
            java.lang.String r13 = "sn.restrict-time-between-logins"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0d36
            goto L_0x0138
        L_0x0d36:
            r13 = 20
            goto L_0x0e41
        L_0x0d3a:
            java.lang.String r13 = "sn.game-help"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0d44
            goto L_0x0138
        L_0x0d44:
            r13 = 19
            goto L_0x0e41
        L_0x0d48:
            java.lang.String r13 = "sn.update"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0d52
            goto L_0x0138
        L_0x0d52:
            r13 = 18
            goto L_0x0e41
        L_0x0d56:
            java.lang.String r13 = "sn.one-time-pin"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0d60
            goto L_0x0138
        L_0x0d60:
            r13 = 17
            goto L_0x0e41
        L_0x0d64:
            java.lang.String r13 = "sn.sports"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0d6e
            goto L_0x0138
        L_0x0d6e:
            r13 = 16
            goto L_0x0e41
        L_0x0d72:
            java.lang.String r13 = "sn.branded.lobby"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0d7c
            goto L_0x0138
        L_0x0d7c:
            r13 = 15
            goto L_0x0e41
        L_0x0d80:
            java.lang.String r13 = "sn.signup"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0d8a
            goto L_0x0138
        L_0x0d8a:
            r13 = 14
            goto L_0x0e41
        L_0x0d8e:
            java.lang.String r13 = "sn.races-select-game"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0d98
            goto L_0x0138
        L_0x0d98:
            r13 = 13
            goto L_0x0e41
        L_0x0d9c:
            java.lang.String r13 = "sn.rate-app-store"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0da6
            goto L_0x0138
        L_0x0da6:
            r13 = 12
            goto L_0x0e41
        L_0x0daa:
            java.lang.String r13 = "sn.transaction-history"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0db4
            goto L_0x0138
        L_0x0db4:
            r13 = 11
            goto L_0x0e41
        L_0x0db8:
            java.lang.String r13 = "sn.settings-run-it-twice"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0dc2
            goto L_0x0138
        L_0x0dc2:
            r13 = 10
            goto L_0x0e41
        L_0x0dc6:
            java.lang.String r13 = "sn.tournament.prizeshorizontal"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0dd0
            goto L_0x0138
        L_0x0dd0:
            r13 = 9
            goto L_0x0e41
        L_0x0dd4:
            java.lang.String r13 = "sn.casinoraces.lobby"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0dde
            goto L_0x0138
        L_0x0dde:
            r13 = 8
            goto L_0x0e41
        L_0x0de2:
            java.lang.String r13 = "sn.livedealer"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0dec
            goto L_0x0138
        L_0x0dec:
            r13 = 7
            goto L_0x0e41
        L_0x0dee:
            java.lang.String r13 = "sn.change.coms.prefs"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0df8
            goto L_0x0138
        L_0x0df8:
            r13 = 6
            goto L_0x0e41
        L_0x0dfa:
            java.lang.String r13 = "sn.odds"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0e04
            goto L_0x0138
        L_0x0e04:
            r13 = 5
            goto L_0x0e41
        L_0x0e06:
            java.lang.String r13 = "sn.help"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0e10
            goto L_0x0138
        L_0x0e10:
            r13 = 4
            goto L_0x0e41
        L_0x0e12:
            java.lang.String r13 = "sn.game"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0e1c
            goto L_0x0138
        L_0x0e1c:
            r13 = 3
            goto L_0x0e41
        L_0x0e1e:
            java.lang.String r13 = "sn.aams"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0e28
            goto L_0x0138
        L_0x0e28:
            r13 = 2
            goto L_0x0e41
        L_0x0e2a:
            java.lang.String r13 = "sn.test-crash-reporting"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0e34
            goto L_0x0138
        L_0x0e34:
            r13 = 1
            goto L_0x0e41
        L_0x0e36:
            java.lang.String r13 = "sn.product-page"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0e40
            goto L_0x0138
        L_0x0e40:
            r13 = 0
        L_0x0e41:
            java.lang.String r15 = "You can't play a portrait only game with other games."
            java.lang.String r14 = "ng_license"
            java.lang.String r7 = "pageId"
            java.lang.String r6 = "showRegisterButton"
            java.lang.String r5 = "category_id"
            java.lang.String r0 = "uri"
            r22 = r15
            java.lang.String r15 = ""
            r23 = r5
            java.lang.String r5 = "caller_id"
            r24 = r7
            java.lang.String r7 = "ngData"
            r25 = r15
            java.lang.String r15 = "params"
            switch(r13) {
                case 0: goto L_0x21a3;
                case 1: goto L_0x219e;
                case 2: goto L_0x2190;
                case 3: goto L_0x2160;
                case 4: goto L_0x2226;
                case 5: goto L_0x215b;
                case 6: goto L_0x214d;
                case 7: goto L_0x213e;
                case 8: goto L_0x2132;
                case 9: goto L_0x20fb;
                case 10: goto L_0x215b;
                case 11: goto L_0x20d9;
                case 12: goto L_0x2226;
                case 13: goto L_0x1f1b;
                case 14: goto L_0x1f0b;
                case 15: goto L_0x1eb0;
                case 16: goto L_0x1f1b;
                case 17: goto L_0x1ea2;
                case 18: goto L_0x1e79;
                case 19: goto L_0x1e74;
                case 20: goto L_0x1e62;
                case 21: goto L_0x1e54;
                case 22: goto L_0x1e47;
                case 23: goto L_0x1e3c;
                case 24: goto L_0x1e2c;
                case 25: goto L_0x1e1e;
                case 26: goto L_0x1e0e;
                case 27: goto L_0x1e00;
                case 28: goto L_0x1ded;
                case 29: goto L_0x1de3;
                case 30: goto L_0x1dbe;
                case 31: goto L_0x215b;
                case 32: goto L_0x1dae;
                case 33: goto L_0x1d8e;
                case 34: goto L_0x1d63;
                case 35: goto L_0x1d4f;
                case 36: goto L_0x1d44;
                case 37: goto L_0x1d36;
                case 38: goto L_0x1d2b;
                case 39: goto L_0x1d1f;
                case 40: goto L_0x1d0b;
                case 41: goto L_0x1cf7;
                case 42: goto L_0x1cd5;
                case 43: goto L_0x1cab;
                case 44: goto L_0x1c9d;
                case 45: goto L_0x1c97;
                case 46: goto L_0x1c7e;
                case 47: goto L_0x1c71;
                case 48: goto L_0x1c63;
                case 49: goto L_0x1c55;
                case 50: goto L_0x1c47;
                case 51: goto L_0x1c39;
                case 52: goto L_0x2226;
                case 53: goto L_0x1c34;
                case 54: goto L_0x1c2f;
                case 55: goto L_0x1f1b;
                case 56: goto L_0x1c08;
                case 57: goto L_0x1bfe;
                case 58: goto L_0x1bef;
                case 59: goto L_0x1bd7;
                case 60: goto L_0x1bcc;
                case 61: goto L_0x2226;
                case 62: goto L_0x1f1b;
                case 63: goto L_0x1f1b;
                case 64: goto L_0x1b94;
                case 65: goto L_0x1b8e;
                case 66: goto L_0x1b74;
                case 67: goto L_0x215b;
                case 68: goto L_0x1b53;
                case 69: goto L_0x1b42;
                case 70: goto L_0x1b34;
                case 71: goto L_0x1b23;
                case 72: goto L_0x1b15;
                case 73: goto L_0x2226;
                case 74: goto L_0x1b08;
                case 75: goto L_0x215b;
                case 76: goto L_0x1e74;
                case 77: goto L_0x1af2;
                case 78: goto L_0x1aa7;
                case 79: goto L_0x1f1b;
                case 80: goto L_0x1a70;
                case 81: goto L_0x1a62;
                case 82: goto L_0x1e74;
                case 83: goto L_0x1a52;
                case 84: goto L_0x215b;
                case 85: goto L_0x19ce;
                case 86: goto L_0x1e74;
                case 87: goto L_0x215b;
                case 88: goto L_0x19c0;
                case 89: goto L_0x215b;
                case 90: goto L_0x1992;
                case 91: goto L_0x1984;
                case 92: goto L_0x1976;
                case 93: goto L_0x1eb0;
                case 94: goto L_0x1968;
                case 95: goto L_0x1943;
                case 96: goto L_0x1925;
                case 97: goto L_0x18e7;
                case 98: goto L_0x18cc;
                case 99: goto L_0x18be;
                case 100: goto L_0x19ce;
                case 101: goto L_0x18b0;
                case 102: goto L_0x18a5;
                case 103: goto L_0x1897;
                case 104: goto L_0x1882;
                case 105: goto L_0x185d;
                case 106: goto L_0x1840;
                case 107: goto L_0x1819;
                case 108: goto L_0x1802;
                case 109: goto L_0x1f1b;
                case 110: goto L_0x17fd;
                case 111: goto L_0x17ef;
                case 112: goto L_0x17ca;
                case 113: goto L_0x1795;
                case 114: goto L_0x1f1b;
                case 115: goto L_0x1774;
                case 116: goto L_0x1766;
                case 117: goto L_0x1756;
                case 118: goto L_0x16f0;
                case 119: goto L_0x16bf;
                case 120: goto L_0x16b1;
                case 121: goto L_0x1e74;
                case 122: goto L_0x16a0;
                case 123: goto L_0x1e74;
                case 124: goto L_0x1e74;
                case 125: goto L_0x169b;
                case 126: goto L_0x1685;
                case 127: goto L_0x19ce;
                case 128: goto L_0x215b;
                case 129: goto L_0x1671;
                case 130: goto L_0x1663;
                case 131: goto L_0x20fb;
                case 132: goto L_0x1655;
                case 133: goto L_0x1647;
                case 134: goto L_0x215b;
                case 135: goto L_0x1627;
                case 136: goto L_0x1607;
                case 137: goto L_0x15fe;
                case 138: goto L_0x15f0;
                case 139: goto L_0x15e0;
                case 140: goto L_0x15c9;
                case 141: goto L_0x2226;
                case 142: goto L_0x159c;
                case 143: goto L_0x158e;
                case 144: goto L_0x1534;
                case 145: goto L_0x19ce;
                case 146: goto L_0x152f;
                case 147: goto L_0x1523;
                case 148: goto L_0x1510;
                case 149: goto L_0x1f1b;
                case 150: goto L_0x14fb;
                case 151: goto L_0x1e74;
                case 152: goto L_0x1a70;
                case 153: goto L_0x14ed;
                case 154: goto L_0x14d8;
                case 155: goto L_0x14cd;
                case 156: goto L_0x14bf;
                case 157: goto L_0x1487;
                case 158: goto L_0x1469;
                case 159: goto L_0x1459;
                case 160: goto L_0x143c;
                case 161: goto L_0x1427;
                case 162: goto L_0x141a;
                case 163: goto L_0x1412;
                case 164: goto L_0x140c;
                case 165: goto L_0x13fe;
                case 166: goto L_0x1f1b;
                case 167: goto L_0x13e9;
                case 168: goto L_0x13d8;
                case 169: goto L_0x2226;
                case 170: goto L_0x2226;
                case 171: goto L_0x2226;
                case 172: goto L_0x13ca;
                case 173: goto L_0x13b4;
                case 174: goto L_0x139e;
                case 175: goto L_0x1e74;
                case 176: goto L_0x2226;
                case 177: goto L_0x138a;
                case 178: goto L_0x1366;
                case 179: goto L_0x1360;
                case 180: goto L_0x1357;
                case 181: goto L_0x1337;
                case 182: goto L_0x1e74;
                case 183: goto L_0x1329;
                case 184: goto L_0x12bb;
                case 185: goto L_0x1298;
                case 186: goto L_0x215b;
                case 187: goto L_0x128c;
                case 188: goto L_0x1273;
                case 189: goto L_0x215b;
                case 190: goto L_0x125a;
                case 191: goto L_0x124d;
                case 192: goto L_0x123f;
                case 193: goto L_0x1e74;
                case 194: goto L_0x1231;
                case 195: goto L_0x1221;
                case 196: goto L_0x1208;
                case 197: goto L_0x11ee;
                case 198: goto L_0x16bf;
                case 199: goto L_0x11e0;
                case 200: goto L_0x11b5;
                case 201: goto L_0x11a7;
                case 202: goto L_0x115d;
                case 203: goto L_0x152f;
                case 204: goto L_0x1e74;
                case 205: goto L_0x215b;
                case 206: goto L_0x114f;
                case 207: goto L_0x1143;
                case 208: goto L_0x1135;
                case 209: goto L_0x1115;
                case 210: goto L_0x10f8;
                case 211: goto L_0x10ea;
                case 212: goto L_0x10c8;
                case 213: goto L_0x10a0;
                case 214: goto L_0x1078;
                case 215: goto L_0x1e74;
                case 216: goto L_0x106a;
                case 217: goto L_0x105c;
                case 218: goto L_0x1033;
                case 219: goto L_0x1025;
                case 220: goto L_0x1003;
                case 221: goto L_0x0ff6;
                case 222: goto L_0x1e1e;
                case 223: goto L_0x0ff1;
                case 224: goto L_0x1f1b;
                case 225: goto L_0x2226;
                case 226: goto L_0x2226;
                case 227: goto L_0x0fe3;
                case 228: goto L_0x0fb6;
                case 229: goto L_0x2226;
                case 230: goto L_0x0f91;
                case 231: goto L_0x0f63;
                case 232: goto L_0x0f3a;
                case 233: goto L_0x0f24;
                case 234: goto L_0x0f00;
                case 235: goto L_0x0e99;
                case 236: goto L_0x0e8b;
                case 237: goto L_0x0f3a;
                case 238: goto L_0x0e6d;
                case 239: goto L_0x215b;
                default: goto L_0x0e60;
            }
        L_0x0e60:
            hf.o0 r0 = new hf.o0
            r0.<init>(r1)
            r2.Q(r8, r0)
            r8.H0(r4)
            goto L_0x2226
        L_0x0e6d:
            java.lang.String r0 = "geo-location"
            java.lang.String r0 = r8.V(r0)
            if (r0 == 0) goto L_0x2226
            boolean r2 = we.p1.u(r0)
            if (r2 == 0) goto L_0x2226
            java.lang.String r1 = r1.e()
            com.pokerstars.casinog.fragments.n1 r0 = com.pokerstars.casinog.fragments.n1.Q1(r0, r1, r3)
            com.pokerstars.mpbba.api.Navigator$AnimationType r1 = com.pokerstars.mpbba.api.Navigator.AnimationType.FADE_IN_OUT
            r2 = 0
            com.pokerstars.mf.g3.F(r0, r1, r2)
            goto L_0x2226
        L_0x0e8b:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initRestrictPlayingTimeLimitExtended()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x0e99:
            com.google.gson.JsonObject r0 = r8.f38661b
            boolean r0 = com.pokerstars.mf.j4.l0(r0)
            if (r0 == 0) goto L_0x0ebd
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            com.pokerstars.casinog.fragments.k7 r2 = new com.pokerstars.casinog.fragments.k7
            r2.<init>()
            r0.<init>(r2)
            java.lang.Object r2 = r0.get()
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
            com.pokerstars.mpbba.api.Navigator$AnimationType r3 = com.pokerstars.mpbba.api.Navigator.AnimationType.FADE_IN_OUT
            hf.q0 r5 = new hf.q0
            r5.<init>(r8, r0, r1, r4)
            com.pokerstars.mf.g3.K(r2, r4, r3, r5)
            goto L_0x2226
        L_0x0ebd:
            com.pokerstars.mf.k1 r0 = com.pokerstars.mf.k1.SW_DEPOSIT
            boolean r0 = r0.on()
            if (r0 == 0) goto L_0x0ece
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebCashierMode r0 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebCashierMode.DEPOSIT
            com.google.gson.JsonObject r1 = r8.f38661b
            r8.K0(r0, r1, r4)
            goto L_0x2226
        L_0x0ece:
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r2 = "isFromTabletBuyInDeposit"
            com.google.gson.JsonElement r0 = r0.get(r2)
            r2 = 0
            boolean r0 = com.pokerstars.mf.w1.I(r0, r2)
            if (r0 == 0) goto L_0x0eee
            com.pokerstars.casinog.fragments.b9 r0 = new com.pokerstars.casinog.fragments.b9
            r0.<init>()
            r2 = 0
            com.pokerstars.casinog.fragments.b9 r0 = r0.C0(r11, r2)
            com.pokerstars.mpbba.api.Navigator$AnimationType r1 = com.pokerstars.mpbba.api.Navigator.AnimationType.NONE
            com.pokerstars.mf.g3.F(r0, r1, r2)
            goto L_0x2226
        L_0x0eee:
            r2 = 0
            com.pokerstars.casinog.fragments.b9 r0 = new com.pokerstars.casinog.fragments.b9
            r0.<init>()
            com.pokerstars.casinog.fragments.b9 r0 = r0.C0(r11, r2)
            com.google.gson.JsonObject r2 = r8.f38661b
            r3 = 1
            hf.i.A(r0, r1, r3, r4, r2)
            goto L_0x2226
        L_0x0f00:
            java.lang.String r0 = "Loyalty_Mobile_MyRewards"
            r2 = 0
            boolean r0 = com.pokerstars.mf.v1.c(r0, r2)
            if (r0 == 0) goto L_0x0f0c
            java.lang.String r0 = "mystars_categorized"
            goto L_0x0f0e
        L_0x0f0c:
            java.lang.String r0 = "mystarsV2"
        L_0x0f0e:
            com.pokerstars.casinog.fragments.g3$i r2 = com.pokerstars.casinog.fragments.g3.i.NONE
            java.lang.String r3 = "TXTCLI_My_Stars"
            java.lang.String r5 = "sn.mystars"
            r6 = 1
            com.pokerstars.casinog.fragments.g3 r0 = com.pokerstars.casinog.fragments.g3.p1(r3, r0, r6, r5, r2)
            com.pokerstars.mf.y6$b r2 = r8.H(r12)
            com.google.gson.JsonObject r3 = r8.f38661b
            hf.i.x(r0, r1, r2, r4, r3)
            goto L_0x2226
        L_0x0f24:
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r15)
            com.pokerstars.casinog.fragments.p9 r1 = new com.pokerstars.casinog.fragments.p9
            r1.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r1.initEula(r0)
            com.pokerstars.mpbba.api.Navigator$DialogPriority r1 = com.pokerstars.mpbba.api.Navigator.DialogPriority.ELEVATED
            r8.O0(r0, r12, r4, r1)
            goto L_0x2226
        L_0x0f3a:
            java.lang.String r0 = "sn.migrate-playstore"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0f45
            java.lang.String r0 = "migrate-playstore"
            goto L_0x0f47
        L_0x0f45:
            java.lang.String r0 = "migrate-to-poker"
        L_0x0f47:
            java.lang.String r0 = r8.V(r0)
            if (r0 == 0) goto L_0x2226
            boolean r2 = we.p1.u(r0)
            if (r2 == 0) goto L_0x2226
            java.lang.String r1 = r1.e()
            com.pokerstars.casinog.fragments.zd r0 = com.pokerstars.casinog.fragments.zd.Q1(r0, r1, r3)
            com.pokerstars.mpbba.api.Navigator$AnimationType r1 = com.pokerstars.mpbba.api.Navigator.AnimationType.FADE_IN_OUT
            r2 = 0
            com.pokerstars.mf.g3.D(r0, r1, r2)
            goto L_0x2226
        L_0x0f63:
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r15)
            com.google.gson.JsonObject r2 = r8.f38661b
            java.lang.String r3 = "resumeLogoutOnClose"
            r5 = 0
            boolean r2 = com.pokerstars.mf.w1.p(r2, r3, r5)
            com.pokerstars.casinog.fragments.e9 r3 = new com.pokerstars.casinog.fragments.e9
            r3.<init>()
            com.pokerstars.mpbba.api.components.WebContactSupportFragment r0 = r3.init(r0, r2)
            com.pokerstars.mf.y6$b r2 = com.pokerstars.mf.y6.b.PUSHED
            if (r12 == r2) goto L_0x0f86
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x0f86:
            boolean r2 = we.g0.F()
            com.google.gson.JsonObject r3 = r8.f38661b
            hf.i.A(r0, r1, r2, r4, r3)
            goto L_0x2226
        L_0x0f91:
            com.google.gson.JsonObject r0 = r8.f38661b
            r2 = 0
            boolean r0 = com.pokerstars.mf.w1.p(r0, r6, r2)
            boolean r2 = com.pokerstars.casinog.fragments.c7.J1()
            if (r2 == 0) goto L_0x0fa3
            com.pokerstars.casinog.fragments.c7 r2 = com.pokerstars.casinog.fragments.c7.D1()
            goto L_0x0fa7
        L_0x0fa3:
            androidx.fragment.app.Fragment r2 = com.pokerstars.mf.g3.r()
        L_0x0fa7:
            r3 = r2
            com.pokerstars.casinog.fragments.z8 r0 = com.pokerstars.casinog.fragments.z8.i1(r0)
            com.google.gson.JsonObject r4 = r8.f38661b
            com.pokerstars.mpbba.api.Navigator$AnimationType r5 = com.pokerstars.mpbba.api.Navigator.AnimationType.DEFAULT
            r2 = r12
            hf.i.y(r0, r1, r2, r3, r4, r5)
            goto L_0x2226
        L_0x0fb6:
            com.google.gson.JsonObject r0 = r8.f38661b
            com.pokerstars.mpsrv.PYRWebClientDialogType r1 = com.pokerstars.mpsrv.PYRWebClientDialogType.PYRW_SetPokerPlayingTimeLimit
            int r2 = r1.swigValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = "RamScreen_TYPE"
            r0.addProperty((java.lang.String) r3, (java.lang.Number) r2)
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            java.lang.String r3 = "RamScreen_IS_SETTINGS_PRESENTATION_SCREEN"
            r0.addProperty((java.lang.String) r3, (java.lang.Boolean) r2)
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            int r1 = r1.swigValue()
            r2 = 1
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initGenericScreen(r1, r2)
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x0fe3:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initLoginSecuritySettings()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x0ff1:
            r8.G0(r3)
            goto L_0x2226
        L_0x0ff6:
            java.lang.String r0 = "pkr-wizard-sit-n-go"
            ie.d r0 = ie.d.G0(r0)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1003:
            com.google.gson.JsonObject r0 = r8.f38661b
            r2 = -1
            int r5 = com.pokerstars.mf.w1.r(r0, r5, r2)
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            com.pokerstars.mf.e3 r0 = com.pokerstars.mf.e3.f31133a
            java.lang.String r0 = r0.b()
            r7.putString(r14, r0)
            r6 = 0
            java.lang.String r9 = "migrate-source-app"
            r0 = r26
            r2 = r4
            r3 = r12
            r4 = r9
            r0.M0(r1, r2, r3, r4, r5, r6, r7)
            goto L_0x2226
        L_0x1025:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initRestrictWithdrawalCancellation()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1033:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.casinog.fragments.p9$a r9 = com.pokerstars.casinog.fragments.p9.P
            r11 = 0
            r13 = 1
            r14 = 0
            java.lang.String r10 = "/embedded/modal/notifications/es-gaming-limit"
            java.lang.String r15 = "sn.set-gaming-limits"
            android.os.Bundle r2 = r9.a(r10, r11, r13, r14, r15)
            r0.initRamScreen(r2)
            com.pokerstars.mf.y6$b r2 = com.pokerstars.mf.y6.b.DIALOG
            com.google.gson.JsonObject r5 = r8.f38661b
            com.pokerstars.mpbba.api.Navigator$AnimationType r6 = com.pokerstars.mpbba.api.Navigator.AnimationType.DEFAULT
            r7 = 0
            com.pokerstars.mpbba.api.Navigator$DialogPriority r9 = com.pokerstars.mpbba.api.Navigator.DialogPriority.REGULAR
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r9
            hf.i.z(r0, r1, r2, r3, r4, r5, r6, r7)
            goto L_0x2226
        L_0x105c:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initVerifyAccount()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x106a:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initRestrictSportLimit()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1078:
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            tf.d r0 = tf.d.f39816v0
            java.lang.String r0 = r0.o()
            r9.putString(r14, r0)
            com.google.gson.JsonObject r0 = r8.f38661b
            r2 = -1
            int r5 = com.pokerstars.mf.w1.r(r0, r5, r2)
            com.google.gson.JsonObject r0 = r8.f38661b
            com.google.gson.JsonObject r6 = com.pokerstars.mf.w1.u(r0, r7)
            java.lang.String r7 = "caon_unsupported_province"
            r0 = r26
            r2 = r4
            r3 = r12
            r4 = r7
            r7 = r9
            r0.M0(r1, r2, r3, r4, r5, r6, r7)
            goto L_0x2226
        L_0x10a0:
            com.pokerstars.mf.h0 r0 = com.pokerstars.mf.h0.f31202a
            java.util.List r2 = r0.k()
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L_0x2226
            com.pokerstars.casinog.fragments.l5 r2 = new com.pokerstars.casinog.fragments.l5
            r2.<init>()
            java.util.List r0 = r0.k()
            r3 = 0
            java.lang.Object r0 = r0.get(r3)
            le.d0 r0 = (le.d0) r0
            com.pokerstars.casinog.fragments.l5 r0 = r2.I0(r0)
            com.google.gson.JsonObject r2 = r8.f38661b
            r3 = 1
            hf.i.A(r0, r1, r3, r4, r2)
            goto L_0x2226
        L_0x10c8:
            com.google.gson.JsonObject r0 = r8.f38661b
            r2 = -1
            int r5 = com.pokerstars.mf.w1.r(r0, r5, r2)
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            com.pokerstars.mf.e3 r0 = com.pokerstars.mf.e3.f31133a
            java.lang.String r0 = r0.b()
            r7.putString(r14, r0)
            r6 = 0
            java.lang.String r9 = "migrate-success"
            r0 = r26
            r2 = r4
            r3 = r12
            r4 = r9
            r0.M0(r1, r2, r3, r4, r5, r6, r7)
            goto L_0x2226
        L_0x10ea:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initPendingFunds()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x10f8:
            com.pokerstars.casinog.fragments.a9 r0 = new com.pokerstars.casinog.fragments.a9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebBonusesMode r2 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebBonusesMode.FREE_SPINS_BONUSES
            java.math.BigInteger r3 = new java.math.BigInteger
            java.lang.String r5 = java.lang.String.valueOf(r9)
            r3.<init>(r5)
            com.pokerstars.mf.y6$b r5 = com.pokerstars.mf.y6.b.PUSHED
            com.pokerstars.casinog.fragments.a9 r0 = r0.A0(r2, r3, r5)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1115:
            r8.G(r4)
            com.pokerstars.casinog.fragments.a9 r0 = new com.pokerstars.casinog.fragments.a9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebBonusesMode r2 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebBonusesMode.INSTANT_BONUSES
            java.math.BigInteger r3 = new java.math.BigInteger
            java.lang.String r5 = java.lang.String.valueOf(r9)
            r3.<init>(r5)
            com.pokerstars.mf.y6$b r5 = com.pokerstars.mf.y6.b.PUSHED
            com.pokerstars.casinog.fragments.a9 r0 = r0.A0(r2, r3, r5)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1135:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initRestrictDeposit()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1143:
            com.pokerstars.casinog.fragments.eb r0 = com.pokerstars.casinog.fragments.eb.l1()
            com.google.gson.JsonObject r2 = r8.f38661b
            r3 = 0
            hf.i.x(r0, r1, r12, r3, r2)
            goto L_0x2226
        L_0x114f:
            r5 = -1
            r6 = 0
            java.lang.String r7 = "play_store_unsupported_state"
            r0 = r26
            r2 = r4
            r3 = r12
            r4 = r7
            r0.L0(r1, r2, r3, r4, r5, r6)
            goto L_0x2226
        L_0x115d:
            com.google.gson.JsonObject r2 = r8.f38661b
            java.lang.String r2 = com.pokerstars.mf.w1.z(r2, r15)
            com.pokerstars.mf.MfLobbyService r3 = com.pokerstars.mf.MfLobbyService.n1()
            com.google.gson.JsonObject r2 = r3.h2(r2)
            java.lang.String r9 = com.pokerstars.mf.w1.z(r2, r0)
            java.lang.String r0 = "sn"
            java.lang.String r0 = com.pokerstars.mf.w1.z(r2, r0)
            boolean r2 = we.p1.u(r0)
            if (r2 == 0) goto L_0x1180
            java.lang.String r0 = com.pokerstars.mf.y6.n(r0)
            goto L_0x1182
        L_0x1180:
            java.lang.String r0 = "sn.gai.dontsend"
        L_0x1182:
            r11 = r0
            boolean r0 = android.webkit.URLUtil.isValidUrl(r9)
            if (r0 == 0) goto L_0x2226
            com.google.gson.JsonObject r0 = r8.f38661b
            com.google.gson.JsonObject r13 = com.pokerstars.mf.w1.u(r0, r7)
            java.lang.String r10 = r1.e()
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 1
            r18 = 1
            ce.c1 r0 = ce.c1.U1(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.B(r0, r1, r4, r2)
            goto L_0x2226
        L_0x11a7:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initRestrictPokerTableLimit()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x11b5:
            tf.q r0 = tf.q.l()
            boolean r0 = r0 instanceof tf.e
            if (r0 == 0) goto L_0x11db
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r2 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.PERSONAL_DETAILS
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initRamMode(r2)
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r0
            boolean r2 = we.j.e(r2)
            if (r2 == 0) goto L_0x2226
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x11db:
            r8.J0(r1, r3, r4, r12)
            goto L_0x2226
        L_0x11e0:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initAutomaticWithdrawLimit()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x11ee:
            com.pokerstars.mf.MfStarsCRM r0 = com.pokerstars.mf.MfStarsCRM.o()
            java.lang.String r3 = "MOBILENGPOSTLOGIN"
            r0.B(r3)
            com.pokerstars.mf.MfStarsCRM r2 = com.pokerstars.mf.MfStarsCRM.o()
            r4 = 0
            r5 = 0
            r6 = 1
            hf.w r7 = new hf.w
            r7.<init>(r8, r0, r3, r1)
            r2.G(r3, r4, r5, r6, r7)
            goto L_0x2226
        L_0x1208:
            com.pokerstars.mf.k1 r0 = com.pokerstars.mf.k1.UNI_CLIENT
            boolean r0 = r0.on()
            we.a$a r2 = we.a.C0444a.ALL
            if (r0 == 0) goto L_0x1214
            we.a$a r2 = we.a.C0444a.ALL_CLUSTERS
        L_0x1214:
            be.o$a r3 = be.o.f20652n0
            be.o r0 = r3.a(r2, r0)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1221:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initChestNotification()
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1231:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initSelfExclude()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x123f:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initRestrictVolumeOfBets()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x124d:
            com.pokerstars.casinog.fragments.qd r0 = new com.pokerstars.casinog.fragments.qd
            r0.<init>()
            com.pokerstars.mpbba.api.Navigator$AnimationType r1 = com.pokerstars.mpbba.api.Navigator.AnimationType.NONE
            r3 = 0
            com.pokerstars.mf.g3.F(r0, r1, r3)
            goto L_0x2226
        L_0x125a:
            r3 = 0
            com.pokerstars.mf.f r0 = com.pokerstars.mf.f.LOBBIES
            hf.x r4 = new hf.x
            r4.<init>()
            r2.d(r8, r0, r4)
            com.pokerstars.casinog.fragments.tb r0 = new com.pokerstars.casinog.fragments.tb
            r0.<init>()
            com.pokerstars.mf.y6$b r2 = com.pokerstars.mf.y6.b.ADAPT
            com.google.gson.JsonObject r4 = r8.f38661b
            hf.i.x(r0, r1, r2, r3, r4)
            goto L_0x2226
        L_0x1273:
            com.google.gson.JsonObject r0 = r8.f38661b
            r2 = -1
            int r5 = com.pokerstars.mf.w1.r(r0, r5, r2)
            com.google.gson.JsonObject r0 = r8.f38661b
            com.google.gson.JsonObject r6 = com.pokerstars.mf.w1.u(r0, r7)
            java.lang.String r7 = "migrate-ruso"
            r0 = r26
            r2 = r4
            r3 = r12
            r4 = r7
            r0.L0(r1, r2, r3, r4, r5, r6)
            goto L_0x2226
        L_0x128c:
            com.pokerstars.mppoker.Lobby.requestTournamentTickets()
            hf.u0$f r0 = new hf.u0$f
            r0.<init>(r1, r4, r12)
            f38657d = r0
            goto L_0x2226
        L_0x1298:
            com.pokerstars.mf.k1 r0 = com.pokerstars.mf.k1.SW_WITHDRAWAL
            boolean r0 = r0.on()
            if (r0 == 0) goto L_0x12a9
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebCashierMode r0 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebCashierMode.CASHOUT
            com.google.gson.JsonObject r1 = r8.f38661b
            r8.K0(r0, r1, r4)
            goto L_0x2226
        L_0x12a9:
            com.pokerstars.casinog.fragments.b9 r0 = new com.pokerstars.casinog.fragments.b9
            r0.<init>()
            r2 = 0
            com.pokerstars.casinog.fragments.b9 r0 = r0.B0(r11, r2)
            com.google.gson.JsonObject r2 = r8.f38661b
            r3 = 1
            hf.i.A(r0, r1, r3, r4, r2)
            goto L_0x2226
        L_0x12bb:
            com.pokerstars.mf.k1 r2 = com.pokerstars.mf.k1.SW_CASHIER
            boolean r2 = r2.on()
            if (r2 == 0) goto L_0x12cc
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebCashierMode r0 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebCashierMode.HOME
            com.google.gson.JsonObject r1 = r8.f38661b
            r8.K0(r0, r1, r4)
            goto L_0x2226
        L_0x12cc:
            com.google.gson.JsonObject r2 = r8.f38661b
            java.lang.String r3 = "originalQuery"
            com.google.gson.JsonElement r2 = r2.get(r3)
            r6 = r25
            java.lang.String r2 = com.pokerstars.mf.w1.O(r2, r6)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L_0x12f8
            java.lang.String r3 = "url="
            boolean r3 = r2.startsWith(r3)
            if (r3 == 0) goto L_0x12f8
            r5 = 4
            java.lang.String r2 = r2.substring(r5)
            java.lang.String r3 = com.pokerstars.mpbba.impl.components.WebCashier2FragmentImpl.lastResumedTag
            if (r3 == 0) goto L_0x12f9
            com.pokerstars.mpbba.api.Navigator$AnimationType r5 = com.pokerstars.mpbba.api.Navigator.AnimationType.SYMMETRIC
            r0 = 0
            com.pokerstars.mf.g3.g(r3, r5, r0)
            goto L_0x12f9
        L_0x12f8:
            r2 = 0
        L_0x12f9:
            boolean r0 = we.g0.F()
            if (r0 == 0) goto L_0x1307
            if (r11 == 0) goto L_0x1304
            java.lang.String r10 = "@wide-screen-dialog"
            goto L_0x1308
        L_0x1304:
            java.lang.String r10 = "@wide-screen-dialog-no-navigation-bar"
            goto L_0x1308
        L_0x1307:
            r10 = 0
        L_0x1308:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L_0x1318
            com.pokerstars.casinog.fragments.b9 r0 = new com.pokerstars.casinog.fragments.b9
            r0.<init>()
            com.pokerstars.casinog.fragments.b9 r0 = r0.D0(r11, r10)
            goto L_0x1321
        L_0x1318:
            com.pokerstars.casinog.fragments.b9 r0 = new com.pokerstars.casinog.fragments.b9
            r0.<init>()
            com.pokerstars.casinog.fragments.b9 r0 = r0.E0(r2, r11, r10)
        L_0x1321:
            com.google.gson.JsonObject r2 = r8.f38661b
            r3 = 1
            hf.i.A(r0, r1, r3, r4, r2)
            goto L_0x2226
        L_0x1329:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initSettingsLanguage()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1337:
            com.google.gson.JsonObject r0 = r8.f38661b
            r2 = -1
            java.lang.String r5 = "KEY_RACE_ID"
            long r2 = com.pokerstars.mf.w1.w(r0, r5, r2)
            r5 = -1
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 == 0) goto L_0x2226
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r2 = 3
            de.c0 r0 = de.c0.f1(r2, r0)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1357:
            jf.l r0 = jf.l.j0()
            r0.S()
            goto L_0x2226
        L_0x1360:
            r0 = 0
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1366:
            r0 = 0
            com.google.gson.JsonObject r2 = r8.f38661b
            java.lang.String r3 = "club_id"
            java.lang.String[] r3 = new java.lang.String[]{r3, r0}
            java.lang.String r2 = com.pokerstars.mf.w1.A(r2, r3)
            com.google.gson.JsonObject r3 = r8.f38661b
            java.lang.String r5 = "invite_code"
            java.lang.String[] r0 = new java.lang.String[]{r5, r0}
            java.lang.String r0 = com.pokerstars.mf.w1.A(r3, r0)
            com.pokerstars.casinog.fragments.z2 r0 = com.pokerstars.casinog.fragments.z2.L0(r2, r0)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x138a:
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r15)
            com.pokerstars.casinog.fragments.p9 r1 = new com.pokerstars.casinog.fragments.p9
            r1.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r1.initLoginLimit(r0)
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x139e:
            he.a r0 = new he.a
            r0.<init>()
            com.google.gson.JsonObject r2 = r8.f38661b
            java.lang.String r2 = com.pokerstars.mf.w1.z(r2, r15)
            he.a r0 = r0.y0(r2)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x13b4:
            r6 = r25
            com.google.gson.JsonObject r2 = r8.f38661b
            java.lang.String r0 = com.pokerstars.mf.w1.z(r2, r0)
            boolean r2 = we.p1.u(r0)
            if (r2 != 0) goto L_0x13c4
            r15 = r6
            goto L_0x13c5
        L_0x13c4:
            r15 = r0
        L_0x13c5:
            hf.i.p(r1, r15)
            goto L_0x2226
        L_0x13ca:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initResponsibleGamingHistoryAudit()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x13d8:
            com.pokerstars.casinog.fragments.b9 r0 = new com.pokerstars.casinog.fragments.b9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebCashier2Fragment r0 = r0.initBankIdValidation()
            com.google.gson.JsonObject r2 = r8.f38661b
            r3 = 1
            hf.i.A(r0, r1, r3, r4, r2)
            goto L_0x2226
        L_0x13e9:
            com.pokerstars.mf.k1 r0 = com.pokerstars.mf.k1.CONTROL_CENTER
            boolean r0 = r0.on()
            if (r0 == 0) goto L_0x2226
            com.pokerstars.casinog.fragments.y0 r0 = com.pokerstars.casinog.fragments.y0.c1()
            com.pokerstars.mf.y6$b r2 = com.pokerstars.mf.y6.b.DIALOG
            com.google.gson.JsonObject r3 = r8.f38661b
            hf.i.x(r0, r1, r2, r4, r3)
            goto L_0x2226
        L_0x13fe:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initAccountHistoryStatement()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x140c:
            r0 = 0
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1412:
            java.lang.String r0 = "TODO: Add functionality for Games Automation"
            r1 = 0
            ld.f0.N1(r0, r1)
            goto L_0x2226
        L_0x141a:
            com.google.gson.JsonObject r0 = r8.f38661b
            com.pokerstars.casinog.fragments.o0 r0 = com.pokerstars.casinog.fragments.o0.d2(r0)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.M(r0, r1, r2)
            goto L_0x2226
        L_0x1427:
            java.lang.String r0 = "pkr-tournament-rebuy"
            java.lang.String r2 = "sn.tournament.rebuy"
            de.r0 r0 = de.r0.p1(r0, r2)
            com.google.gson.JsonObject r5 = r8.f38661b
            com.pokerstars.mpbba.api.Navigator$AnimationType r6 = com.pokerstars.mpbba.api.Navigator.AnimationType.DEFAULT
            r2 = r12
            r3 = r4
            r4 = r5
            r5 = r6
            hf.i.y(r0, r1, r2, r3, r4, r5)
            goto L_0x2226
        L_0x143c:
            com.pokerstars.casinog.fragments.a9 r0 = new com.pokerstars.casinog.fragments.a9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebBonusesMode r2 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebBonusesMode.MINI_GAMES_TICKETS
            java.math.BigInteger r3 = new java.math.BigInteger
            java.lang.String r5 = java.lang.String.valueOf(r9)
            r3.<init>(r5)
            com.pokerstars.mf.y6$b r5 = com.pokerstars.mf.y6.b.PUSHED
            com.pokerstars.casinog.fragments.a9 r0 = r0.A0(r2, r3, r5)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1459:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initSettingsTimeZone()
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1469:
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r2 = "target"
            java.lang.String r19 = com.pokerstars.mf.w1.z(r0, r2)
            r15 = 1
            com.pokerstars.casinog.fragments.g3$i r17 = com.pokerstars.casinog.fragments.g3.i.NONE
            r18 = 0
            java.lang.String r13 = "TXTCLI_Account"
            java.lang.String r14 = "sports-settings"
            java.lang.String r16 = "sn.settings"
            com.pokerstars.casinog.fragments.g3 r0 = com.pokerstars.casinog.fragments.g3.q1(r13, r14, r15, r16, r17, r18, r19)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1487:
            com.google.gson.JsonObject r0 = r8.f38661b
            com.google.gson.JsonObject r6 = com.pokerstars.mf.w1.u(r0, r7)
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r2 = "panicStatus"
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r2)
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            com.google.gson.Gson r2 = new com.google.gson.Gson
            r2.<init>()
            java.lang.Class<com.pokerstars.mpsrv.PYRPanicSelfExcludeStatus> r3 = com.pokerstars.mpsrv.PYRPanicSelfExcludeStatus.class
            java.lang.Object r0 = r2.fromJson((java.lang.String) r0, r3)
            com.pokerstars.mpsrv.PYRPanicSelfExcludeStatus r0 = (com.pokerstars.mpsrv.PYRPanicSelfExcludeStatus) r0
            java.lang.String r2 = "panicStatus"
            r7.putSerializable(r2, r0)
            com.google.gson.JsonObject r0 = r8.f38661b
            r2 = -1
            int r5 = com.pokerstars.mf.w1.r(r0, r5, r2)
            java.lang.String r9 = "panic-acknowledgement"
            r0 = r26
            r2 = r4
            r3 = r12
            r4 = r9
            r0.M0(r1, r2, r3, r4, r5, r6, r7)
            goto L_0x2226
        L_0x14bf:
            com.pokerstars.casinog.fragments.q9 r0 = new com.pokerstars.casinog.fragments.q9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRestorePasswordFragment r0 = r0.init()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x14cd:
            de.x r0 = de.x.e2()
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.B(r0, r1, r4, r2)
            goto L_0x2226
        L_0x14d8:
            ff.b r0 = ff.a.c()
            gf.j r0 = r0.k()
            if (r0 == 0) goto L_0x2226
            androidx.fragment.app.Fragment r0 = r0.c()
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x14ed:
            com.pokerstars.mf.c r0 = f38659f
            r1 = 1000(0x3e8, double:4.94E-321)
            hf.z r3 = new hf.z
            r3.<init>()
            r0.a(r1, r3)
            goto L_0x2226
        L_0x14fb:
            ff.b r0 = ff.a.c()
            gf.j r0 = r0.k()
            if (r0 == 0) goto L_0x2226
            androidx.fragment.app.Fragment r0 = r0.g()
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1510:
            com.google.gson.JsonObject r0 = r8.f38661b
            r2 = r24
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r2)
            com.pokerstars.casinog.fragments.ib r0 = com.pokerstars.casinog.fragments.ib.z0(r12, r0)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1523:
            ce.h r0 = ce.h.B0()
            com.pokerstars.mpbba.api.Navigator$AnimationType r1 = com.pokerstars.mpbba.api.Navigator.AnimationType.NONE
            r2 = 0
            com.pokerstars.mf.g3.z(r0, r4, r1, r2)
            goto L_0x2226
        L_0x152f:
            r8.E0(r1, r4)
            goto L_0x2226
        L_0x1534:
            java.lang.String r0 = "biometric-activation"
            java.lang.String r9 = r8.V(r0)
            if (r9 == 0) goto L_0x2226
            boolean r0 = we.g0.F()
            if (r0 == 0) goto L_0x1567
            le.g0 r0 = new le.g0
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1058642330(0x3f19999a, float:0.6)
            r5 = 1056964608(0x3f000000, float:0.5)
            r6 = 1063675494(0x3f666666, float:0.9)
            r0.<init>(r2, r3, r5, r6)
            java.lang.String r10 = r1.e()
            r12 = 103(0x67, float:1.44E-43)
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 1
            java.lang.String r11 = "sn.fingerprint.activation"
            r16 = r0
            ce.c1 r0 = ce.c1.U1(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            goto L_0x1574
        L_0x1567:
            java.lang.String r0 = r1.e()
            r2 = 103(0x67, float:1.44E-43)
            java.lang.String r3 = "sn.fingerprint.activation"
            r5 = 0
            ce.c1 r0 = ce.c1.V1(r9, r0, r3, r2, r5)
        L_0x1574:
            com.pokerstars.mf.y6$b r2 = com.pokerstars.mf.y6.b.MODAL
            com.google.gson.JsonObject r3 = r8.f38661b
            hf.i.x(r0, r1, r2, r4, r3)
            com.pokerstars.mf.f4 r0 = com.pokerstars.mf.f4.l()
            java.lang.String r1 = "mfprefs_touchid_prompt_done"
            r2 = 1
            r0.z(r1, r2)
            hf.u0$d r0 = new hf.u0$d
            r0.<init>()
            f38656c = r0
            goto L_0x2226
        L_0x158e:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initSessionSummaryNotificationSetting()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x159c:
            boolean r0 = r4 instanceof com.pokerstars.casinog.fragments.g3
            if (r0 == 0) goto L_0x15a9
            androidx.fragment.app.Fragment r0 = com.pokerstars.mf.g3.r()
            boolean r0 = r0 instanceof com.pokerstars.casinog.fragments.c7
            if (r0 == 0) goto L_0x15a9
            r4 = 0
        L_0x15a9:
            com.pokerstars.casinog.fragments.b9 r0 = new com.pokerstars.casinog.fragments.b9
            r0.<init>()
            boolean r2 = we.g0.F()
            if (r2 == 0) goto L_0x15bc
            if (r11 == 0) goto L_0x15b9
            java.lang.String r10 = "@wide-screen-dialog"
            goto L_0x15bd
        L_0x15b9:
            java.lang.String r10 = "@wide-screen-dialog-no-navigation-bar"
            goto L_0x15bd
        L_0x15bc:
            r10 = 0
        L_0x15bd:
            com.pokerstars.casinog.fragments.b9 r0 = r0.A0(r11, r10)
            com.google.gson.JsonObject r2 = r8.f38661b
            r3 = 1
            hf.i.A(r0, r1, r3, r4, r2)
            goto L_0x2226
        L_0x15c9:
            java.lang.String r0 = "change_pin"
            boolean r0 = com.pokerstars.mf.b2.D(r0)
            if (r0 == 0) goto L_0x2226
            fe.i$b r0 = fe.i.f25346j0
            fe.i$d r2 = fe.i.d.CHANGE_PIN_STATE
            fe.i r0 = r0.c(r2)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x15e0:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.RESTRICT_CASINO_SESSION_REMINDER_SETTINGS
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initRestrictCasinoSessionReminder(r1)
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x15f0:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initAccountTournamentHistory()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x15fe:
            com.pokerstars.mpbba.api.PlatformApplication r0 = com.pokerstars.mpbba.api.PlatformApplication.getInstance()
            r0.openIdScanVerification()
            goto L_0x2226
        L_0x1607:
            r8.G(r4)
            com.pokerstars.casinog.fragments.a9 r0 = new com.pokerstars.casinog.fragments.a9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebBonusesMode r2 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebBonusesMode.RELEASE_BONUSES
            java.math.BigInteger r3 = new java.math.BigInteger
            java.lang.String r5 = java.lang.String.valueOf(r9)
            r3.<init>(r5)
            com.pokerstars.mf.y6$b r5 = com.pokerstars.mf.y6.b.PUSHED
            com.pokerstars.casinog.fragments.a9 r0 = r0.A0(r2, r3, r5)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1627:
            r8.G(r4)
            com.pokerstars.casinog.fragments.a9 r0 = new com.pokerstars.casinog.fragments.a9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebBonusesMode r2 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebBonusesMode.SPORTS_FREE_BETS
            java.math.BigInteger r3 = new java.math.BigInteger
            java.lang.String r5 = java.lang.String.valueOf(r9)
            r3.<init>(r5)
            com.pokerstars.mf.y6$b r5 = com.pokerstars.mf.y6.b.PUSHED
            com.pokerstars.casinog.fragments.a9 r0 = r0.A0(r2, r3, r5)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1647:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initAccountDetailsPhone()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1655:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initAccountDetailsEmail()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1663:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initRestrictSpend()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1671:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            java.lang.String r2 = r1.e()
            com.pokerstars.casinog.fragments.p9 r0 = r0.L0(r2)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1685:
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r15)
            com.pokerstars.casinog.fragments.i9 r2 = new com.pokerstars.casinog.fragments.i9
            r2.<init>()
            com.pokerstars.mpbba.api.components.WebLeaderBoardsFragment r0 = r2.init(r0)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x169b:
            we.k2.d()
            goto L_0x2226
        L_0x16a0:
            com.pokerstars.mf.MfStarsCRM r0 = com.pokerstars.mf.MfStarsCRM.o()
            hf.g0 r2 = new hf.g0
            r2.<init>(r8, r1)
            java.lang.String r1 = "POKERSTARSCASINONGWHATSNEW"
            r3 = 1
            r0.H(r1, r3, r2)
            goto L_0x2226
        L_0x16b1:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initSmsValidation()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x16bf:
            java.lang.String r0 = "sn.weak-password"
            boolean r0 = r0.equalsIgnoreCase(r3)
            com.pokerstars.mf.MfRAMService r2 = com.pokerstars.mf.MfRAMService.R1()
            boolean r2 = r2.T6()
            if (r2 == 0) goto L_0x16d4
            com.pokerstars.casinog.fragments.j0 r0 = com.pokerstars.casinog.fragments.j0.m1(r0)
            goto L_0x16e9
        L_0x16d4:
            if (r0 == 0) goto L_0x16e0
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initWeakPassword()
            goto L_0x16e9
        L_0x16e0:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initAccountDetailsPassword()
        L_0x16e9:
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x16f0:
            com.google.gson.JsonObject r2 = r8.f38661b
            java.lang.String r2 = com.pokerstars.mf.w1.z(r2, r15)
            com.pokerstars.mf.MfLobbyService r3 = com.pokerstars.mf.MfLobbyService.n1()
            com.google.gson.JsonObject r2 = r3.G1(r2)
            java.lang.String r3 = "resolverTag"
            java.lang.String r3 = com.pokerstars.mf.w1.z(r2, r3)
            java.lang.String r9 = com.pokerstars.mf.w1.z(r2, r0)
            java.lang.String r0 = "sn"
            java.lang.String r0 = com.pokerstars.mf.w1.z(r2, r0)
            boolean r2 = we.p1.u(r0)
            if (r2 == 0) goto L_0x1719
            java.lang.String r0 = com.pokerstars.mf.y6.n(r0)
            goto L_0x171b
        L_0x1719:
            java.lang.String r0 = "sn.gai.dontsend"
        L_0x171b:
            r11 = r0
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L_0x1732
            com.pokerstars.mf.g9 r0 = com.pokerstars.mf.g9.n()
            com.pokerstars.mpsrv.PYRWebTokenType r2 = com.pokerstars.mpsrv.PYRWebTokenType.PYRT_None
            hf.t0 r4 = new hf.t0
            r4.<init>(r8, r3, r1)
            r0.x(r3, r2, r4)
            goto L_0x2226
        L_0x1732:
            boolean r0 = android.webkit.URLUtil.isValidUrl(r9)
            if (r0 == 0) goto L_0x2226
            com.google.gson.JsonObject r0 = r8.f38661b
            com.google.gson.JsonObject r13 = com.pokerstars.mf.w1.u(r0, r7)
            java.lang.String r10 = r1.e()
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 1
            r18 = 1
            ce.c1 r0 = ce.c1.U1(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.B(r0, r1, r4, r2)
            goto L_0x2226
        L_0x1756:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.CASINO_SESSION_REMINDER_SETTINGS_ACCOUNT
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initRestrictCasinoSessionReminder(r1)
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1766:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.casinog.fragments.p9 r0 = r0.J0()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1774:
            r6 = r25
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r15)
            boolean r2 = we.p1.u(r0)
            if (r2 == 0) goto L_0x1784
            r15 = r6
            goto L_0x1785
        L_0x1784:
            r15 = r0
        L_0x1785:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.casinog.fragments.p9 r0 = r0.initCompleteAccountVerification(r15)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1795:
            com.google.gson.JsonObject r0 = r8.f38661b
            r2 = 1
            boolean r0 = com.pokerstars.mf.w1.p(r0, r6, r2)
            androidx.fragment.app.Fragment r2 = com.pokerstars.mf.g3.r()
            boolean r3 = com.pokerstars.casinog.fragments.c7.J1()
            if (r3 == 0) goto L_0x17ae
            boolean r3 = r2 instanceof com.pokerstars.casinog.fragments.ud
            if (r3 != 0) goto L_0x17ae
            com.pokerstars.casinog.fragments.c7 r2 = com.pokerstars.casinog.fragments.c7.D1()
        L_0x17ae:
            r3 = r2
            com.pokerstars.mpbba.api.Navigator$AnimationType r2 = com.pokerstars.mpbba.api.Navigator.AnimationType.DEFAULT
            boolean r5 = we.g0.F()
            if (r5 == 0) goto L_0x17bd
            boolean r4 = r4 instanceof com.pokerstars.casinog.fragments.ud
            if (r4 == 0) goto L_0x17bd
            com.pokerstars.mpbba.api.Navigator$AnimationType r2 = com.pokerstars.mpbba.api.Navigator.AnimationType.FADE_IN_OUT
        L_0x17bd:
            r5 = r2
            com.pokerstars.casinog.fragments.z8 r0 = com.pokerstars.casinog.fragments.z8.i1(r0)
            com.google.gson.JsonObject r4 = r8.f38661b
            r2 = r12
            hf.i.y(r0, r1, r2, r3, r4, r5)
            goto L_0x2226
        L_0x17ca:
            java.lang.String r0 = "change_pin"
            boolean r0 = com.pokerstars.mf.b2.D(r0)
            if (r0 == 0) goto L_0x17e1
            fe.i$b r0 = fe.i.f25346j0
            fe.i$d r2 = fe.i.d.ONBOARDING
            fe.i r0 = r0.c(r2)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x17e1:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initSettingsStarPin()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x17ef:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.casinog.fragments.p9 r0 = r0.H0()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x17fd:
            r26.Y()
            goto L_0x2226
        L_0x1802:
            com.pokerstars.mf.MfRAMService r0 = com.pokerstars.mf.MfRAMService.R1()
            boolean r0 = r0.Q6()
            if (r0 == 0) goto L_0x2226
            com.pokerstars.casinog.fragments.d1 r0 = com.pokerstars.casinog.fragments.d1.G0()
            com.pokerstars.mf.y6$b r2 = com.pokerstars.mf.y6.b.DIALOG
            com.google.gson.JsonObject r3 = r8.f38661b
            hf.i.x(r0, r1, r2, r4, r3)
            goto L_0x2226
        L_0x1819:
            java.lang.String r0 = "rg-fr-info"
            java.lang.String r13 = r8.V(r0)
            java.lang.String r15 = r8.S(r0)
            boolean r17 = r8.T(r0)
            boolean r18 = r8.U(r0)
            if (r13 == 0) goto L_0x2226
            if (r15 == 0) goto L_0x2226
            java.lang.String r14 = r1.e()
            r16 = -1
            ce.a1 r0 = ce.a1.Y1(r13, r14, r15, r16, r17, r18)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1840:
            com.pokerstars.casinog.fragments.a9 r0 = new com.pokerstars.casinog.fragments.a9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebBonusesMode r2 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebBonusesMode.SPORTS_BONUS_CASH
            java.math.BigInteger r3 = new java.math.BigInteger
            java.lang.String r5 = java.lang.String.valueOf(r9)
            r3.<init>(r5)
            com.pokerstars.mf.y6$b r5 = com.pokerstars.mf.y6.b.PUSHED
            com.pokerstars.casinog.fragments.a9 r0 = r0.A0(r2, r3, r5)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x185d:
            com.pokerstars.mpbba.api.Navigator$AnimationType r0 = com.pokerstars.mpbba.api.Navigator.AnimationType.DEFAULT
            androidx.fragment.app.Fragment r2 = com.pokerstars.mf.g3.r()
            boolean r3 = we.g0.F()
            if (r3 == 0) goto L_0x1872
            boolean r3 = r2 instanceof com.pokerstars.casinog.fragments.ud
            if (r3 == 0) goto L_0x1872
            com.pokerstars.mpbba.api.Navigator$AnimationType r0 = com.pokerstars.mpbba.api.Navigator.AnimationType.FADE_IN_OUT
            r5 = r0
            r3 = r2
            goto L_0x1874
        L_0x1872:
            r5 = r0
            r3 = r4
        L_0x1874:
            java.lang.String r0 = "pkr-tournament-blinds"
            de.q r0 = de.q.Q1(r0)
            com.google.gson.JsonObject r4 = r8.f38661b
            r2 = r12
            hf.i.y(r0, r1, r2, r3, r4, r5)
            goto L_0x2226
        L_0x1882:
            java.lang.String r0 = "pkr-tournament-add-on"
            java.lang.String r2 = "sn.tournament.add-on"
            de.r0 r0 = de.r0.p1(r0, r2)
            com.google.gson.JsonObject r5 = r8.f38661b
            com.pokerstars.mpbba.api.Navigator$AnimationType r6 = com.pokerstars.mpbba.api.Navigator.AnimationType.DEFAULT
            r2 = r12
            r3 = r4
            r4 = r5
            r5 = r6
            hf.i.y(r0, r1, r2, r3, r4, r5)
            goto L_0x2226
        L_0x1897:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initEmailVerification()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x18a5:
            com.pokerstars.casinog.fragments.qa r0 = com.pokerstars.casinog.fragments.qa.D1()
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x18b0:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initRestrictMaxPlayingTimeLimits()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x18be:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initRestrictPokerTournamentBuyIn()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x18cc:
            boolean r0 = com.pokerstars.mf.l1.i()
            com.pokerstars.casinog.fragments.g3$i r2 = com.pokerstars.casinog.fragments.g3.i.NONE
            java.lang.String r3 = "TXTCLI_Account"
            java.lang.String r5 = "account"
            java.lang.String r6 = "sn.account"
            com.pokerstars.casinog.fragments.g3 r0 = com.pokerstars.casinog.fragments.g3.p1(r3, r5, r0, r6, r2)
            com.pokerstars.mf.y6$b r2 = r8.H(r12)
            com.google.gson.JsonObject r3 = r8.f38661b
            hf.i.x(r0, r1, r2, r4, r3)
            goto L_0x2226
        L_0x18e7:
            com.google.gson.JsonObject r0 = r8.f38661b
            r2 = r23
            java.lang.String r13 = com.pokerstars.mf.w1.z(r0, r2)
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r2 = "title"
            java.lang.String r14 = com.pokerstars.mf.w1.z(r0, r2)
            if (r13 == 0) goto L_0x2226
            boolean r0 = r8.a0(r13)
            if (r0 == 0) goto L_0x1904
            com.pokerstars.casinog.fragments.b0 r0 = com.pokerstars.casinog.fragments.b0.Y0(r13, r14)
            goto L_0x191e
        L_0x1904:
            r15 = 0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "sn.all-games-"
            r0.append(r2)
            r0.append(r13)
            java.lang.String r16 = r0.toString()
            le.e r17 = le.e.DEFAULT
            r18 = 0
            com.pokerstars.casinog.fragments.a0 r0 = com.pokerstars.casinog.fragments.a0.d1(r13, r14, r15, r16, r17, r18)
        L_0x191e:
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1925:
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r2 = "target"
            java.lang.String r19 = com.pokerstars.mf.w1.z(r0, r2)
            r15 = 1
            com.pokerstars.casinog.fragments.g3$i r17 = com.pokerstars.casinog.fragments.g3.i.NONE
            r18 = 0
            java.lang.String r13 = "TXTCLI_Settings"
            java.lang.String r14 = "settings"
            java.lang.String r16 = "sn.settings"
            com.pokerstars.casinog.fragments.g3 r0 = com.pokerstars.casinog.fragments.g3.q1(r13, r14, r15, r16, r17, r18, r19)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1943:
            com.pokerstars.mf.MfRAMService r0 = com.pokerstars.mf.MfRAMService.R1()
            boolean r0 = r0.B3()
            if (r0 == 0) goto L_0x1950
            java.lang.String r0 = "sn.live_person_auth"
            goto L_0x1952
        L_0x1950:
            java.lang.String r0 = "sn.live_person"
        L_0x1952:
            com.google.gson.JsonObject r1 = r8.f38661b
            java.lang.String r2 = "d"
            r1.addProperty((java.lang.String) r2, (java.lang.String) r0)
            com.pokerstars.mf.y6 r1 = com.pokerstars.mf.y6.d()
            com.pokerstars.mf.v6 r0 = r1.e(r0)
            if (r0 == 0) goto L_0x2226
            r8.E0(r0, r4)
            goto L_0x2226
        L_0x1968:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initAccountHandHistory()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1976:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.casinog.fragments.p9 r0 = r0.initConfirmAccountDetails()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1984:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initConnectedAccounts()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1992:
            com.pokerstars.mf.MfLobbyService r0 = com.pokerstars.mf.MfLobbyService.n1()
            java.lang.String r0 = r0.b1()
            boolean r2 = we.p1.u(r0)
            if (r2 != 0) goto L_0x19b1
            com.pokerstars.mf.MfStarsCRM r0 = com.pokerstars.mf.MfStarsCRM.o()
            hf.m0 r2 = new hf.m0
            r2.<init>(r8, r1)
            java.lang.String r1 = "POKERSTARSCASINONGNEWGAMES"
            r3 = 1
            r0.H(r1, r3, r2)
            goto L_0x2226
        L_0x19b1:
            java.lang.String r2 = r1.e()
            com.pokerstars.casinog.fragments.z9 r0 = com.pokerstars.casinog.fragments.z9.Z1(r0, r2)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.M(r0, r1, r2)
            goto L_0x2226
        L_0x19c0:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initSettingsStarCode()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x19ce:
            r6 = r25
            r2 = 3
            com.google.gson.JsonObject r0 = r8.f38661b
            com.google.gson.JsonObject r7 = com.pokerstars.mf.w1.u(r0, r7)
            com.google.gson.JsonObject r0 = r8.f38661b
            r9 = -1
            int r5 = com.pokerstars.mf.w1.r(r0, r5, r9)
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r9 = "switch_brand_to"
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r9)
            int r9 = r3.hashCode()
            switch(r9) {
                case -828153778: goto L_0x1a14;
                case -650824967: goto L_0x1a08;
                case -163194109: goto L_0x19fc;
                case 255691399: goto L_0x19f0;
                default: goto L_0x19ed;
            }
        L_0x19ed:
            r21 = -1
            goto L_0x1a1f
        L_0x19f0:
            java.lang.String r9 = "sn.prompt-multi-state"
            boolean r3 = r3.equals(r9)
            if (r3 != 0) goto L_0x19f9
            goto L_0x19ed
        L_0x19f9:
            r21 = 3
            goto L_0x1a1f
        L_0x19fc:
            java.lang.String r2 = "sn.prompt-unsupported-state"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x1a05
            goto L_0x19ed
        L_0x1a05:
            r21 = 2
            goto L_0x1a1f
        L_0x1a08:
            java.lang.String r2 = "sn.prompt-migrate-state"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x1a11
            goto L_0x19ed
        L_0x1a11:
            r21 = 1
            goto L_0x1a1f
        L_0x1a14:
            java.lang.String r2 = "sn.prompt-confirm-state"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x1a1d
            goto L_0x19ed
        L_0x1a1d:
            r21 = 0
        L_0x1a1f:
            switch(r21) {
                case 0: goto L_0x1a2c;
                case 1: goto L_0x1a29;
                case 2: goto L_0x1a26;
                case 3: goto L_0x1a23;
                default: goto L_0x1a22;
            }
        L_0x1a22:
            goto L_0x1a2f
        L_0x1a23:
            java.lang.String r2 = "uni_multi_state"
            goto L_0x1a2e
        L_0x1a26:
            java.lang.String r2 = "uni_unsupported_state"
            goto L_0x1a2e
        L_0x1a29:
            java.lang.String r2 = "uni_migrate"
            goto L_0x1a2e
        L_0x1a2c:
            java.lang.String r2 = "uni_confirm_state"
        L_0x1a2e:
            r6 = r2
        L_0x1a2f:
            if (r0 != 0) goto L_0x1a3c
            r0 = r26
            r2 = r4
            r3 = r12
            r4 = r6
            r6 = r7
            r0.L0(r1, r2, r3, r4, r5, r6)
            goto L_0x2226
        L_0x1a3c:
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            java.lang.String r2 = "ng_brand"
            r9.putString(r2, r0)
            r0 = r26
            r2 = r4
            r3 = r12
            r4 = r6
            r6 = r7
            r7 = r9
            r0.M0(r1, r2, r3, r4, r5, r6, r7)
            goto L_0x2226
        L_0x1a52:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initChangePassword()
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1a62:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initAccountTournamentMoney()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1a70:
            androidx.fragment.app.Fragment r0 = com.pokerstars.mf.g3.r()
            boolean r2 = r0 instanceof ie.d
            if (r2 == 0) goto L_0x1a7d
            com.pokerstars.mpbba.api.Navigator$AnimationType r2 = com.pokerstars.mpbba.api.Navigator.AnimationType.SYMMETRIC
            com.pokerstars.mf.g3.e(r0, r2)
        L_0x1a7d:
            java.lang.String r0 = "sn.branded.lobby/wizard-results"
            boolean r0 = r0.equalsIgnoreCase(r3)
            if (r0 == 0) goto L_0x1a9a
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r2 = "wizardQuery"
            com.google.gson.JsonObject r0 = com.pokerstars.mf.w1.u(r0, r2)
            java.lang.Class<re.b> r2 = re.b.class
            java.lang.Object r0 = com.pokerstars.mf.w1.j(r0, r2)
            re.b r0 = (re.b) r0
            ie.e r0 = ie.e.g1(r0)
            goto L_0x1aa0
        L_0x1a9a:
            java.lang.String r0 = "2604669e5d1942d89e5acd65cd3c95e1.search-mtt"
            com.pokerstars.casinog.fragments.vb r0 = com.pokerstars.casinog.fragments.vb.n1(r0)
        L_0x1aa0:
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1aa7:
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r15)
            boolean r2 = we.g0.F()
            if (r2 == 0) goto L_0x1abc
            com.google.gson.JsonObject r2 = r8.f38661b
            java.lang.String r3 = "style"
            java.lang.String r5 = "@platform-screen-big-dialog-no-navigation-bar"
            r2.addProperty((java.lang.String) r3, (java.lang.String) r5)
        L_0x1abc:
            com.pokerstars.mf.j4 r2 = com.pokerstars.mf.j4.f31247a
            boolean r2 = r2.U()
            if (r2 == 0) goto L_0x1ae0
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            com.pokerstars.casinog.fragments.k7 r2 = new com.pokerstars.casinog.fragments.k7
            r2.<init>()
            r0.<init>(r2)
            java.lang.Object r2 = r0.get()
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
            com.pokerstars.mpbba.api.Navigator$AnimationType r3 = com.pokerstars.mpbba.api.Navigator.AnimationType.FADE_IN_OUT
            hf.y r5 = new hf.y
            r5.<init>(r8, r0, r1, r4)
            com.pokerstars.mf.g3.K(r2, r4, r3, r5)
            goto L_0x2226
        L_0x1ae0:
            com.pokerstars.casinog.fragments.o9 r2 = new com.pokerstars.casinog.fragments.o9
            r2.<init>()
            com.pokerstars.mpbba.api.components.WebRMForm2Fragment r0 = r2.init(r0)
            com.pokerstars.mf.y6$b r2 = com.pokerstars.mf.y6.b.ADAPT
            com.google.gson.JsonObject r3 = r8.f38661b
            hf.i.x(r0, r1, r2, r4, r3)
            goto L_0x2226
        L_0x1af2:
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r15)
            com.pokerstars.casinog.fragments.h9 r2 = new com.pokerstars.casinog.fragments.h9
            r2.<init>()
            com.pokerstars.casinog.fragments.h9 r0 = r2.A0(r0)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1b08:
            com.pokerstars.casinog.fragments.r8 r0 = com.pokerstars.casinog.fragments.r8.K0()
            com.pokerstars.mf.y6$b r2 = com.pokerstars.mf.y6.b.DIALOG
            com.google.gson.JsonObject r3 = r8.f38661b
            hf.i.x(r0, r1, r2, r4, r3)
            goto L_0x2226
        L_0x1b15:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initLoginHistory()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1b23:
            he.c r0 = new he.c
            r0.<init>()
            he.c r0 = r0.E0()
            com.google.gson.JsonObject r2 = r8.f38661b
            r3 = 0
            hf.i.x(r0, r1, r12, r3, r2)
            goto L_0x2226
        L_0x1b34:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initTaxEvents()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1b42:
            r3 = 0
            com.pokerstars.casinog.fragments.be r0 = new com.pokerstars.casinog.fragments.be
            r0.<init>()
            com.pokerstars.casinog.fragments.be r0 = r0.z0()
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r3, r2)
            goto L_0x2226
        L_0x1b53:
            java.lang.String r0 = "native_rsa"
            boolean r0 = com.pokerstars.mf.b2.D(r0)
            if (r0 == 0) goto L_0x1b66
            ee.f0 r0 = ee.f0.h1()
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1b66:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initRsaSecurityToken()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1b74:
            r6 = r25
            com.google.gson.JsonObject r1 = r8.f38661b
            java.lang.String r0 = com.pokerstars.mf.w1.z(r1, r0)
            boolean r1 = we.p1.u(r0)
            if (r1 != 0) goto L_0x1b84
            r15 = r6
            goto L_0x1b85
        L_0x1b84:
            r15 = r0
        L_0x1b85:
            we.c1 r0 = we.c1.f28629a
            java.lang.String r1 = "mc_eula"
            r0.g(r1, r15)
            goto L_0x2226
        L_0x1b8e:
            r0 = 0
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1b94:
            vf.k0 r0 = vf.k0.f40255a
            com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation r0 = r0.n()
            com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation r2 = com.pokerstars.mpbba.api.FragmentDelegate.ScreenOrientation.PORTRAIT
            if (r0 != r2) goto L_0x1ba6
            r0 = r22
            r2 = 1
            we.h.g(r0, r4, r2)
            goto L_0x2226
        L_0x1ba6:
            com.pokerstars.mpbba.api.Navigator$AnimationType r0 = com.pokerstars.mpbba.api.Navigator.AnimationType.DEFAULT
            androidx.fragment.app.Fragment r2 = com.pokerstars.mf.g3.r()
            boolean r5 = we.g0.F()
            if (r5 == 0) goto L_0x1bbb
            boolean r5 = r2 instanceof com.pokerstars.casinog.fragments.ud
            if (r5 == 0) goto L_0x1bbb
            com.pokerstars.mpbba.api.Navigator$AnimationType r0 = com.pokerstars.mpbba.api.Navigator.AnimationType.FADE_IN_OUT
            r5 = r0
            r4 = r2
            goto L_0x1bbc
        L_0x1bbb:
            r5 = r0
        L_0x1bbc:
            java.lang.String r0 = "pkr-tournament-info"
            de.r0 r0 = de.r0.p1(r0, r3)
            com.google.gson.JsonObject r6 = r8.f38661b
            r2 = r12
            r3 = r4
            r4 = r6
            hf.i.y(r0, r1, r2, r3, r4, r5)
            goto L_0x2226
        L_0x1bcc:
            com.pokerstars.casinog.fragments.u2 r0 = com.pokerstars.casinog.fragments.u2.G0()
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1bd7:
            boolean r0 = com.pokerstars.mf.l1.i()
            if (r0 == 0) goto L_0x1bea
            java.lang.String r0 = "sn.vegas"
            de.a0 r0 = de.a0.P1(r0)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.B(r0, r1, r4, r2)
            goto L_0x2226
        L_0x1bea:
            hf.i.K(r3)
            goto L_0x2226
        L_0x1bef:
            com.pokerstars.mf.MfRAMService r0 = com.pokerstars.mf.MfRAMService.R1()
            boolean r0 = r0.P4()
            if (r0 == 0) goto L_0x2226
            hf.i.K(r3)
            goto L_0x2226
        L_0x1bfe:
            jf.l r0 = jf.l.j0()
            r1 = 0
            r0.P(r1)
            goto L_0x2226
        L_0x1c08:
            r2 = r24
            com.pokerstars.casinog.fragments.x7 r0 = com.pokerstars.casinog.fragments.x7.p1()
            com.google.gson.JsonObject r3 = r8.f38661b
            java.lang.String r5 = "detail"
            com.google.gson.JsonObject r3 = com.pokerstars.mf.w1.u(r3, r5)
            boolean r5 = r3.has(r2)
            if (r5 == 0) goto L_0x1c27
            com.google.gson.JsonElement r2 = r3.get(r2)
            java.lang.String r2 = r2.getAsString()
            r0.Q1(r2)
        L_0x1c27:
            com.google.gson.JsonObject r2 = r8.f38661b
            r3 = 0
            hf.i.A(r0, r1, r3, r4, r2)
            goto L_0x2226
        L_0x1c2f:
            hf.i.v(r1, r4)
            goto L_0x2226
        L_0x1c34:
            hf.i.L()
            goto L_0x2226
        L_0x1c39:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initSettingsMultiCurrency()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1c47:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initRestrictLossLimit()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1c55:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.casinog.fragments.p9 r0 = r0.initRestrictCasinoLimit()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1c63:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initAccountCasinoGameHistory()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1c71:
            java.lang.String r0 = "pkr-wizard-cash-games"
            ie.d r0 = ie.d.G0(r0)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1c7e:
            com.google.gson.JsonObject r0 = r8.f38661b
            com.google.gson.JsonObject r6 = com.pokerstars.mf.w1.u(r0, r7)
            com.google.gson.JsonObject r0 = r8.f38661b
            r7 = -1
            int r5 = com.pokerstars.mf.w1.r(r0, r5, r7)
            java.lang.String r7 = "panic-info"
            r0 = r26
            r2 = r4
            r3 = r12
            r4 = r7
            r0.L0(r1, r2, r3, r4, r5, r6)
            goto L_0x2226
        L_0x1c97:
            r0 = 0
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1c9d:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initAccountPlayingHistory()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1cab:
            com.pokerstars.mf.MfRAMService r0 = com.pokerstars.mf.MfRAMService.R1()
            boolean r0 = r0.C3()
            if (r0 == 0) goto L_0x1cc8
            java.lang.String r0 = "skipDepositPostLogin"
            r3 = 0
            boolean r0 = com.pokerstars.mf.b2.i(r0, r3)
            if (r0 == 0) goto L_0x1cc8
            hf.n0 r0 = new hf.n0
            r0.<init>(r1)
            r2.Q(r8, r0)
            goto L_0x2226
        L_0x1cc8:
            com.pokerstars.casinog.fragments.h8 r0 = com.pokerstars.casinog.fragments.h8.K0()
            com.pokerstars.mf.y6$b r2 = com.pokerstars.mf.y6.b.DIALOG
            com.google.gson.JsonObject r3 = r8.f38661b
            hf.i.x(r0, r1, r2, r4, r3)
            goto L_0x2226
        L_0x1cd5:
            com.pokerstars.mf.k1 r0 = com.pokerstars.mf.k1.SW_MANAGE_CURRENCY
            boolean r0 = r0.on()
            if (r0 == 0) goto L_0x1ce6
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebCashierMode r0 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebCashierMode.MANAGE_CURRENCIES
            com.google.gson.JsonObject r1 = r8.f38661b
            r8.K0(r0, r1, r4)
            goto L_0x2226
        L_0x1ce6:
            com.pokerstars.casinog.fragments.b9 r0 = new com.pokerstars.casinog.fragments.b9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebCashier2Fragment r0 = r0.initManageCurrencies()
            com.google.gson.JsonObject r2 = r8.f38661b
            r3 = 1
            hf.i.A(r0, r1, r3, r4, r2)
            goto L_0x2226
        L_0x1cf7:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r2 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.EXCHANGE_LOSS_LIMITS
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initRamMode(r2)
            if (r0 == 0) goto L_0x2226
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1d0b:
            com.pokerstars.casinog.fragments.v9 r0 = new com.pokerstars.casinog.fragments.v9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebStarsRewardsOptInFragment r0 = r0.init()
            com.pokerstars.mf.y6$b r2 = r8.P0(r4, r12)
            com.google.gson.JsonObject r3 = r8.f38661b
            hf.i.x(r0, r1, r2, r4, r3)
            goto L_0x2226
        L_0x1d1f:
            if.b r0 = new if.b
            r0.<init>()
            com.google.gson.JsonObject r2 = r8.f38661b
            r0.a(r2, r1, r4)
            goto L_0x2226
        L_0x1d2b:
            he.e r0 = he.e.y0()
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1d36:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initRestrictPlayingTimeLimit()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1d44:
            de.p r0 = de.p.u1()
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1d4f:
            java.util.HashMap r0 = r26.Q()
            if (r0 == 0) goto L_0x2226
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>(r0)
            android.os.Bundle r0 = com.pokerstars.mpbba.api.components.WebRamFragment.getBlockSelfExclusionLoginBundle(r2)
            r8.I0(r1, r4, r12, r0)
            goto L_0x2226
        L_0x1d63:
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r15)
            if (r0 == 0) goto L_0x2226
            com.pokerstars.mf.y6$b r2 = com.pokerstars.mf.y6.b.DIALOG
            if (r12 == r2) goto L_0x1d82
            com.pokerstars.mf.y6$b r2 = com.pokerstars.mf.y6.b.WIDE_DIALOG
            if (r12 == r2) goto L_0x1d82
            com.pokerstars.mf.y6$b r2 = com.pokerstars.mf.y6.b.PUSHED
            if (r12 != r2) goto L_0x1d80
            if (r4 == 0) goto L_0x1d80
            boolean r2 = com.pokerstars.mf.g3.u(r4)
            if (r2 == 0) goto L_0x1d80
            goto L_0x1d82
        L_0x1d80:
            r5 = 0
            goto L_0x1d83
        L_0x1d82:
            r5 = 1
        L_0x1d83:
            com.pokerstars.casinog.fragments.vd r0 = com.pokerstars.casinog.fragments.vd.f1(r0, r5)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1d8e:
            com.pokerstars.mf.k1 r0 = com.pokerstars.mf.k1.NATIVE_CHANGE_ADDRESS
            boolean r0 = r0.on()
            if (r0 == 0) goto L_0x1da0
            hf.s0 r0 = new hf.s0
            r0.<init>(r8, r1, r4)
            wf.b0.b(r0)
            goto L_0x2226
        L_0x1da0:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initAccountDetailsAddress()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1dae:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.ACTIVITY_SUMMARY_REPORT
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initRamMode(r1)
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1dbe:
            java.lang.String r0 = "biometric-enrollment"
            java.lang.String r0 = r8.V(r0)
            if (r0 == 0) goto L_0x2226
            java.lang.String r2 = r1.e()
            r3 = 104(0x68, float:1.46E-43)
            java.lang.String r5 = "sn.fingerprint.enrollment"
            r6 = 0
            ce.c1 r0 = ce.c1.V1(r0, r2, r5, r3, r6)
            com.pokerstars.mf.y6$b r2 = com.pokerstars.mf.y6.b.DIALOG
            com.google.gson.JsonObject r3 = r8.f38661b
            hf.i.x(r0, r1, r2, r4, r3)
            hf.u0$e r0 = new hf.u0$e
            r0.<init>()
            f38656c = r0
            goto L_0x2226
        L_0x1de3:
            hf.p0 r0 = new hf.p0
            r0.<init>(r8, r1, r12, r4)
            wf.b0.h(r0)
            goto L_0x2226
        L_0x1ded:
            r2 = r23
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r2)
            de.l0 r0 = de.l0.L1(r0)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1e00:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initRestrictNumberOfLogins()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1e0e:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r2 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.OCCUPATION
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initRamMode(r2)
            r8.D0(r0, r1, r12, r4)
            goto L_0x2226
        L_0x1e1e:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initAccumulatedBuyInLimits()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1e2c:
            com.pokerstars.casinog.fragments.u9 r0 = new com.pokerstars.casinog.fragments.u9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebStarsRewardsInfoFragment r0 = r0.init()
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1e3c:
            he.f r0 = he.f.y0()
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1e47:
            java.lang.String r0 = "pkr-wizard"
            ie.d r0 = ie.d.G0(r0)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1e54:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initSelfExclude24Hours()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1e62:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            java.lang.String r1 = r1.e()
            com.pokerstars.casinog.fragments.p9 r0 = r0.K0(r1)
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1e74:
            hf.i.N(r1, r4)
            goto L_0x2226
        L_0x1e79:
            java.lang.String r0 = "update-app"
            java.lang.String r0 = r8.V(r0)
            if (r0 == 0) goto L_0x1e97
            boolean r2 = we.p1.u(r0)
            if (r2 == 0) goto L_0x1e97
            java.lang.String r1 = r1.e()
            com.pokerstars.casinog.fragments.zd r0 = com.pokerstars.casinog.fragments.zd.Q1(r0, r1, r3)
            com.pokerstars.mpbba.api.Navigator$AnimationType r1 = com.pokerstars.mpbba.api.Navigator.AnimationType.FADE_IN_OUT
            r2 = 0
            com.pokerstars.mf.g3.D(r0, r1, r2)
            goto L_0x2226
        L_0x1e97:
            jf.l r0 = jf.l.j0()
            java.lang.Class<jf.u0> r1 = jf.u0.class
            r0.g0(r1)
            goto L_0x2226
        L_0x1ea2:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initOneTimePin()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x1eb0:
            r2 = r23
            java.lang.String r0 = "sn.homegames"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x1ebd
            java.lang.String r0 = "poker-homegames_all"
            goto L_0x1ec3
        L_0x1ebd:
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r2)
        L_0x1ec3:
            if (r0 == 0) goto L_0x2226
            com.google.gson.JsonObject r2 = r8.f38661b
            java.lang.String r3 = "title"
            java.lang.String r2 = com.pokerstars.mf.w1.z(r2, r3)
            com.google.gson.JsonObject r3 = r8.f38661b
            java.lang.String r5 = "styleId"
            java.lang.String r3 = com.pokerstars.mf.w1.z(r3, r5)
            com.pokerstars.mf.k1 r5 = com.pokerstars.mf.k1.DYNAMIC_POKER_CATEGORY_NAMES
            boolean r5 = r5.on()
            if (r5 == 0) goto L_0x1f00
            r6 = 6
            java.lang.String r5 = r0.substring(r6)
            java.lang.String r5 = r5.trim()
            java.util.LinkedHashMap r6 = vf.k.c()
            java.lang.Object r5 = r6.get(r5)
            vf.k$a r5 = (vf.k.a) r5
            if (r5 == 0) goto L_0x1f00
            java.lang.String r6 = r5.a()
            boolean r6 = we.p1.u(r6)
            if (r6 == 0) goto L_0x1f00
            java.lang.String r2 = r5.a()
        L_0x1f00:
            com.pokerstars.casinog.fragments.ua r0 = com.pokerstars.casinog.fragments.ua.o1(r0, r2, r3)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1f0b:
            com.pokerstars.casinog.fragments.r9 r0 = new com.pokerstars.casinog.fragments.r9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebSignUpFragment r0 = r0.init()
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x1f1b:
            r0 = r22
            r2 = 3
            r5 = 4
            r6 = 6
            r7 = -1
            boolean r10 = xf.d.n()
            if (r10 != 0) goto L_0x2226
            int r10 = r3.hashCode()
            switch(r10) {
                case -2004126779: goto L_0x1fa2;
                case -1988521358: goto L_0x1f97;
                case -1188066088: goto L_0x1f8c;
                case -1121331589: goto L_0x1f81;
                case -1120918111: goto L_0x1f78;
                case -899540470: goto L_0x1f6d;
                case -426636509: goto L_0x1f62;
                case -320517864: goto L_0x1f57;
                case 397224712: goto L_0x1f4b;
                case 586219475: goto L_0x1f3e;
                case 1840694405: goto L_0x1f31;
                default: goto L_0x1f2e;
            }
        L_0x1f2e:
            r5 = -1
            goto L_0x1fac
        L_0x1f31:
            java.lang.String r2 = "sn.chests"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x1f3a
            goto L_0x1f2e
        L_0x1f3a:
            r5 = 10
            goto L_0x1fac
        L_0x1f3e:
            java.lang.String r2 = "sn.freemium"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x1f47
            goto L_0x1f2e
        L_0x1f47:
            r5 = 9
            goto L_0x1fac
        L_0x1f4b:
            java.lang.String r2 = "sn.chest.opening.game"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x1f54
            goto L_0x1f2e
        L_0x1f54:
            r5 = 8
            goto L_0x1fac
        L_0x1f57:
            java.lang.String r2 = "sn.chest.opening"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x1f60
            goto L_0x1f2e
        L_0x1f60:
            r5 = 7
            goto L_0x1fac
        L_0x1f62:
            java.lang.String r2 = "sn.tournament.detail"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x1f6b
            goto L_0x1f2e
        L_0x1f6b:
            r5 = 6
            goto L_0x1fac
        L_0x1f6d:
            java.lang.String r2 = "sn.vip"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x1f76
            goto L_0x1f2e
        L_0x1f76:
            r5 = 5
            goto L_0x1fac
        L_0x1f78:
            java.lang.String r2 = "sn.the-rail"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x1fac
            goto L_0x1f2e
        L_0x1f81:
            java.lang.String r5 = "sn.the-deal"
            boolean r5 = r3.equals(r5)
            if (r5 != 0) goto L_0x1f8a
            goto L_0x1f2e
        L_0x1f8a:
            r5 = 3
            goto L_0x1fac
        L_0x1f8c:
            java.lang.String r2 = "sn.buyin"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x1f95
            goto L_0x1f2e
        L_0x1f95:
            r5 = 2
            goto L_0x1fac
        L_0x1f97:
            java.lang.String r2 = "sn.sports"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x1fa0
            goto L_0x1f2e
        L_0x1fa0:
            r5 = 1
            goto L_0x1fac
        L_0x1fa2:
            java.lang.String r2 = "sn.races-select-game"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x1fab
            goto L_0x1f2e
        L_0x1fab:
            r5 = 0
        L_0x1fac:
            switch(r5) {
                case 0: goto L_0x20c4;
                case 1: goto L_0x20bf;
                case 2: goto L_0x209e;
                case 3: goto L_0x2098;
                case 4: goto L_0x208d;
                case 5: goto L_0x205a;
                case 6: goto L_0x2036;
                case 7: goto L_0x1ff9;
                case 8: goto L_0x1ff9;
                case 9: goto L_0x1fc9;
                case 10: goto L_0x1fb1;
                default: goto L_0x1faf;
            }
        L_0x1faf:
            goto L_0x2226
        L_0x1fb1:
            com.pokerstars.mf.MfRAMService r0 = com.pokerstars.mf.MfRAMService.R1()
            com.pokerstars.mpsrv.PYRStarsRewardStatus r0 = r0.m2()
            if (r0 != 0) goto L_0x1fc4
            hf.u0$a r0 = new hf.u0$a
            r0.<init>(r1, r4, r12)
            f38657d = r0
            goto L_0x2226
        L_0x1fc4:
            r8.B0(r1, r4, r12)
            goto L_0x2226
        L_0x1fc9:
            androidx.fragment.app.Fragment r0 = com.pokerstars.mf.g3.r()
            boolean r0 = r0 instanceof com.pokerstars.casinog.fragments.c7
            if (r0 == 0) goto L_0x1fd3
            r3 = 0
            goto L_0x1fd4
        L_0x1fd3:
            r3 = r4
        L_0x1fd4:
            boolean r0 = we.g0.F()
            if (r0 != 0) goto L_0x1fe2
            boolean r0 = r3 instanceof com.pokerstars.casinog.fragments.be
            if (r0 == 0) goto L_0x1fdf
            goto L_0x1fe2
        L_0x1fdf:
            com.pokerstars.mf.y6$b r0 = com.pokerstars.mf.y6.b.PUSHED
            goto L_0x1fe4
        L_0x1fe2:
            com.pokerstars.mf.y6$b r0 = com.pokerstars.mf.y6.b.DIALOG
        L_0x1fe4:
            r2 = r0
            com.pokerstars.casinog.fragments.f9 r0 = new com.pokerstars.casinog.fragments.f9
            r0.<init>()
            com.pokerstars.casinog.fragments.f9 r0 = r0.init()
            com.google.gson.JsonObject r4 = r8.f38661b
            r5 = 0
            r6 = 0
            com.pokerstars.mpbba.api.Navigator$DialogPriority r7 = com.pokerstars.mpbba.api.Navigator.DialogPriority.ELEVATED
            hf.i.z(r0, r1, r2, r3, r4, r5, r6, r7)
            goto L_0x2226
        L_0x1ff9:
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r15)
            com.pokerstars.casinog.fragments.d9 r2 = new com.pokerstars.casinog.fragments.d9
            r2.<init>()
            boolean r3 = we.p1.u(r0)
            if (r3 == 0) goto L_0x200e
            r2.init(r0)
            goto L_0x2011
        L_0x200e:
            r2.init()
        L_0x2011:
            if (r4 != 0) goto L_0x2017
            androidx.fragment.app.Fragment r4 = com.pokerstars.mf.g3.r()
        L_0x2017:
            boolean r0 = r4 instanceof com.pokerstars.casinog.fragments.s9
            if (r0 == 0) goto L_0x202f
            boolean r0 = we.g0.F()
            if (r0 == 0) goto L_0x202f
            android.os.Handler r0 = ld.f0.M
            hf.r0 r3 = new hf.r0
            r3.<init>(r8, r2, r1, r12)
            r1 = 600(0x258, double:2.964E-321)
            r0.postDelayed(r3, r1)
            goto L_0x2226
        L_0x202f:
            com.google.gson.JsonObject r0 = r8.f38661b
            hf.i.x(r2, r1, r12, r4, r0)
            goto L_0x2226
        L_0x2036:
            if (r4 == 0) goto L_0x203f
            android.view.View r2 = r4.getView()
            we.i2.l(r2)
        L_0x203f:
            vf.k0 r2 = vf.k0.f40255a
            com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation r2 = r2.n()
            com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation r3 = com.pokerstars.mpbba.api.FragmentDelegate.ScreenOrientation.PORTRAIT
            if (r2 != r3) goto L_0x204f
            r2 = 1
            we.h.g(r0, r4, r2)
            goto L_0x2226
        L_0x204f:
            com.pokerstars.casinog.fragments.ud r0 = com.pokerstars.casinog.fragments.ud.k1()
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x205a:
            androidx.fragment.app.Fragment r0 = com.pokerstars.mf.g3.r()
            boolean r0 = r0 instanceof ce.c1
            if (r0 != 0) goto L_0x207b
            boolean r0 = we.g0.F()
            if (r0 == 0) goto L_0x2069
            goto L_0x207b
        L_0x2069:
            com.pokerstars.casinog.fragments.x9 r0 = new com.pokerstars.casinog.fragments.x9
            r0.<init>()
            com.pokerstars.mf.y6$b r2 = com.pokerstars.mf.y6.b.PUSHED
            com.pokerstars.casinog.fragments.x9 r0 = r0.B0(r2)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x207b:
            com.pokerstars.casinog.fragments.x9 r0 = new com.pokerstars.casinog.fragments.x9
            r0.<init>()
            com.pokerstars.mf.y6$b r2 = com.pokerstars.mf.y6.b.OVERLAY
            com.pokerstars.casinog.fragments.x9 r0 = r0.B0(r2)
            com.google.gson.JsonObject r3 = r8.f38661b
            hf.i.x(r0, r1, r2, r4, r3)
            goto L_0x2226
        L_0x208d:
            com.pokerstars.casinog.fragments.u8 r0 = com.pokerstars.casinog.fragments.u8.e1()
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x2098:
            r0 = 0
            vf.k0.u(r0)
            goto L_0x2226
        L_0x209e:
            vf.k0 r1 = vf.k0.f40255a
            com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation r1 = r1.n()
            com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation r2 = com.pokerstars.mpbba.api.FragmentDelegate.ScreenOrientation.PORTRAIT
            if (r1 != r2) goto L_0x20b2
            androidx.fragment.app.Fragment r1 = com.pokerstars.mf.g3.r()
            r2 = 1
            we.h.g(r0, r1, r2)
            goto L_0x2226
        L_0x20b2:
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r1 = "game_type_name"
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r1)
            hf.i.w(r0, r4)
            goto L_0x2226
        L_0x20bf:
            hf.i.K(r3)
            goto L_0x2226
        L_0x20c4:
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r2 = "raceID"
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r2)
            if (r0 == 0) goto L_0x2226
            com.pokerstars.casinog.fragments.e1 r0 = com.pokerstars.casinog.fragments.e1.a1(r0)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x20d9:
            com.pokerstars.mf.k1 r0 = com.pokerstars.mf.k1.SW_TRANSACTION_HISTORY
            boolean r0 = r0.on()
            if (r0 == 0) goto L_0x20ea
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebCashierMode r0 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebCashierMode.HISTORY
            com.google.gson.JsonObject r1 = r8.f38661b
            r8.K0(r0, r1, r4)
            goto L_0x2226
        L_0x20ea:
            com.pokerstars.casinog.fragments.b9 r0 = new com.pokerstars.casinog.fragments.b9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebCashier2Fragment r0 = r0.initHistory()
            com.google.gson.JsonObject r2 = r8.f38661b
            r3 = 1
            hf.i.A(r0, r1, r3, r4, r2)
            goto L_0x2226
        L_0x20fb:
            com.pokerstars.mpbba.api.Navigator$AnimationType r0 = com.pokerstars.mpbba.api.Navigator.AnimationType.DEFAULT
            androidx.fragment.app.Fragment r2 = com.pokerstars.mf.g3.r()
            boolean r3 = we.g0.F()
            if (r3 == 0) goto L_0x2110
            boolean r3 = r2 instanceof com.pokerstars.casinog.fragments.ud
            if (r3 == 0) goto L_0x2110
            com.pokerstars.mpbba.api.Navigator$AnimationType r0 = com.pokerstars.mpbba.api.Navigator.AnimationType.FADE_IN_OUT
            r5 = r0
            r3 = r2
            goto L_0x2112
        L_0x2110:
            r5 = r0
            r3 = r4
        L_0x2112:
            com.google.gson.JsonObject r0 = r8.f38661b
            r2 = 1
            boolean r0 = com.pokerstars.mf.w1.p(r0, r6, r2)
            boolean r2 = we.g0.z()
            if (r2 == 0) goto L_0x2122
            java.lang.String r2 = "pkr-tournament-prizes"
            goto L_0x2124
        L_0x2122:
            java.lang.String r2 = "pkr-tournament-prizes-land"
        L_0x2124:
            java.lang.String r4 = "sn.tournament.prizes"
            de.w0 r0 = de.w0.L1(r2, r4, r0)
            com.google.gson.JsonObject r4 = r8.f38661b
            r2 = r12
            hf.i.y(r0, r1, r2, r3, r4, r5)
            goto L_0x2226
        L_0x2132:
            r0 = 1
            de.f0 r0 = de.f0.d1(r0)
            com.google.gson.JsonObject r2 = r8.f38661b
            hf.i.x(r0, r1, r12, r4, r2)
            goto L_0x2226
        L_0x213e:
            com.pokerstars.mf.MfRAMService r0 = com.pokerstars.mf.MfRAMService.R1()
            boolean r0 = r0.c3()
            if (r0 == 0) goto L_0x2226
            hf.i.K(r3)
            goto L_0x2226
        L_0x214d:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initSettingsCommunicationPrefs()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x215b:
            r8.J0(r1, r3, r4, r12)
            goto L_0x2226
        L_0x2160:
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r2 = "with_fsb"
            r3 = 0
            boolean r0 = com.pokerstars.mf.w1.p(r0, r2, r3)
            if (r0 == 0) goto L_0x217a
            boolean r0 = com.pokerstars.mf.s1.B()
            if (r0 != 0) goto L_0x217a
            hf.u0$b r0 = new hf.u0$b
            r0.<init>(r1)
            f38657d = r0
            goto L_0x2226
        L_0x217a:
            boolean r0 = com.pokerstars.mf.t1.n()
            if (r0 == 0) goto L_0x2187
            com.google.gson.JsonObject r0 = r8.f38661b
            hf.i.D(r0, r1, r4)
            goto L_0x2226
        L_0x2187:
            hf.u0$c r0 = new hf.u0$c
            r0.<init>(r1)
            f38657d = r0
            goto L_0x2226
        L_0x2190:
            com.pokerstars.casinog.fragments.p9 r0 = new com.pokerstars.casinog.fragments.p9
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebRamFragment r0 = r0.initAams()
            r8.N0(r0, r12, r4)
            goto L_0x2226
        L_0x219e:
            we.h.r(r27)
            goto L_0x2226
        L_0x21a3:
            com.google.gson.JsonObject r0 = r8.f38661b
            java.lang.String r1 = "detail"
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r1)
            java.lang.String r1 = "sn.prompt-migrate-source-app"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x21cb
            com.pokerstars.mpsrv.PYRLicense r0 = com.pokerstars.mpsrv.Authentication.getMigrationTargetSiteId()
            tf.q r0 = tf.q.f(r0)
            if (r0 == 0) goto L_0x21c8
            com.pokerstars.mf.MfLobbyService r1 = com.pokerstars.mf.MfLobbyService.n1()
            java.lang.String r2 = "migrate-source-app"
            java.lang.String r20 = r1.y1(r0, r2)
            goto L_0x21fe
        L_0x21c8:
            r20 = 0
            goto L_0x21fe
        L_0x21cb:
            tf.q r0 = tf.q.f39879u0
            java.lang.String r0 = r0.o()
            com.pokerstars.mf.k1 r1 = com.pokerstars.mf.k1.MIGRATE_TO_POKER
            boolean r1 = r1.on()
            if (r1 == 0) goto L_0x21e4
            com.pokerstars.mf.MfLobbyService r1 = com.pokerstars.mf.MfLobbyService.n1()
            java.lang.String r2 = "migrate-to-poker"
            java.lang.String r20 = r1.w1(r0, r2)
            goto L_0x21e6
        L_0x21e4:
            r20 = 0
        L_0x21e6:
            boolean r1 = android.text.TextUtils.isEmpty(r20)
            if (r1 == 0) goto L_0x21fe
            com.pokerstars.mf.k1 r1 = com.pokerstars.mf.k1.SELF_HOSTED_2_PLAY_STORE
            boolean r1 = r1.on()
            if (r1 == 0) goto L_0x21fe
            com.pokerstars.mf.MfLobbyService r1 = com.pokerstars.mf.MfLobbyService.n1()
            java.lang.String r2 = "selfHosted2playStore"
            java.lang.String r20 = r1.w1(r0, r2)
        L_0x21fe:
            r0 = r20
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L_0x220e
            ld.f0 r1 = ld.f0.A0()
            r1.openExternalUrl(r0)
            goto L_0x2226
        L_0x220e:
            boolean r0 = we.q0.d()
            if (r0 == 0) goto L_0x221c
            android.content.Context r0 = ld.f0.y0()
            we.q0.g(r0)
            goto L_0x2226
        L_0x221c:
            com.pokerstars.casinog.fragments.xd r0 = com.pokerstars.casinog.fragments.xd.F0()
            com.pokerstars.mpbba.api.Navigator$AnimationType r1 = com.pokerstars.mpbba.api.Navigator.AnimationType.FADE_IN_OUT
            r2 = 0
            com.pokerstars.mf.g3.z(r0, r2, r1, r2)
        L_0x2226:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: hf.u0.a(androidx.fragment.app.Fragment):void");
    }
}
