package ee;

import ae.h0;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import com.pokerstars.casinog.fragments.q;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpsrv.Error;
import jf.a;
import jf.g;
import jf.i;
import jf.j;
import jf.l;
import jf.u;
import jf.w;
import jf.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import ld.j1;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import we.e2;
import we.g0;
import we.i2;
import we.q0;

public final class b extends q {
    @NotNull
    public static final C0359b S = new C0359b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public static a T = a.MODE_UNKNOWN;
    /* access modifiers changed from: private */
    @NotNull
    public static Bundle X = new Bundle();
    /* access modifiers changed from: private */
    public static String Y;
    private w2 O;
    private h0 P;
    @NotNull
    private a Q = a.MODE_UNKNOWN;
    @NotNull
    private Bundle R = new Bundle();

    public enum a {
        MODE_UNKNOWN,
        MODE_LOGIN,
        MODE_FINGERPRINT_ACTIVATE,
        MODE_FINGERPRINT_AUTHENTICATE,
        MODE_PIN,
        MODE_RSA,
        MODE_DATE_OF_BIRTH,
        MODE_NEM_ID
    }

    /* renamed from: ee.b$b  reason: collision with other inner class name */
    public static final class C0359b {

        /* renamed from: ee.b$b$a */
        public static final class a implements Navigator.OnCompletedListener {
            a() {
            }

            public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
                if (actionResult != Navigator.ActionResult.SUCCESS) {
                    b.S.e();
                }
            }
        }

        /* renamed from: ee.b$b$b  reason: collision with other inner class name */
        static final class C0360b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0360b f25220l = new C0360b();

            C0360b() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "clearLastAuthenticationFragmentTag()";
            }
        }

        /* renamed from: ee.b$b$c */
        static final class c extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final c f25221l = new c();

            c() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                String c10 = b.S.c();
                return "set lastAuthenticationFragmentTag to " + c10;
            }
        }

        private C0359b() {
        }

        public /* synthetic */ C0359b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Navigator.OnCompletedListener a() {
            return new a();
        }

        private final b b() {
            Fragment p10 = g3.p(c());
            if (p10 instanceof b) {
                return (b) p10;
            }
            return null;
        }

        private final boolean g(a aVar, Bundle bundle) {
            b.T = aVar;
            b.X = bundle;
            if (!g3.W(c())) {
                return false;
            }
            b b10 = b();
            if (b10 == null) {
                return true;
            }
            b10.L0();
            return true;
        }

        public static /* synthetic */ void i(C0359b bVar, a aVar, Bundle bundle, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                bundle = new Bundle();
            }
            bVar.h(aVar, bundle);
        }

        public final String c() {
            return b.Y;
        }

        @NotNull
        public final b d(@NotNull a aVar) {
            b bVar = new b();
            Bundle bundle = new Bundle();
            bundle.putString("initial_mode", aVar.name());
            bVar.setArguments(bundle);
            return bVar;
        }

        public final void e() {
            a3.f(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, C0360b.f25220l, 7, (Object) null);
            f((String) null);
            b.T = a.MODE_UNKNOWN;
            b.X = new Bundle();
        }

        public final void f(String str) {
            b.Y = str;
        }

        /* JADX WARNING: Removed duplicated region for block: B:36:0x007c  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void h(@org.jetbrains.annotations.NotNull ee.b.a r10, @org.jetbrains.annotations.NotNull android.os.Bundle r11) {
            /*
                r9 = this;
                boolean r11 = r9.g(r10, r11)
                if (r11 != 0) goto L_0x0095
                ee.b r2 = r9.d(r10)
                com.pokerstars.mpbba.api.Navigator$OnCompletedListener r4 = r9.a()
                com.pokerstars.mf.MfRAMService r11 = com.pokerstars.mf.MfRAMService.R1()
                boolean r11 = r11.B3()
                androidx.fragment.app.Fragment r0 = com.pokerstars.mf.g3.m()
                boolean r1 = r0 instanceof ce.c1
                r3 = 0
                if (r1 == 0) goto L_0x0024
                com.pokerstars.mpbba.api.ScreenType r10 = com.pokerstars.mpbba.api.ScreenType.MODAL
            L_0x0021:
                r1 = r10
                r10 = 0
                goto L_0x006d
            L_0x0024:
                boolean r1 = r0 instanceof com.pokerstars.casinog.fragments.sd
                if (r1 == 0) goto L_0x002b
                com.pokerstars.mpbba.api.ScreenType r10 = com.pokerstars.mpbba.api.ScreenType.MODAL
                goto L_0x0021
            L_0x002b:
                boolean r1 = r0 instanceof com.pokerstars.casinog.fragments.g3
                r5 = 1
                if (r1 == 0) goto L_0x004c
                com.pokerstars.casinog.fragments.g3 r0 = (com.pokerstars.casinog.fragments.g3) r0
                boolean r10 = r0.k1()
                if (r10 != 0) goto L_0x0046
                if (r11 != 0) goto L_0x0047
                boolean r10 = r0.j1()
                if (r10 == 0) goto L_0x0047
                boolean r10 = we.g0.F()
                if (r10 == 0) goto L_0x0047
            L_0x0046:
                r3 = 1
            L_0x0047:
                com.pokerstars.mpbba.api.ScreenType r10 = com.pokerstars.mpbba.api.ScreenType.DIALOG
            L_0x0049:
                r1 = r10
                r10 = r3
                goto L_0x006d
            L_0x004c:
                boolean r11 = r0 instanceof com.pokerstars.casinog.fragments.n2
                if (r11 == 0) goto L_0x0052
                r11 = 1
                goto L_0x0054
            L_0x0052:
                boolean r11 = r0 instanceof he.a
            L_0x0054:
                if (r11 == 0) goto L_0x005d
                boolean r3 = we.g0.F()
                com.pokerstars.mpbba.api.ScreenType r10 = com.pokerstars.mpbba.api.ScreenType.DIALOG
                goto L_0x0049
            L_0x005d:
                ee.b$a r11 = ee.b.a.MODE_LOGIN
                if (r10 != r11) goto L_0x006a
                boolean r10 = we.g0.F()
                if (r10 == 0) goto L_0x006a
                if (r0 != 0) goto L_0x006a
                r3 = 1
            L_0x006a:
                com.pokerstars.mpbba.api.ScreenType r10 = com.pokerstars.mpbba.api.ScreenType.DIALOG
                goto L_0x0049
            L_0x006d:
                com.pokerstars.mpbba.api.Navigator$PresentationRequest r11 = new com.pokerstars.mpbba.api.Navigator$PresentationRequest
                com.pokerstars.mpbba.api.Navigator$AnimationType r3 = com.pokerstars.mpbba.api.Navigator.AnimationType.FADE_IN_OUT
                r5 = 0
                r6 = 0
                r7 = 48
                r8 = 0
                r0 = r11
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                if (r10 == 0) goto L_0x0081
                com.pokerstars.mpbba.api.Navigator$DialogPriority r10 = com.pokerstars.mpbba.api.Navigator.DialogPriority.HIGH
                r11.setPriority(r10)
            L_0x0081:
                java.lang.String r10 = com.pokerstars.mf.g3.w(r11)
                r9.f(r10)
                com.pokerstars.mf.a3 r0 = com.pokerstars.mf.a3.f30956a
                r2 = 0
                r3 = 0
                r4 = 0
                ee.b$b$c r5 = ee.b.C0359b.c.f25221l
                r6 = 7
                r7 = 0
                r1 = r9
                com.pokerstars.mf.a3.f(r0, r1, r2, r3, r4, r5, r6, r7)
            L_0x0095:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ee.b.C0359b.h(ee.b$a, android.os.Bundle):void");
        }

        public final void j() {
            Notifications.notifyPresentationRequest(Notifications.PresentationActions.MIT_ID_SCREEN, (Bundle) null, b());
        }
    }

    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f25222a;

        /* JADX WARNING: Can't wrap try/catch for region: R(19:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|19) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0046 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                ee.b$a[] r0 = ee.b.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                ee.b$a r1 = ee.b.a.MODE_FINGERPRINT_AUTHENTICATE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                ee.b$a r1 = ee.b.a.MODE_LOGIN     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                ee.b$a r1 = ee.b.a.MODE_FINGERPRINT_ACTIVATE     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                ee.b$a r1 = ee.b.a.MODE_PIN     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                ee.b$a r1 = ee.b.a.MODE_RSA     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                ee.b$a r1 = ee.b.a.MODE_DATE_OF_BIRTH     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                ee.b$a r1 = ee.b.a.MODE_NEM_ID     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                ee.b$a r1 = ee.b.a.MODE_UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0050 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0050 }
            L_0x0050:
                f25222a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ee.b.c.<clinit>():void");
        }
    }

    public static final class d extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f25223a;

        d(b bVar) {
            this.f25223a = bVar;
        }

        public void H(@NotNull String str) {
            b.P0(this.f25223a, true, (Navigator.AnimationType) null, 2, (Object) null);
        }

        public void J() {
            if (k1.RESET_TO_LOBBY_ON_LOGOUT.off()) {
                this.f25223a.O0(false, Navigator.AnimationType.NONE);
            }
        }

        public void h() {
            g3.h(this.f25223a, Navigator.AnimationType.NONE, (Navigator.OnCompletedListener) null, 4, (Object) null);
        }

        public void i(@NotNull Error error) {
            g3.h(this.f25223a, Navigator.AnimationType.NONE, (Navigator.OnCompletedListener) null, 4, (Object) null);
        }
    }

    static final class e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ jf.a f25224l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(jf.a aVar) {
            super(0);
            this.f25224l = aVar;
        }

        @NotNull
        public final String invoke() {
            String k10 = this.f25224l.k();
            return "Unexpected resume of AuthenticationFragment state name " + k10;
        }
    }

    public static final class f extends w2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h0 f25225a;

        f(h0 h0Var) {
            this.f25225a = h0Var;
        }

        public void g(boolean z10) {
            if (!z10) {
                com.pokerstars.casinog.views.d.K(this.f25225a.f19594c, y7.f("fullscreen-auth-style"));
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0177, code lost:
        if (r1 != ((java.lang.Number) r2).intValue()) goto L_0x017a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void L0() {
        /*
            r8 = this;
            ee.b$a r0 = T
            r8.Q = r0
            android.os.Bundle r0 = X
            r8.R = r0
            ae.h0 r0 = r8.P
            if (r0 == 0) goto L_0x0192
            r1 = 0
            androidx.fragment.app.FragmentManager r2 = r8.getChildFragmentManager()
            android.widget.FrameLayout r3 = r0.f19596e
            int r3 = r3.getId()
            androidx.fragment.app.Fragment r2 = r2.m0(r3)
            ee.b$a r3 = T
            int[] r4 = ee.b.c.f25222a
            int r3 = r3.ordinal()
            r3 = r4[r3]
            java.lang.String r5 = "password"
            java.lang.String r6 = "starsId"
            java.lang.String r7 = ""
            switch(r3) {
                case 1: goto L_0x0129;
                case 2: goto L_0x00d0;
                case 3: goto L_0x0129;
                case 4: goto L_0x00a3;
                case 5: goto L_0x007e;
                case 6: goto L_0x0051;
                case 7: goto L_0x0030;
                default: goto L_0x002e;
            }
        L_0x002e:
            goto L_0x0192
        L_0x0030:
            androidx.fragment.app.FragmentManager r0 = r8.getChildFragmentManager()
            androidx.fragment.app.s0 r0 = r0.q()
            int r1 = ld.m1.elementContainer
            ee.g0$a r2 = ee.g0.f25256a0
            android.os.Bundle r3 = X
            java.lang.String r4 = "cred_url"
            java.lang.String r3 = r3.getString(r4, r7)
            ee.g0 r2 = r2.a(r3)
            androidx.fragment.app.s0 r0 = r0.q(r1, r2)
            r0.j()
            goto L_0x0192
        L_0x0051:
            androidx.fragment.app.FragmentManager r0 = r8.getChildFragmentManager()
            androidx.fragment.app.s0 r0 = r0.q()
            int r1 = ld.m1.elementContainer
            ee.g$a r2 = ee.g.T
            android.os.Bundle r3 = X
            java.lang.String r3 = r3.getString(r6, r7)
            android.os.Bundle r4 = X
            java.lang.String r4 = r4.getString(r5, r7)
            android.os.Bundle r5 = X
            java.lang.String r6 = "pin"
            java.lang.String r5 = r5.getString(r6)
            ee.g r2 = r2.a(r3, r4, r5)
            androidx.fragment.app.s0 r0 = r0.q(r1, r2)
            r0.j()
            goto L_0x0192
        L_0x007e:
            androidx.fragment.app.FragmentManager r0 = r8.getChildFragmentManager()
            androidx.fragment.app.s0 r0 = r0.q()
            int r1 = ld.m1.elementContainer
            ee.i0$a r2 = ee.i0.T
            android.os.Bundle r3 = X
            java.lang.String r3 = r3.getString(r6, r7)
            android.os.Bundle r4 = X
            java.lang.String r4 = r4.getString(r5, r7)
            ee.i0 r2 = r2.a(r3, r4)
            androidx.fragment.app.s0 r0 = r0.q(r1, r2)
            r0.j()
            goto L_0x0192
        L_0x00a3:
            androidx.fragment.app.FragmentManager r0 = r8.getChildFragmentManager()
            androidx.fragment.app.s0 r0 = r0.q()
            int r1 = ld.m1.elementContainer
            ee.x$a r2 = ee.x.Y
            android.os.Bundle r3 = X
            java.lang.String r3 = r3.getString(r6, r7)
            android.os.Bundle r4 = X
            java.lang.String r4 = r4.getString(r5, r7)
            android.os.Bundle r5 = X
            java.lang.String r6 = "loginActionSwig"
            int r5 = r5.getInt(r6)
            ee.x r2 = r2.a(r3, r4, r5)
            androidx.fragment.app.s0 r0 = r0.q(r1, r2)
            r0.j()
            goto L_0x0192
        L_0x00d0:
            tf.q$a r0 = tf.q.f39874p0
            tf.q r0 = r0.c()
            boolean r0 = r0.F0()
            if (r0 == 0) goto L_0x00e5
            ee.h r0 = new ee.h
            r0.<init>()
            com.pokerstars.mpbba.api.components.WebLoginFragment r1 = r0.init()
        L_0x00e5:
            boolean r0 = we.g0.D()
            if (r0 != 0) goto L_0x0107
            androidx.fragment.app.FragmentManager r0 = r8.getChildFragmentManager()
            java.util.List r0 = r0.A0()
            androidx.fragment.app.FragmentManager r2 = r8.getChildFragmentManager()
            java.util.List r2 = r2.A0()
            int r2 = kotlin.collections.r.l(r2)
            java.lang.Object r0 = kotlin.collections.z.k0(r0, r2)
            boolean r0 = r0 instanceof ee.u
            if (r0 != 0) goto L_0x0192
        L_0x0107:
            if (r1 != 0) goto L_0x010f
            ee.u$a r0 = ee.u.f25278g0
            ee.u r1 = r0.d()
        L_0x010f:
            androidx.fragment.app.FragmentManager r0 = r8.getChildFragmentManager()
            androidx.fragment.app.s0 r0 = r0.q()
            int r2 = ld.g1.f26656a
            int r3 = ld.g1.f26657b
            androidx.fragment.app.s0 r0 = r0.s(r2, r3)
            int r2 = ld.m1.elementContainer
            androidx.fragment.app.s0 r0 = r0.q(r2, r1)
            r0.j()
            goto L_0x0192
        L_0x0129:
            androidx.fragment.app.s r1 = r8.getActivity()
            if (r1 == 0) goto L_0x0192
            int r3 = android.os.Build.VERSION.SDK_INT
            r5 = 23
            if (r3 < r5) goto L_0x0192
            com.pokerstars.mf.t$c r3 = com.pokerstars.mf.t.f31659i
            boolean r1 = r3.k(r1)
            if (r1 == 0) goto L_0x0192
            ee.b$a r1 = T
            int r1 = r1.ordinal()
            r1 = r4[r1]
            r3 = 1
            if (r1 != r3) goto L_0x014a
            r1 = 2
            goto L_0x014b
        L_0x014a:
            r1 = 1
        L_0x014b:
            ee.e$a r4 = ee.e.T
            android.os.Bundle r5 = X
            java.lang.String r6 = "NEW_PASSWORD"
            java.lang.String r5 = r5.getString(r6)
            ee.e r4 = r4.d(r1, r5)
            boolean r5 = r2 instanceof ee.e
            if (r5 == 0) goto L_0x017d
            ee.e r2 = (ee.e) r2
            android.os.Bundle r2 = r2.getArguments()
            r5 = 0
            if (r2 == 0) goto L_0x017a
            java.lang.String r6 = "ARG_MODE"
            java.lang.Object r2 = r2.get(r6)
            boolean r6 = r2 instanceof java.lang.Integer
            if (r6 != 0) goto L_0x0171
            goto L_0x017a
        L_0x0171:
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            if (r1 != r2) goto L_0x017a
            goto L_0x017b
        L_0x017a:
            r3 = 0
        L_0x017b:
            if (r3 != 0) goto L_0x0192
        L_0x017d:
            androidx.fragment.app.FragmentManager r1 = r8.getChildFragmentManager()
            androidx.fragment.app.s0 r1 = r1.q()
            android.widget.FrameLayout r0 = r0.f19596e
            int r0 = r0.getId()
            androidx.fragment.app.s0 r0 = r1.q(r0, r4)
            r0.j()
        L_0x0192:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ee.b.L0():void");
    }

    /* access modifiers changed from: private */
    public final void O0(boolean z10, Navigator.AnimationType animationType) {
        FrameLayout frameLayout;
        h0 h0Var = this.P;
        if (!(h0Var == null || (frameLayout = h0Var.f19596e) == null)) {
            Fragment m02 = getChildFragmentManager().m0(frameLayout.getId());
            if (m02 instanceof x) {
                ((x) m02).O0();
            }
        }
        S.e();
        if (z10) {
            g3.l(this, animationType, (Navigator.OnCompletedListener) null, 4, (Object) null);
        } else {
            g3.h(this, animationType, (Navigator.OnCompletedListener) null, 4, (Object) null);
        }
    }

    static /* synthetic */ void P0(b bVar, boolean z10, Navigator.AnimationType animationType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            animationType = Navigator.AnimationType.FADE_IN_OUT;
        }
        bVar.O0(z10, animationType);
    }

    /* access modifiers changed from: private */
    public static final void Q0(b bVar, View view) {
        l.a aVar = l.f38944o;
        jf.a i02 = aVar.a().i0();
        if (i02 == null) {
            return;
        }
        if (i02.getClass() == g.class) {
            l.K(aVar.a(), (a.C0674a) null, 1, (Object) null);
        } else {
            bVar.M0();
        }
    }

    public static final void R0() {
        S.j();
    }

    public final void M0() {
        N0(true);
    }

    public final void N0(boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13;
        if (shouldClose()) {
            l.a aVar = l.f38944o;
            jf.a i02 = aVar.a().i0();
            if (i02 != null) {
                kotlin.reflect.d b10 = n0.b(i02.getClass());
                boolean z14 = true;
                if (Intrinsics.a(b10, n0.b(jf.f.class))) {
                    z11 = true;
                } else {
                    z11 = Intrinsics.a(b10, n0.b(g.class));
                }
                if (z11) {
                    z12 = true;
                } else {
                    z12 = Intrinsics.a(b10, n0.b(i.class));
                }
                if (z12) {
                    z13 = true;
                } else {
                    z13 = Intrinsics.a(b10, n0.b(x.class));
                }
                if (!z13) {
                    z14 = Intrinsics.a(b10, n0.b(j.class));
                }
                if (z14) {
                    aVar.a().g0(i02.getClass());
                }
                if (z10 && (i02 instanceof jf.f)) {
                    f4.f31157e.a().z("mfprefs_touchid_on", false);
                }
            }
            P0(this, false, (Navigator.AnimationType) null, 3, (Object) null);
        }
    }

    @NotNull
    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return FragmentDelegate.ScreenOrientation.DEFAULT;
    }

    @NotNull
    public String getStyleName() {
        return "@platform-screen-overlay";
    }

    @NotNull
    public String i0() {
        return (T == a.MODE_FINGERPRINT_ACTIVATE || T == a.MODE_FINGERPRINT_AUTHENTICATE) ? "biometric-login" : "sn.login";
    }

    public boolean onBackPressed() {
        M0();
        return true;
    }

    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        if (T == a.MODE_UNKNOWN) {
            Bundle arguments = getArguments();
            String str2 = "MODE_LOGIN";
            if (arguments != null) {
                str = arguments.getString("initial_mode", str2);
            } else {
                str = null;
            }
            if (str != null) {
                str2 = str;
            }
            T = a.valueOf(str2);
            X = Bundle.EMPTY;
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        h0 c10 = h0.c(layoutInflater, viewGroup, false);
        this.P = c10;
        return c10.b();
    }

    public void onDestroyView() {
        w2 w2Var = this.O;
        if (w2Var != null) {
            w2Var.b();
        }
        this.O = null;
        this.P = null;
        super.onDestroyView();
    }

    public void onFragmentFocusChanged(boolean z10) {
        View view;
        s activity;
        super.onFragmentFocusChanged(z10);
        if (z10 && (view = getView()) != null && (activity = getActivity()) != null) {
            g0.f28667a.N(activity, view);
            g0.M(activity, view, j1.lobby_tab_background, g0.d());
        }
    }

    public void onResume() {
        super.onResume();
        if (this.Q != T || !Intrinsics.a(this.R, X)) {
            L0();
        }
        jf.a i02 = l.f38944o.a().i0();
        if (i02 != null && !i02.c()) {
            a3.f(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new e(i02), 7, (Object) null);
            O0(false, Navigator.AnimationType.NONE);
        } else if (q0.d() && k1.COUNTRY_FILTERING.on()) {
            ag.q.f29191a.O(requireActivity());
        }
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        bundle.putString("initial_mode", T.name());
        bundle.putBundle("mode_bundle", X);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        h0 h0Var = this.P;
        if (h0Var != null) {
            com.pokerstars.casinog.views.d.K(h0Var.f19594c, y7.f("fullscreen-auth-style"));
            L0();
            h0Var.f19598g.setText(e2.b());
            h0Var.f19595d.setOnClickListener(new a(this));
            if (tf.q.f39874p0.c().F0()) {
                h0Var.f19597f.setVisibility(8);
                h0Var.f19593b.setVisibility(8);
            }
            MfRAMService.R1().I6();
            if (this.O == null) {
                this.O = new f(h0Var);
            }
        }
    }

    public boolean shouldClose() {
        i2.l(getView());
        jf.a i02 = l.f38944o.a().i0();
        boolean z10 = false;
        if (i02 != null && (w.class == i02.getClass() || u.class == i02.getClass() || x.class == i02.getClass() || jf.f.class == i02.getClass() || g.class == i02.getClass() || i.class == i02.getClass() || j.class == i02.getClass())) {
            z10 = true;
        }
        if (isAdded() && getActivity() != null) {
            Fragment m02 = getChildFragmentManager().m0(m1.elementContainer);
            if (m02 instanceof q) {
                ((q) m02).shouldClose();
            }
        }
        if (z10) {
            S.e();
        }
        return z10;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new d(this);
    }
}
