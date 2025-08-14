package de;

import ae.l0;
import ae.m2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonArray;
import com.pokerstars.casinog.fragments.ud;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfPokerDelegate;
import com.pokerstars.mf.d8;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.Error;
import com.pokerstars.mppoker.PKRBuyInRegErrorCode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.j1;
import org.jetbrains.annotations.NotNull;
import vf.h0;
import vf.r0;
import we.a2;
import we.g0;
import we.z0;

public class w0 extends h {
    @NotNull

    /* renamed from: v0  reason: collision with root package name */
    public static final a f25120v0 = new a((DefaultConstructorMarker) null);

    /* renamed from: r0  reason: collision with root package name */
    private Button f25121r0;

    /* renamed from: s0  reason: collision with root package name */
    private boolean f25122s0;

    /* renamed from: t0  reason: collision with root package name */
    private d8 f25123t0;

    /* renamed from: u0  reason: collision with root package name */
    private MfPokerDelegate f25124u0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ w0 c(a aVar, String str, String str2, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                z10 = true;
            }
            if ((i10 & 8) != 0) {
                z11 = true;
            }
            return aVar.b(str, str2, z10, z11);
        }

        @NotNull
        public final w0 a(@NotNull String str, @NotNull String str2, boolean z10) {
            return c(this, str, str2, z10, false, 8, (Object) null);
        }

        @NotNull
        public final w0 b(@NotNull String str, @NotNull String str2, boolean z10, boolean z11) {
            w0 w0Var = new w0();
            Bundle bundle = new Bundle();
            bundle.putString("payload_key", str);
            bundle.putString(FirebaseAnalytics.Param.SCREEN_NAME, str2);
            bundle.putString("ARG_TOURNAMENT_DESC", r0.l2());
            bundle.putBoolean("showRegisterButton", z10);
            bundle.putBoolean("ARG_SHOW_OVERLAY", z11);
            bundle.putBoolean("ARG_SHOW_MAINTENANCE", z10);
            bundle.putBoolean("secondary", true);
            w0Var.setArguments(bundle);
            return w0Var;
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f25125a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                vf.h0[] r0 = vf.h0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vf.h0 r1 = vf.h0.TAKE_YOUR_SEAT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                vf.h0 r1 = vf.h0.UNREGISTER     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                vf.h0 r1 = vf.h0.DISABLED     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f25125a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: de.w0.b.<clinit>():void");
        }
    }

    public static final class c extends d8 {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ w0 f25126b;

        static final class a extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f25127l = new a();

            a() {
                super(0);
            }

            public final void invoke() {
                r0.f40477a.q3();
            }
        }

        static final class b extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ w0 f25128l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(w0 w0Var) {
                super(0);
                this.f25128l = w0Var;
            }

            public final void invoke() {
                this.f25128l.N1();
            }
        }

        /* renamed from: de.w0$c$c  reason: collision with other inner class name */
        static final class C0357c extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ w0 f25129l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0357c(w0 w0Var) {
                super(0);
                this.f25129l = w0Var;
            }

            public final void invoke() {
                this.f25129l.y1(true);
                this.f25129l.N1();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(String str, w0 w0Var) {
            super(str);
            this.f25126b = w0Var;
        }

        public void b(@NotNull Error error) {
            if (g3.m() instanceof w0) {
                if (error.getCode() == ((short) PKRBuyInRegErrorCode.PKRBIREC_MultiEntryFlight.swigValue())) {
                    a2 a2Var = a2.f28618a;
                    String message = error.getMessage();
                    w0 w0Var = this.f25126b;
                    a2Var.h(message, w0Var, a.f25127l, new b(w0Var));
                    return;
                }
                this.f25126b.N1();
                z0.j(error);
            }
        }

        public void c(long j10) {
            if (g3.m() instanceof w0) {
                a2 a2Var = a2.f28618a;
                w0 w0Var = this.f25126b;
                a2Var.e(w0Var, new C0357c(w0Var));
            }
        }

        public void d() {
            this.f25126b.y1(true);
            this.f25126b.N1();
        }

        public void e() {
            this.f25126b.y1(true);
            this.f25126b.N1();
        }

        public void g(long j10) {
            this.f25126b.y1(true);
            this.f25126b.N1();
        }

        public void k() {
            this.f25126b.y1(true);
            this.f25126b.N1();
        }

        public void n(long j10) {
            this.f25126b.y1(true);
            this.f25126b.N1();
        }
    }

    public static final class d extends MfPokerDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w0 f25130a;

        d(w0 w0Var) {
            this.f25130a = w0Var;
        }

        public void D(long j10, @NotNull String str) {
            Unit unit;
            Fragment parentFragment = this.f25130a.getParentFragment();
            if (parentFragment != null) {
                g3.l(parentFragment, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
                unit = Unit.f39065a;
            } else {
                unit = null;
            }
            if (unit == null) {
                g3.l(this.f25130a, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
            }
        }

        public void F(long j10, @NotNull String str) {
            if (this.f25130a.K1() == null) {
                this.f25130a.P1(str);
                this.f25130a.O1();
                this.f25130a.N1();
            }
        }

        public void d(long j10, @NotNull String str) {
            if (this.f25130a.K1() == null) {
                this.f25130a.y1(true);
                this.f25130a.N1();
            }
        }

        public void o(long j10) {
            if (this.f25130a.K1() == null) {
                this.f25130a.y1(true);
                this.f25130a.N1();
            }
        }

        public void x(Error error) {
            if (this.f25130a.K1() == null) {
                this.f25130a.y1(true);
                this.f25130a.N1();
            }
        }
    }

    /* access modifiers changed from: private */
    public final String K1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("ARG_TOURNAMENT_DESC");
        }
        return null;
    }

    @NotNull
    public static final w0 L1(@NotNull String str, @NotNull String str2, boolean z10) {
        return f25120v0.a(str, str2, z10);
    }

    /* access modifiers changed from: private */
    public static final void M1(w0 w0Var, View view) {
        r0 r0Var = r0.f40477a;
        if (r0Var.p2()) {
            r0.v3(r0Var, (String) null, 1, (Object) null);
        } else if (r0Var.r2()) {
            r0Var.x3();
        } else {
            view.setEnabled(false);
            r0Var.p3();
            if (r0.l2() == null) {
                view.setEnabled(true);
                a2.f28618a.g(w0Var);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void N1() {
        boolean z10;
        String str;
        Button button = this.f25121r0;
        if (button == null) {
            return;
        }
        if (!this.f25122s0) {
            button.setVisibility(8);
            return;
        }
        r0 r0Var = r0.f40477a;
        h0 M1 = r0Var.M1();
        if (M1 != h0.DISABLED) {
            z10 = true;
        } else {
            z10 = false;
        }
        button.setEnabled(z10);
        int i10 = b.f25125a[M1.ordinal()];
        if (i10 == 1) {
            str = z2.r("TXTCLI_Take_Your_Seat", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        } else if (i10 == 2) {
            str = z2.r("TXTCLI_Unregister", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        } else if (i10 != 3) {
            str = z2.r("TXTCLI_Register_now", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        } else if (r0Var.f3()) {
            str = z2.r("TXTCLI_Unregister", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        } else {
            str = z2.r("TXTCLI_Register_now", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
        button.setText(str);
    }

    /* access modifiers changed from: private */
    public final void O1() {
        String K1 = K1();
        if (K1 != null) {
            d8 d8Var = this.f25123t0;
            if (d8Var != null) {
                d8Var.a();
            }
            this.f25123t0 = new c(K1, this);
        }
        MfPokerDelegate mfPokerDelegate = this.f25124u0;
        if (mfPokerDelegate != null) {
            mfPokerDelegate.b();
        }
        this.f25124u0 = new d(this);
    }

    /* access modifiers changed from: private */
    public final void P1(String str) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putString("ARG_TOURNAMENT_DESC", str);
        }
    }

    /* access modifiers changed from: protected */
    public boolean J0(@NotNull FragmentDelegate.DrawerType drawerType) {
        return false;
    }

    @NotNull
    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return g0.z() ? FragmentDelegate.ScreenOrientation.PORTRAIT : FragmentDelegate.ScreenOrientation.LANDSCAPE;
    }

    public String getStyleName() {
        if (g0.F()) {
            return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE;
        }
        return super.getStyleName();
    }

    public String getTitleText() {
        return y6.f(i0());
    }

    @NotNull
    public String i0() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(FirebaseAnalytics.Param.SCREEN_NAME, "sn.gai.dontsend") : null;
        return string == null ? "sn.gai.dontsend" : string;
    }

    public boolean isTabBarVisible() {
        return false;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Fragment m1() {
        Fragment parentFragment = getParentFragment();
        ud udVar = parentFragment instanceof ud ? (ud) parentFragment : null;
        return udVar != null ? udVar : this;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String o1() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("payload_key", "") : null;
        return string == null ? "" : string;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        boolean z10 = true;
        if (arguments != null) {
            z10 = arguments.getBoolean("showRegisterButton", true);
        }
        this.f25122s0 = z10;
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this instanceof q) {
            l0 c10 = l0.c(layoutInflater, viewGroup, false);
            this.f25121r0 = c10.f19799e;
            return c10.b();
        }
        m2 c11 = m2.c(layoutInflater, viewGroup, false);
        this.f25121r0 = c11.f19862e;
        return c11.b();
    }

    public void onDestroyView() {
        d8 d8Var = this.f25123t0;
        if (d8Var != null) {
            d8Var.a();
        }
        this.f25123t0 = null;
        MfPokerDelegate mfPokerDelegate = this.f25124u0;
        if (mfPokerDelegate != null) {
            mfPokerDelegate.b();
        }
        this.f25124u0 = null;
        this.f25121r0 = null;
        super.onDestroyView();
    }

    /* access modifiers changed from: protected */
    public void onLogout() {
        super.onLogout();
        g3.l(this, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, 4, (Object) null);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        Button button;
        super.onViewCreated(view, bundle);
        if (this.f25122s0 && (button = this.f25121r0) != null) {
            button.setOnClickListener(new v0(this));
        }
        N1();
        O1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public JsonArray p1() {
        return w1.H(MfLobbyService.n1().C0().get(o1()));
    }

    @NotNull
    public String q1() {
        return "pkr-tournament-details-style";
    }

    public boolean showLeftBackButton() {
        return true;
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h(q1())));
        s activity = getActivity();
        if (activity != null) {
            g0.M(activity, view, j1.lobby_tab_background, g0.d());
        }
    }
}
