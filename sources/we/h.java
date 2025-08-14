package we;

import androidx.fragment.app.Fragment;
import com.google.android.gms.measurement.AppMeasurement;
import com.pokerstars.casinog.fragments.b8;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.mpsrvConstants;
import hf.i;
import hf.u0;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h f28672a = new h();

    public static final class a implements Navigator.OnCompletedListener {

        /* renamed from: we.h$a$a  reason: collision with other inner class name */
        static final class C0445a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Navigator.ActionResult f28673l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0445a(Navigator.ActionResult actionResult) {
                super(0);
                this.f28673l = actionResult;
            }

            @NotNull
            public final String invoke() {
                Navigator.ActionResult actionResult = this.f28673l;
                return "Mf - actionResult: " + actionResult;
            }
        }

        a() {
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            a3.v(a3.f30956a, this, (f) null, (e) null, (f[]) null, new C0445a(actionResult), 7, (Object) null);
        }
    }

    public static final class b implements Navigator.OnCompletedListener {

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Navigator.ActionResult f28674l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(Navigator.ActionResult actionResult) {
                super(0);
                this.f28674l = actionResult;
            }

            @NotNull
            public final String invoke() {
                Navigator.ActionResult actionResult = this.f28674l;
                return "Mf - actionResult: " + actionResult;
            }
        }

        b() {
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            a3.v(a3.f30956a, this, (f) null, (e) null, (f[]) null, new a(actionResult), 7, (Object) null);
        }
    }

    private h() {
    }

    public static final void g(@NotNull String str, Fragment fragment, boolean z10) {
        j(str, fragment, z10, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
    }

    public static final void h(@NotNull String str, Fragment fragment, boolean z10, Runnable runnable) {
        j(str, fragment, z10, runnable, (List) null, 0, (String) null, 112, (Object) null);
    }

    public static final void i(@NotNull String str, Fragment fragment, boolean z10, Runnable runnable, @NotNull List<? extends MessageBoxFragment.AlertScreenButton> list, int i10, String str2) {
        g3.K(new b8().H0(str2, str, false, list, Boolean.valueOf(z10), i10), fragment, Navigator.AnimationType.FADE_IN_OUT, new a());
    }

    public static /* synthetic */ void j(String str, Fragment fragment, boolean z10, Runnable runnable, List list, int i10, String str2, int i11, Object obj) {
        int i12;
        if ((i11 & 8) != 0) {
            runnable = null;
        }
        Runnable runnable2 = runnable;
        if ((i11 & 16) != 0) {
            list = q.e(new MessageBoxFragment.AlertScreenButton(z2.f31909a.k(), mpsrvConstants.PYRBEButtonNameOk, runnable2));
        }
        List list2 = list;
        if ((i11 & 32) != 0) {
            i12 = 17;
        } else {
            i12 = i10;
        }
        if ((i11 & 64) != 0) {
            str2 = f0.A0().getAppName();
        }
        i(str, fragment, z10, runnable2, list2, i12, str2);
    }

    public static final void k(@NotNull String str, boolean z10, Runnable runnable) {
        m(str, z10, runnable, (List) null, 8, (Object) null);
    }

    public static final void l(@NotNull String str, boolean z10, Runnable runnable, @NotNull List<? extends MessageBoxFragment.AlertScreenButton> list) {
        g3.F(b8.K0(new b8(), f0.A0().getAppName(), str, false, list, Boolean.valueOf(z10), 0, 32, (Object) null), Navigator.AnimationType.FADE_IN_OUT, new b());
    }

    public static /* synthetic */ void m(String str, boolean z10, Runnable runnable, List list, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            runnable = null;
        }
        if ((i10 & 8) != 0) {
            list = q.e(new MessageBoxFragment.AlertScreenButton(z2.f31909a.k(), mpsrvConstants.PYRBEButtonNameOk, runnable));
        }
        l(str, z10, runnable, list);
    }

    public static final void n() {
        String r10 = z2.r("TXTCLI_You_cannot_open_an_account_on__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String r11 = z2.r("TXTMOB_Please_check_the_PokerStarsX_s_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        j(r10 + "\n\n" + r11, (Fragment) null, true, (Runnable) null, r.m(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Help_Center"), "help-center", new b()), new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Cancel"), "helpCenter", new c())), 0, (String) null, 104, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void o() {
        f0.M.postDelayed(new d(), 500);
    }

    /* access modifiers changed from: private */
    public static final void p() {
        i.j().g(g3.m(), u0.J("sn.help-center", y6.b.DIALOG));
    }

    /* access modifiers changed from: private */
    public static final void q() {
    }

    public static final void r(Fragment fragment) {
        sd.a.h("sn.test-crash-reporting");
        Fragment fragment2 = fragment;
        j("If you tap 'Crash' button you will need to relaunch the app in order to send the crashlytics report.\n\n'Native Crash' on Android simulates memory issues, so try again if the app does not crash.", fragment2, false, (Runnable) null, r.m(new MessageBoxFragment.AlertScreenButton("Crash", AppMeasurement.CRASH_ORIGIN, new e()), new MessageBoxFragment.AlertScreenButton("Native Crash", AppMeasurement.CRASH_ORIGIN, new f()), new MessageBoxFragment.AlertScreenButton("No", mpsrvConstants.PYRBEButtonNameNo, new g())), 0, (String) null, 104, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void s() {
        throw new RuntimeException("Test Crash");
    }

    /* access modifiers changed from: private */
    public static final void t() {
        Configuration.kkndx();
    }

    /* access modifiers changed from: private */
    public static final void u() {
        sd.a.h("sn.account");
    }

    public static final void v(@NotNull String str, String str2) {
        x(str, str2, (String) null, 4, (Object) null);
    }

    public static final void w(@NotNull String str, String str2, String str3) {
        if (a3.f30957b) {
            StringBuilder sb2 = new StringBuilder("DEVELOPER WARNING!\n\n");
            if (str2 != null) {
                sb2.append("From: ");
                sb2.append(str2);
                sb2.append("\n");
            }
            sb2.append("Message: ");
            sb2.append(str);
            sb2.append("\n\n");
            if (str3 != null) {
                sb2.append(str3);
            }
            j(sb2.toString(), g3.m(), true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
        }
    }

    public static /* synthetic */ void x(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        w(str, str2, str3);
    }
}
