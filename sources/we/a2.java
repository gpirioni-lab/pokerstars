package we;

import androidx.fragment.app.Fragment;
import com.google.android.material.snackbar.Snackbar;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.u9;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mppoker.PKRGameItemType;
import com.pokerstars.mpsrv.mpsrvConstants;
import hf.i;
import hf.u0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import vf.f;
import vf.q;
import vf.r0;

public final class a2 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a2 f28618a = new a2();

    /* renamed from: b  reason: collision with root package name */
    private static Snackbar f28619b;

    static final class a extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Fragment f28620l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f28621m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Fragment fragment, Function0<Unit> function0) {
            super(0);
            this.f28620l = fragment;
            this.f28621m = function0;
        }

        public final void invoke() {
            a2.f28618a.g(this.f28620l);
            this.f28621m.invoke();
        }
    }

    static final class b extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f28622l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(Function0<Unit> function0) {
            super(0);
            this.f28622l = function0;
        }

        public final void invoke() {
            this.f28622l.invoke();
        }
    }

    public static final class c extends Navigator.TaskActivityRunnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CharSequence f28623a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f28624b;

        c(CharSequence charSequence, int i10) {
            this.f28623a = charSequence;
            this.f28624b = i10;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
            r0 = (com.pokerstars.mpbba.impl.activities.BaseActivityImpl) r0;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r8 = this;
                android.app.Activity r0 = r8.getActivity()
                boolean r1 = r0 instanceof com.pokerstars.mpbba.impl.activities.BaseActivityImpl
                if (r1 == 0) goto L_0x0097
                com.pokerstars.mpbba.impl.activities.BaseActivityImpl r0 = (com.pokerstars.mpbba.impl.activities.BaseActivityImpl) r0
                android.view.View r1 = r0.getBaseView()
                if (r1 == 0) goto L_0x0097
                java.lang.CharSequence r2 = r8.f28623a
                int r3 = r8.f28624b
                we.a2 r4 = we.a2.f28618a
                r5 = -1
                com.google.android.material.snackbar.Snackbar r1 = com.google.android.material.snackbar.Snackbar.make((android.view.View) r1, (java.lang.CharSequence) r2, (int) r5)
                android.view.View r2 = r1.getView()
                int r5 = com.google.android.material.R.id.snackbar_text
                android.view.View r2 = r2.findViewById(r5)
                android.widget.TextView r2 = (android.widget.TextView) r2
                if (r2 != 0) goto L_0x002a
                goto L_0x002f
            L_0x002a:
                r5 = 10
                r2.setMaxLines(r5)
            L_0x002f:
                r4.f(r1)
                com.google.android.material.snackbar.Snackbar r1 = r4.c()
                r2 = 1
                if (r1 != 0) goto L_0x003a
                goto L_0x003d
            L_0x003a:
                r1.setAnimationMode(r2)
            L_0x003d:
                com.google.android.material.snackbar.Snackbar r1 = r4.c()
                if (r1 == 0) goto L_0x0048
                android.view.View r1 = r1.getView()
                goto L_0x0049
            L_0x0048:
                r1 = 0
            L_0x0049:
                android.view.ViewGroup r1 = (android.view.ViewGroup) r1
                r5 = 0
                r1.setBackgroundColor(r5)
                java.lang.String r5 = "alert-snackbar-style"
                com.google.gson.JsonObject r5 = com.pokerstars.mf.y7.f(r5)
                com.pokerstars.casinog.views.d.K(r1, r5)
                android.view.ViewGroup$LayoutParams r5 = r1.getLayoutParams()
                boolean r6 = r5 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
                r7 = 49
                if (r6 == 0) goto L_0x0070
                r6 = r5
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r6
                r6.f4189c = r7
                int[] r0 = r0.getLocationInWindow()
                r0 = r0[r2]
                r6.topMargin = r0
                goto L_0x0081
            L_0x0070:
                boolean r6 = r5 instanceof android.widget.FrameLayout.LayoutParams
                if (r6 == 0) goto L_0x0081
                r6 = r5
                android.widget.FrameLayout$LayoutParams r6 = (android.widget.FrameLayout.LayoutParams) r6
                r6.gravity = r7
                int[] r0 = r0.getLocationInWindow()
                r0 = r0[r2]
                r6.topMargin = r0
            L_0x0081:
                r1.setLayoutParams(r5)
                com.google.android.material.snackbar.Snackbar r0 = r4.c()
                if (r0 != 0) goto L_0x008b
                goto L_0x008e
            L_0x008b:
                r0.setDuration(r3)
            L_0x008e:
                com.google.android.material.snackbar.Snackbar r0 = r4.c()
                if (r0 == 0) goto L_0x0097
                r0.show()
            L_0x0097:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: we.a2.c.run():void");
        }
    }

    private a2() {
    }

    /* access modifiers changed from: private */
    public static final void i(Function0 function0) {
        function0.invoke();
    }

    /* access modifiers changed from: private */
    public static final void j(Function0 function0) {
        function0.invoke();
    }

    public final Snackbar c() {
        return f28619b;
    }

    public final void d() {
        Snackbar snackbar = f28619b;
        if (snackbar != null) {
            snackbar.dismiss();
        }
    }

    public final void e(Fragment fragment, @NotNull Function0<Unit> function0) {
        boolean z10;
        String j12 = r0.f40477a.j1();
        if (j12 == null || r.E(j12)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            function0.invoke();
            g(fragment);
            return;
        }
        h(j12, fragment, new a(fragment, function0), new b(function0));
    }

    public final void f(Snackbar snackbar) {
        f28619b = snackbar;
    }

    public final void g(Fragment fragment) {
        PKRGameItemType pKRGameItemType;
        String str;
        f B = q.B();
        if (B != null) {
            pKRGameItemType = B.m();
        } else {
            pKRGameItemType = null;
        }
        if (pKRGameItemType != PKRGameItemType.PKRIT_SitAndGo) {
            u9 Y1 = MfLobbyService.n1().Y1();
            if (Y1 != null && Y1.c()) {
                f28618a.k(Y1.b(), Y1.a());
            }
            str = "sn.buyin-tourn";
        } else {
            str = "sn.buyin";
        }
        i.j().g(fragment, u0.K(str, (String) null, y6.b.DIALOG));
    }

    public final void h(@NotNull String str, Fragment fragment, @NotNull Function0<Unit> function0, Function0<Unit> function02) {
        boolean z10;
        z1 z1Var;
        Function0<Unit> function03 = function02;
        Fragment r10 = g3.r();
        if (fragment == null || r10 == null || Intrinsics.a(fragment.getClass(), r10.getClass())) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            h hVar = h.f28672a;
            MessageBoxFragment.AlertScreenButton[] alertScreenButtonArr = new MessageBoxFragment.AlertScreenButton[2];
            alertScreenButtonArr[0] = new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Confirm", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "confirm", new y1(function0));
            String r11 = z2.r("TXTCLI_Cancel", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            if (function03 != null) {
                z1Var = new z1(function03);
            } else {
                z1Var = null;
            }
            alertScreenButtonArr[1] = new MessageBoxFragment.AlertScreenButton(r11, mpsrvConstants.PYRBEButtonNameCancel, z1Var);
            h.j(str, fragment, true, (Runnable) null, r.m(alertScreenButtonArr), 0, (String) null, 104, (Object) null);
        }
    }

    public final void k(@NotNull CharSequence charSequence, int i10) {
        g3.Q(new c(charSequence, i10), (Navigator.OnCompletedListener) null, 2, (Object) null);
    }
}
