package hf;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import ce.z0;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.c7;
import com.pokerstars.casinog.fragments.x7;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.n1;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.s1;
import com.pokerstars.mf.v6;
import com.pokerstars.mf.w;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import jf.a;
import jf.j0;
import jf.l;
import jf.x;
import ld.f0;
import se.r0;
import tf.q;
import vf.k0;
import we.b2;
import we.h;
import we.j;
import we.n0;
import we.p1;

public class i {

    /* renamed from: c  reason: collision with root package name */
    public static final String f38600c = b2.a();

    /* renamed from: d  reason: collision with root package name */
    private static final i f38601d = new i();
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public static v6 f38602e;

    /* renamed from: a  reason: collision with root package name */
    private final Set<String> f38603a = new HashSet();
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private j f38604b;

    class a implements a.C0674a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f38605a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Fragment f38606b;

        a(b bVar, Fragment fragment) {
            this.f38605a = bVar;
            this.f38606b = fragment;
        }

        public void a() {
        }

        public void onCompleted() {
            if (!MfRAMService.R1().C3()) {
                this.f38605a.a(this.f38606b);
            }
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f38607a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f38608b;

        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|15|16|17|18|20) */
        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|5|6|7|9|10|11|12|13|14|15|16|17|18|20) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0038 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0043 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x004e */
        static {
            /*
                com.pokerstars.mpsrv.PYRLicense[] r0 = com.pokerstars.mpsrv.PYRLicense.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f38608b = r0
                r1 = 1
                com.pokerstars.mpsrv.PYRLicense r2 = com.pokerstars.mpsrv.PYRLicense.PYRL_PT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f38608b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpsrv.PYRLicense r3 = com.pokerstars.mpsrv.PYRLicense.PYRL_ES     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                com.pokerstars.mf.y6$b[] r2 = com.pokerstars.mf.y6.b.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f38607a = r2
                com.pokerstars.mf.y6$b r3 = com.pokerstars.mf.y6.b.WIDE_DIALOG     // Catch:{ NoSuchFieldError -> 0x002e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002e }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002e }
            L_0x002e:
                int[] r1 = f38607a     // Catch:{ NoSuchFieldError -> 0x0038 }
                com.pokerstars.mf.y6$b r2 = com.pokerstars.mf.y6.b.DIALOG     // Catch:{ NoSuchFieldError -> 0x0038 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0038 }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x0038 }
            L_0x0038:
                int[] r0 = f38607a     // Catch:{ NoSuchFieldError -> 0x0043 }
                com.pokerstars.mf.y6$b r1 = com.pokerstars.mf.y6.b.PUSHED     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r0 = f38607a     // Catch:{ NoSuchFieldError -> 0x004e }
                com.pokerstars.mf.y6$b r1 = com.pokerstars.mf.y6.b.MODAL     // Catch:{ NoSuchFieldError -> 0x004e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r0 = f38607a     // Catch:{ NoSuchFieldError -> 0x0059 }
                com.pokerstars.mf.y6$b r1 = com.pokerstars.mf.y6.b.OVERLAY     // Catch:{ NoSuchFieldError -> 0x0059 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0059 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0059 }
            L_0x0059:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: hf.i.b.<clinit>():void");
        }
    }

    private i() {
    }

    @Nullable
    public static String A(@NonNull Fragment fragment, @NonNull v6 v6Var, boolean z10, @Nullable Fragment fragment2, @Nullable JsonObject jsonObject) {
        return x(fragment, v6Var, z10 ? y6.b.DIALOG : y6.b.PUSHED, fragment2, jsonObject);
    }

    public static void B(@NonNull Fragment fragment, @NonNull v6 v6Var, @Nullable Fragment fragment2, @Nullable JsonObject jsonObject) {
        x(fragment, v6Var, y6.b.MODAL, fragment2, jsonObject);
    }

    public static void C(@NonNull Fragment fragment, @NonNull v6 v6Var, @Nullable Fragment fragment2, @Nullable JsonObject jsonObject, @Nullable Object obj) {
        z(fragment, v6Var, y6.b.MODAL, fragment2, jsonObject, (Navigator.AnimationType) null, obj, (Navigator.DialogPriority) null);
    }

    static void D(@NonNull JsonObject jsonObject, @NonNull v6 v6Var, @Nullable Fragment fragment) {
        if (j.e(jsonObject, v6Var)) {
            long w10 = w1.w(jsonObject, "game_g_type", 0);
            long w11 = w1.w(jsonObject, "game_v_type", 0);
            String z10 = w1.z(jsonObject, "game_context");
            o3 q10 = s1.q(w10, w11);
            if (q10 != null) {
                String E = q10.E();
                if (j.f(p1.u(E))) {
                    if (z10 == null) {
                        z10 = "internal.deep-link";
                    }
                    n1 n1Var = new n1(q10, z10);
                    n1Var.d(System.currentTimeMillis());
                    if (fragment == null || !g3.u(fragment)) {
                        int z11 = k0.z(E, 2);
                        if (z11 < 0) {
                            r0.y1(n1Var);
                            return;
                        }
                        k0.c0(z11);
                        k0.h0();
                        return;
                    }
                    g3.f(fragment, Navigator.AnimationType.SYMMETRIC, new g(n1Var));
                }
            }
        }
    }

    public static void E(@Nullable Runnable runnable) {
        h.h(z2.n("TXTCLI_We_are_sorry_but_playing_Real__ELL"), (Fragment) null, true, runnable);
    }

    public static boolean F() {
        LinkedList<String> linkedList = new LinkedList<>();
        LinkedList linkedList2 = new LinkedList();
        if (!MfRAMService.R1().a7()) {
            int i10 = b.f38608b[q.l().J().ordinal()];
            if (i10 == 1) {
                linkedList.add("TXTCLI_Please_note_that_your_account__ELL");
                linkedList.add("TXTCLI_You_are_only_able_to_access_yo_ELL");
            } else if (i10 != 2) {
                linkedList2.add(z2.o("TXTCLI_Unfortunately_you_are_not_perm_ELL", f0.A0().getAppName()));
            } else {
                linkedList.add("TXTACL_Your_account_privileges_have_b_ELL_1");
                linkedList.add("TXTACL_You_can_still_make_withdrawals_ELL");
                linkedList.add("TXTACL_For_more_informationX_please_v_ELL");
            }
        } else {
            linkedList.add("TXTCLI_We_cannot_proceed_with_your_re_ELL_2");
            linkedList.add("TXTCLI_Your_playing_privileges_have_b_ELL_3");
            linkedList.add("TXTCLI_If_you_have_any_questionsX_ple_ELL_16");
        }
        for (String n10 : linkedList) {
            linkedList2.add(z2.n(n10));
        }
        String join = TextUtils.join("<br><br>", linkedList2);
        if (!p1.u(join)) {
            return false;
        }
        h.g(join, (Fragment) null, true);
        return true;
    }

    public static void G(@Nullable Runnable runnable) {
        h.h(TextUtils.join("\n\n", new String[]{z2.n("TXTCLI_Please_note_that_your_account__ELL"), z2.n("TXTCLI_You_are_only_able_to_access_yo_ELL")}), (Fragment) null, true, runnable);
    }

    public static void H(@Nullable Runnable runnable) {
        h.h(TextUtils.join("\n\n", new String[]{z2.n("TXTCLI_Before_playing_for_real_moneyX_ELL"), z2.n("TXTCLI_After_your_personal_details_ar_ELL")}), (Fragment) null, true, runnable);
    }

    static void K(String str) {
        f0.A0().r0();
        x7 p12 = x7.p1();
        p12.Q1(str);
        Fragment m10 = g3.m();
        if (m10 != null && m10 != p12) {
            g3.j(m10);
        }
    }

    static void L() {
        g3.G(z0.K0(), Navigator.AnimationType.NONE, false, (Navigator.OnCompletedListener) null);
    }

    public static void M(@NonNull Fragment fragment, @NonNull v6 v6Var, @Nullable JsonObject jsonObject) {
        x(fragment, v6Var, y6.b.DIALOG, (Fragment) null, jsonObject);
    }

    static void N(@NonNull v6 v6Var, @Nullable Fragment fragment) {
        String str;
        PYRWebTokenType pYRWebTokenType = PYRWebTokenType.PYRT_None;
        if (j.e(pYRWebTokenType, v6Var) && j.d(v6Var.c(), new Object[0])) {
            g9.n().x(v6Var.c(), pYRWebTokenType, new e(v6Var, fragment));
        }
        if (v6Var.e() != null) {
            str = v6Var.d();
        } else {
            str = "sn.gai.dontsend";
        }
        sd.a.h(str);
    }

    static void f(JsonObject jsonObject) {
        c7 D1;
        if (w1.p(jsonObject, "autoCloseBurger", false) && (D1 = c7.D1()) != null) {
            D1.y1((Runnable) null);
        }
    }

    @Nullable
    private b h(@NonNull JsonObject jsonObject) {
        b cVar;
        String C = p1.C(w1.z(jsonObject, "uuid"));
        C.hashCode();
        char c10 = 65535;
        switch (C.hashCode()) {
            case -1621025232:
                if (C.equals("action-autoaccept-button-toggle")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1213420358:
                if (C.equals("action-toggle-filter")) {
                    c10 = 1;
                    break;
                }
                break;
            case -978879848:
                if (C.equals("action-sn-show")) {
                    c10 = 2;
                    break;
                }
                break;
            case -661111091:
                if (C.equals("action-set-leaderboards-display")) {
                    c10 = 3;
                    break;
                }
                break;
            case -267468455:
                if (C.equals("action-generic-open-url")) {
                    c10 = 4;
                    break;
                }
                break;
            case -184905235:
                if (C.equals("action-lobby-show_all")) {
                    c10 = 5;
                    break;
                }
                break;
            case -132293286:
                if (C.equals("prefs-poker-action-toggle")) {
                    c10 = 6;
                    break;
                }
                break;
            case -90785535:
                if (C.equals("action-logout")) {
                    c10 = 7;
                    break;
                }
                break;
            case -8584772:
                if (C.equals("launch-app-action")) {
                    c10 = 8;
                    break;
                }
                break;
            case 185723198:
                if (C.equals("action-show-search-tournaments")) {
                    c10 = 9;
                    break;
                }
                break;
            case 930223411:
                if (C.equals("action-game-generic")) {
                    c10 = 10;
                    break;
                }
                break;
            case 1349451374:
                if (C.equals("prefs-action-toggle")) {
                    c10 = 11;
                    break;
                }
                break;
            case 1372274072:
                if (C.equals("action-show-wizard-page")) {
                    c10 = 12;
                    break;
                }
                break;
            case 1825730312:
                if (C.equals("action-show-wizard-query-results")) {
                    c10 = 13;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                cVar = new c(jsonObject);
                break;
            case 1:
                cVar = new k(jsonObject);
                break;
            case 2:
                cVar = new u0(jsonObject);
                break;
            case 3:
                cVar = new u(jsonObject);
                break;
            case 4:
                cVar = new q(jsonObject);
                break;
            case 5:
                cVar = new o(jsonObject);
                break;
            case 6:
                cVar = new r(jsonObject);
                break;
            case 7:
                return new p();
            case 8:
                cVar = new m(jsonObject);
                break;
            case 9:
                cVar = new t(jsonObject);
                break;
            case 10:
                cVar = new l(jsonObject);
                break;
            case 11:
                cVar = new s(jsonObject);
                break;
            case 12:
                cVar = new v0(jsonObject);
                break;
            case 13:
                cVar = new w0(jsonObject);
                break;
            default:
                j i10 = i();
                if (i10 != null) {
                    return i10.a(jsonObject);
                }
                return null;
        }
        return cVar;
    }

    @NonNull
    public static i j() {
        return f38601d;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void k(v6 v6Var, Fragment fragment, Object obj, Object obj2, Error error) {
        if (error != null || !(obj2 instanceof String)) {
            h.g(error.getErrStr(), fragment, true);
            return;
        }
        MfRAMService R1 = MfRAMService.R1();
        p(v6Var, UrlUtils.safeParseUri("MfActionFactory", n0.g((String) obj2, "cVer", w.r())).buildUpon().appendQueryParameter("time", R1.v2()).appendQueryParameter("sVer", Configuration.getServerVersion()).appendQueryParameter("product", f0.A0().getAppName()).appendQueryParameter("ip", R1.U1()).build().toString());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void n(n1 n1Var, Navigator.ActionResult actionResult) {
        if (Navigator.ActionResult.SUCCESS == actionResult) {
            r0.y1(n1Var);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void o(v6 v6Var, Fragment fragment, Object obj, Object obj2, Error error) {
        if (error != null || obj2 == null) {
            h.g(error.getErrStr(), fragment, true);
        } else {
            p(v6Var, (String) obj2);
        }
    }

    public static void p(@NonNull v6 v6Var, @NonNull String str) {
        j().u(v6Var.d());
        f0.A0().openExternalUrl(str);
    }

    static void q(@NonNull b bVar, @Nullable Fragment fragment) {
        r(bVar, fragment, false);
    }

    static void r(@NonNull b bVar, @Nullable Fragment fragment, boolean z10) {
        a aVar = new a(bVar, fragment);
        if (l.j0().i0() instanceof x) {
            l.j0().u0(aVar);
        } else if (l.j0().i0() instanceof j0) {
            l.j0().u0(aVar);
        } else {
            if (z10 && fragment != null) {
                g3.f(fragment, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
            }
            l.j0().Q(true, aVar);
        }
    }

    private static void t(@NonNull Fragment fragment, @NonNull JsonObject jsonObject) {
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString("action-payload", w1.a(jsonObject));
        fragment.setArguments(arguments);
    }

    static void v(v6 v6Var, @Nullable Fragment fragment) {
        PYRWebTokenType pYRWebTokenType = PYRWebTokenType.PYRT_None;
        if (j.e(pYRWebTokenType, v6Var) && j.d(v6Var.c(), new Object[0])) {
            g9.n().x(v6Var.c(), pYRWebTokenType, new f(v6Var, fragment));
        }
    }

    static void w(String str, @Nullable Fragment fragment) {
        if (!MfRAMService.R1().F4() && !(g3.m() instanceof ce.x)) {
            g3.z(ce.x.h1(c7.J1(), str), fragment, Navigator.AnimationType.NONE, (Navigator.OnCompletedListener) null);
        }
    }

    @Nullable
    public static String x(@NonNull Fragment fragment, @NonNull v6 v6Var, @NonNull y6.b bVar, @Nullable Fragment fragment2, @Nullable JsonObject jsonObject) {
        return z(fragment, v6Var, bVar, fragment2, jsonObject, (Navigator.AnimationType) null, (Object) null, (Navigator.DialogPriority) null);
    }

    @SuppressLint({"unused"})
    @Nullable
    public static String y(@NonNull Fragment fragment, @NonNull v6 v6Var, @NonNull y6.b bVar, @Nullable Fragment fragment2, @Nullable JsonObject jsonObject, @Nullable Navigator.AnimationType animationType) {
        return z(fragment, v6Var, bVar, fragment2, jsonObject, animationType, (Object) null, (Navigator.DialogPriority) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:81:0x013e  */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String z(@androidx.annotation.NonNull androidx.fragment.app.Fragment r13, @androidx.annotation.NonNull com.pokerstars.mf.v6 r14, @androidx.annotation.NonNull com.pokerstars.mf.y6.b r15, @androidx.annotation.Nullable androidx.fragment.app.Fragment r16, @androidx.annotation.Nullable com.google.gson.JsonObject r17, @androidx.annotation.Nullable com.pokerstars.mpbba.api.Navigator.AnimationType r18, @androidx.annotation.Nullable java.lang.Object r19, @androidx.annotation.Nullable com.pokerstars.mpbba.api.Navigator.DialogPriority r20) {
        /*
            r2 = r13
            r7 = r16
            r0 = r17
            if (r0 == 0) goto L_0x000a
            t(r13, r0)
        L_0x000a:
            r1 = 1
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r4 = 0
            r3[r4] = r2
            boolean r3 = we.j.e(r3)
            r5 = 0
            if (r3 == 0) goto L_0x0156
            boolean r3 = r14.a()
            if (r3 == 0) goto L_0x0156
            f38602e = r14
            hf.d r6 = new hf.d
            r6.<init>()
            if (r18 == 0) goto L_0x0029
            r3 = r18
            goto L_0x002b
        L_0x0029:
            com.pokerstars.mpbba.api.Navigator$AnimationType r3 = com.pokerstars.mpbba.api.Navigator.AnimationType.FADE_IN_OUT
        L_0x002b:
            hf.i r8 = j()
            java.lang.String r9 = r14.d()
            r8.u(r9)
            boolean r8 = r7 instanceof com.pokerstars.mpbba.api.FragmentDelegate
            if (r8 == 0) goto L_0x0052
            r4 = r7
            com.pokerstars.mpbba.api.FragmentDelegate r4 = (com.pokerstars.mpbba.api.FragmentDelegate) r4
            boolean r8 = r4.forceDialogPresentationOfChildren()
            if (r8 == 0) goto L_0x004b
            com.pokerstars.mf.y6$b r9 = com.pokerstars.mf.y6.b.PUSHED
            r10 = r15
            if (r10 != r9) goto L_0x004c
            com.pokerstars.mf.y6$b r9 = com.pokerstars.mf.y6.b.MODAL
            goto L_0x004d
        L_0x004b:
            r10 = r15
        L_0x004c:
            r9 = r10
        L_0x004d:
            boolean r4 = r4.useParentForDeepLink()
            goto L_0x0055
        L_0x0052:
            r10 = r15
            r9 = r10
            r8 = 0
        L_0x0055:
            com.pokerstars.mf.y6$b r10 = com.pokerstars.mf.y6.b.ADAPT
            if (r9 != r10) goto L_0x0069
            boolean r9 = we.g0.F()
            if (r9 == 0) goto L_0x0062
            com.pokerstars.mf.y6$b r9 = com.pokerstars.mf.y6.b.DIALOG
            goto L_0x0069
        L_0x0062:
            if (r4 == 0) goto L_0x0067
            com.pokerstars.mf.y6$b r9 = com.pokerstars.mf.y6.b.DIALOG
            goto L_0x0069
        L_0x0067:
            com.pokerstars.mf.y6$b r9 = com.pokerstars.mf.y6.b.MODAL
        L_0x0069:
            com.pokerstars.mf.y6$b r10 = com.pokerstars.mf.y6.b.PUSHED
            if (r9 != r10) goto L_0x0071
            if (r7 != 0) goto L_0x0071
            com.pokerstars.mf.y6$b r9 = com.pokerstars.mf.y6.b.MODAL
        L_0x0071:
            boolean r10 = r2 instanceof com.pokerstars.mf.z7
            r11 = 2
            if (r10 == 0) goto L_0x00de
            java.lang.String r10 = "style"
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r10)
            java.lang.String r0 = we.p1.C(r0)
            boolean r10 = we.p1.u(r0)
            if (r10 != 0) goto L_0x00a3
            int[] r10 = hf.i.b.f38607a
            int r12 = r9.ordinal()
            r10 = r10[r12]
            if (r10 == r1) goto L_0x00a1
            if (r10 == r11) goto L_0x0093
            goto L_0x00a3
        L_0x0093:
            if (r4 == 0) goto L_0x009e
            boolean r0 = we.g0.D()
            if (r0 == 0) goto L_0x009e
            java.lang.String r0 = "@platform-screen-full-screen"
            goto L_0x00a3
        L_0x009e:
            java.lang.String r0 = "@platform-screen-big-dialog"
            goto L_0x00a3
        L_0x00a1:
            java.lang.String r0 = "@wide-screen-dialog"
        L_0x00a3:
            boolean r4 = we.p1.u(r0)
            if (r4 == 0) goto L_0x00c0
            java.lang.String r4 = "@"
            boolean r10 = r0.startsWith(r4)
            if (r10 != 0) goto L_0x00c0
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r4)
            r10.append(r0)
            java.lang.String r0 = r10.toString()
        L_0x00c0:
            android.os.Bundle r4 = r13.getArguments()
            if (r4 != 0) goto L_0x00cb
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
        L_0x00cb:
            java.lang.String r10 = com.pokerstars.mf.y6.f31843b
            java.lang.String r12 = r9.f31848id
            r4.putString(r10, r12)
            java.lang.String r0 = we.p1.C(r0)
            java.lang.String r10 = "WebComponentsConstants.StyleName"
            r4.putString(r10, r0)
            r13.setArguments(r4)
        L_0x00de:
            int[] r0 = hf.i.b.f38607a
            int r4 = r9.ordinal()
            r0 = r0[r4]
            if (r0 == r1) goto L_0x0131
            if (r0 == r11) goto L_0x0131
            r1 = 4
            if (r0 == r1) goto L_0x0129
            r1 = 5
            if (r0 == r1) goto L_0x0122
            if (r7 != 0) goto L_0x0115
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = "Unable to open fragment "
            r1.append(r4)
            java.lang.String r4 = r14.d()
            r1.append(r4)
            java.lang.String r4 = " as secondary because it's parent fragment is null."
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            com.pokerstars.mf.d1.f(r0)
            goto L_0x0125
        L_0x0115:
            com.pokerstars.mpbba.api.ScreenType r0 = com.pokerstars.mpbba.api.ScreenType.SECONDARY
            if (r18 == 0) goto L_0x011c
            r1 = r18
            goto L_0x011e
        L_0x011c:
            com.pokerstars.mpbba.api.Navigator$AnimationType r1 = com.pokerstars.mpbba.api.Navigator.AnimationType.DEFAULT
        L_0x011e:
            r8 = r20
            r3 = r1
            goto L_0x013b
        L_0x0122:
            com.pokerstars.mf.g3.F(r13, r3, r6)
        L_0x0125:
            r8 = r20
            r1 = r5
            goto L_0x013c
        L_0x0129:
            if (r8 == 0) goto L_0x012e
            com.pokerstars.mpbba.api.ScreenType r0 = com.pokerstars.mpbba.api.ScreenType.DIALOG
            goto L_0x0139
        L_0x012e:
            com.pokerstars.mpbba.api.ScreenType r0 = com.pokerstars.mpbba.api.ScreenType.MODAL
            goto L_0x0139
        L_0x0131:
            com.pokerstars.mpbba.api.ScreenType r0 = com.pokerstars.mpbba.api.ScreenType.DIALOG
            if (r20 != 0) goto L_0x0139
            com.pokerstars.mpbba.api.Navigator$DialogPriority r1 = com.pokerstars.mpbba.api.Navigator.DialogPriority.REGULAR
            r8 = r1
            goto L_0x013b
        L_0x0139:
            r8 = r20
        L_0x013b:
            r1 = r0
        L_0x013c:
            if (r1 == 0) goto L_0x0159
            com.pokerstars.mpbba.api.Navigator$PresentationRequest r9 = new com.pokerstars.mpbba.api.Navigator$PresentationRequest
            r5 = 0
            r0 = r9
            r2 = r13
            r4 = r6
            r6 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r9.setParentFragment(r7)
            if (r8 == 0) goto L_0x0151
            r9.setPriority(r8)
        L_0x0151:
            java.lang.String r0 = com.pokerstars.mf.g3.w(r9)
            return r0
        L_0x0156:
            we.j.f(r4)
        L_0x0159:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: hf.i.z(androidx.fragment.app.Fragment, com.pokerstars.mf.v6, com.pokerstars.mf.y6$b, androidx.fragment.app.Fragment, com.google.gson.JsonObject, com.pokerstars.mpbba.api.Navigator$AnimationType, java.lang.Object, com.pokerstars.mpbba.api.Navigator$DialogPriority):java.lang.String");
    }

    public void I(@NonNull Fragment fragment, @NonNull String str) {
        g(fragment, u0.I(str));
    }

    public void J(@NonNull String str) {
        g((Fragment) null, u0.I(str));
    }

    public boolean O(@NonNull String str) {
        return p1.u(str) && this.f38603a.contains(str);
    }

    public void g(@Nullable Fragment fragment, @NonNull JsonObject jsonObject) {
        b h10 = h(jsonObject);
        if (j.e(h10) && h10 != null) {
            h10.a(fragment);
        }
        if (jsonObject.has("gai")) {
            JsonObject u10 = w1.u(jsonObject, "gai");
            String z10 = w1.z(u10, "category");
            String z11 = w1.z(u10, "action");
            if (!TextUtils.isEmpty(z10) && !TextUtils.isEmpty(z11)) {
                String z12 = w1.z(u10, "label");
                long j10 = 0;
                if (h10 instanceof k) {
                    if (((k) h10).b()) {
                        j10 = 1;
                    }
                } else if (TextUtils.isEmpty(z12) && (h10 instanceof u0)) {
                    z12 = ((u0) h10).f38660a.d();
                }
                if (!TextUtils.isEmpty(z12) && z10 != null && z11 != null) {
                    sd.a.f(z10, z11, z12, j10);
                }
            }
        }
    }

    @Nullable
    public j i() {
        return this.f38604b;
    }

    public void s(@NonNull j jVar) {
        this.f38604b = jVar;
    }

    public void u(@NonNull String str) {
        if (j.f(p1.u(str))) {
            this.f38603a.add(str);
        }
    }
}
