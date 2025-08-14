package de;

import ae.i1;
import ae.k2;
import ag.g;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.pokerstars.casinog.fragments.r;
import com.pokerstars.casinog.fragments.ud;
import com.pokerstars.casinog.views.MfLinearLayoutManager;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfPokerDelegate;
import com.pokerstars.mf.b4;
import com.pokerstars.mf.d8;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.x3;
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
import nd.v;
import org.jetbrains.annotations.NotNull;
import vf.h0;
import we.a2;
import we.g0;
import we.p1;
import we.z0;

public class r0 extends r {
    @NotNull

    /* renamed from: m0  reason: collision with root package name */
    public static final a f25087m0 = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public k2 Z;
    /* access modifiers changed from: private */

    /* renamed from: a0  reason: collision with root package name */
    public long f25088a0 = -1;
    @NotNull

    /* renamed from: f0  reason: collision with root package name */
    private final v f25089f0;

    /* renamed from: g0  reason: collision with root package name */
    private boolean f25090g0;

    /* renamed from: h0  reason: collision with root package name */
    private d8 f25091h0;

    /* renamed from: i0  reason: collision with root package name */
    private MfPokerDelegate f25092i0;

    /* renamed from: j0  reason: collision with root package name */
    private w2 f25093j0;
    /* access modifiers changed from: private */

    /* renamed from: k0  reason: collision with root package name */
    public boolean f25094k0;

    /* renamed from: l0  reason: collision with root package name */
    private boolean f25095l0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ r0 c(a aVar, String str, String str2, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                z10 = true;
            }
            if ((i10 & 8) != 0) {
                z11 = true;
            }
            return aVar.b(str, str2, z10, z11);
        }

        @NotNull
        public final r0 a(@NotNull String str, @NotNull String str2) {
            return c(this, str, str2, false, false, 12, (Object) null);
        }

        @NotNull
        public final r0 b(@NotNull String str, @NotNull String str2, boolean z10, boolean z11) {
            r0 r0Var = new r0();
            Bundle bundle = new Bundle();
            bundle.putString("payload_key", str);
            bundle.putString(FirebaseAnalytics.Param.SCREEN_NAME, str2);
            bundle.putString("ARG_TOURNAMENT_DESC", vf.r0.l2());
            bundle.putBoolean("showRegisterButton", z10);
            bundle.putBoolean("ARG_SHOW_OVERLAY", z11);
            bundle.putBoolean("ARG_SHOW_MAINTENANCE", z10);
            bundle.putBoolean("secondary", true);
            r0Var.setArguments(bundle);
            return r0Var;
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f25096a;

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
                f25096a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: de.r0.b.<clinit>():void");
        }
    }

    public static final class c extends d8 {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ r0 f25097b;

        static final class a extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f25098l = new a();

            a() {
                super(0);
            }

            public final void invoke() {
                vf.r0.f40477a.q3();
            }
        }

        static final class b extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ r0 f25099l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(r0 r0Var) {
                super(0);
                this.f25099l = r0Var;
            }

            public final void invoke() {
                r0.t1(this.f25099l, false, 1, (Object) null);
                this.f25099l.r1();
            }
        }

        /* renamed from: de.r0$c$c  reason: collision with other inner class name */
        static final class C0356c extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ r0 f25100l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0356c(r0 r0Var) {
                super(0);
                this.f25100l = r0Var;
            }

            public final void invoke() {
                r0.t1(this.f25100l, false, 1, (Object) null);
                this.f25100l.r1();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(String str, r0 r0Var) {
            super(str);
            this.f25097b = r0Var;
        }

        public void b(@NotNull Error error) {
            if (this.f25097b.isResumed() && (g3.m() instanceof r0)) {
                if (error.getCode() == ((short) PKRBuyInRegErrorCode.PKRBIREC_MultiEntryFlight.swigValue())) {
                    a2 a2Var = a2.f28618a;
                    String message = error.getMessage();
                    r0 r0Var = this.f25097b;
                    a2Var.h(message, r0Var, a.f25098l, new b(r0Var));
                    return;
                }
                this.f25097b.r1();
                z0.j(error);
            }
        }

        public void c(long j10) {
            if (this.f25097b.isResumed() && (g3.m() instanceof r0) && this.f25097b.f25088a0 == j10) {
                a2 a2Var = a2.f28618a;
                r0 r0Var = this.f25097b;
                a2Var.e(r0Var, new C0356c(r0Var));
            }
        }

        public void d() {
            r0 r0Var = this.f25097b;
            r0Var.s1(!r0Var.f25094k0);
            this.f25097b.r1();
            this.f25097b.f25094k0 = true;
        }

        public void e() {
            r0.t1(this.f25097b, false, 1, (Object) null);
            this.f25097b.r1();
        }

        public void g(long j10) {
            r0.t1(this.f25097b, false, 1, (Object) null);
            this.f25097b.r1();
        }

        public void k() {
            r0.t1(this.f25097b, false, 1, (Object) null);
            this.f25097b.r1();
        }

        public void n(long j10) {
            r0.t1(this.f25097b, false, 1, (Object) null);
            this.f25097b.r1();
        }
    }

    public static final class d extends MfPokerDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r0 f25101a;

        d(r0 r0Var) {
            this.f25101a = r0Var;
        }

        public void D(long j10, @NotNull String str) {
            Unit unit;
            Fragment parentFragment = this.f25101a.getParentFragment();
            if (parentFragment != null) {
                g3.l(parentFragment, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
                unit = Unit.f39065a;
            } else {
                unit = null;
            }
            if (unit == null) {
                g3.l(this.f25101a, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
            }
        }

        public void F(long j10, @NotNull String str) {
            if (this.f25101a.n1() == null) {
                this.f25101a.w1(str);
                this.f25101a.u1();
                this.f25101a.r1();
            }
        }

        public void d(long j10, @NotNull String str) {
            if (this.f25101a.n1() == null) {
                r0.t1(this.f25101a, false, 1, (Object) null);
                this.f25101a.r1();
            }
        }

        public void o(long j10) {
            if (this.f25101a.n1() == null) {
                r0.t1(this.f25101a, false, 1, (Object) null);
                this.f25101a.r1();
            }
        }

        public void x(Error error) {
            if (this.f25101a.n1() == null) {
                r0.t1(this.f25101a, false, 1, (Object) null);
                this.f25101a.r1();
            }
        }
    }

    public static final class e extends w2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r0 f25102a;

        e(r0 r0Var) {
            this.f25102a = r0Var;
        }

        public void d() {
            i1 i1Var;
            FrameLayout frameLayout;
            k2 Z0;
            i1 i1Var2;
            FrameLayout frameLayout2;
            int i02 = MfLobbyService.n1().i0();
            if (i02 != 1) {
                if (i02 == 3 && this.f25102a.x1() && (Z0 = this.f25102a.Z) != null && (i1Var2 = Z0.f19766b) != null && (frameLayout2 = i1Var2.f19650e) != null) {
                    frameLayout2.setVisibility(0);
                    frameLayout2.bringToFront();
                }
            } else if (this.f25102a.x1()) {
                k2 Z02 = this.f25102a.Z;
                if (!(Z02 == null || (i1Var = Z02.f19766b) == null || (frameLayout = i1Var.f19650e) == null)) {
                    frameLayout.setVisibility(8);
                    frameLayout.bringToFront();
                }
                this.f25102a.s1(false);
            }
        }
    }

    public r0() {
        v vVar = new v(j1());
        vVar.setHasStableIds(false);
        this.f25089f0 = vVar;
    }

    private final void i1() {
        i1 i1Var;
        k2 k2Var = this.Z;
        if (k2Var != null && (i1Var = k2Var.f19766b) != null) {
            i1Var.f19649d.setText(p1.C(z2.r("TXTMOB_Our_Servers_are_currently_unde_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null)));
            i1Var.f19650e.setVisibility(8);
        }
    }

    private final Fragment j1() {
        Fragment parentFragment = getParentFragment();
        ud udVar = parentFragment instanceof ud ? (ud) parentFragment : null;
        return udVar != null ? udVar : this;
    }

    private final JsonArray l1() {
        JsonElement jsonElement = MfLobbyService.n1().C0().get(k1());
        JsonArray jsonArray = new JsonArray();
        for (JsonElement jsonElement2 : w1.H(jsonElement)) {
            if (g.c(w1.s(jsonElement2, "visibility"), false, 2, (Object) null)) {
                jsonArray.add(jsonElement2);
            }
        }
        return jsonArray;
    }

    private final String m1() {
        return "pkr-tournament-details-style";
    }

    /* access modifiers changed from: private */
    public final String n1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("ARG_TOURNAMENT_DESC");
        }
        return null;
    }

    private final String o1() {
        vf.r0 r0Var = vf.r0.f40477a;
        int i10 = b.f25096a[r0Var.M1().ordinal()];
        if (i10 == 1) {
            return "Take your seat";
        }
        if (i10 == 2) {
            return "Unregister";
        }
        if (i10 != 3) {
            return "Register now";
        }
        if (r0Var.f3()) {
            return "Unregister";
        }
        return "Register now";
    }

    @NotNull
    public static final r0 p1(@NotNull String str, @NotNull String str2) {
        return f25087m0.a(str, str2);
    }

    /* access modifiers changed from: private */
    public static final void q1(r0 r0Var, View view) {
        sd.c.f28159a.q(r0Var.o1());
        vf.r0 r0Var2 = vf.r0.f40477a;
        if (r0Var2.p2()) {
            vf.r0.v3(r0Var2, (String) null, 1, (Object) null);
        } else if (r0Var2.r2()) {
            r0Var2.x3();
        } else {
            view.setEnabled(false);
            r0Var.f25088a0 = r0Var2.p3();
            if (vf.r0.l2() == null) {
                view.setEnabled(true);
                a2.f28618a.g(r0Var);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void r1() {
        boolean z10;
        String str;
        k2 k2Var = this.Z;
        if (k2Var == null) {
            return;
        }
        if (!this.f25090g0) {
            k2Var.f19770f.setVisibility(8);
            return;
        }
        vf.r0 r0Var = vf.r0.f40477a;
        h0 M1 = r0Var.M1();
        Button button = k2Var.f19770f;
        if (M1 != h0.DISABLED) {
            z10 = true;
        } else {
            z10 = false;
        }
        button.setEnabled(z10);
        Button button2 = k2Var.f19770f;
        int i10 = b.f25096a[M1.ordinal()];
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
        button2.setText(str);
    }

    public static /* synthetic */ void t1(r0 r0Var, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            r0Var.s1(z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: redrawRows");
    }

    /* access modifiers changed from: private */
    public final void u1() {
        String n12 = n1();
        if (n12 != null) {
            d8 d8Var = this.f25091h0;
            if (d8Var != null) {
                d8Var.a();
            }
            this.f25091h0 = new c(n12, this);
        }
        MfPokerDelegate mfPokerDelegate = this.f25092i0;
        if (mfPokerDelegate != null) {
            mfPokerDelegate.b();
        }
        this.f25092i0 = new d(this);
        w2 w2Var = this.f25093j0;
        if (w2Var != null) {
            w2Var.b();
        }
        this.f25093j0 = new e(this);
    }

    /* access modifiers changed from: private */
    public final void w1(String str) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putString("ARG_TOURNAMENT_DESC", str);
        }
    }

    /* access modifiers changed from: private */
    public final boolean x1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("ARG_SHOW_MAINTENANCE", true);
        }
        return true;
    }

    private final boolean y1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("ARG_SHOW_OVERLAY", true);
        }
        return true;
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

    @NotNull
    public final String k1() {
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
        this.f25090g0 = z10;
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k2 c10 = k2.c(layoutInflater, viewGroup, false);
        this.Z = c10;
        return c10.b();
    }

    public void onDestroyView() {
        d8 d8Var = this.f25091h0;
        if (d8Var != null) {
            d8Var.a();
        }
        this.f25091h0 = null;
        MfPokerDelegate mfPokerDelegate = this.f25092i0;
        if (mfPokerDelegate != null) {
            mfPokerDelegate.b();
        }
        this.f25092i0 = null;
        w2 w2Var = this.f25093j0;
        if (w2Var != null) {
            w2Var.b();
        }
        this.f25093j0 = null;
        this.Z = null;
        super.onDestroyView();
    }

    /* access modifiers changed from: protected */
    public void onLogout() {
        super.onLogout();
        g3.l(this, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, 4, (Object) null);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f25094k0 = false;
        k2 k2Var = this.Z;
        if (k2Var != null) {
            com.pokerstars.casinog.views.d.K(k2Var.f19768d, w1.L(w1.L(y7.e().h(m1()))));
            if (this.f25090g0) {
                k2Var.f19770f.setOnClickListener(new q0(this));
            }
            r1();
            u1();
            k2Var.f19769e.setAdapter(this.f25089f0);
            k2Var.f19769e.setItemAnimator((RecyclerView.m) null);
            RecyclerView recyclerView = k2Var.f19769e;
            recyclerView.setLayoutManager(new MfLinearLayoutManager(recyclerView.getContext(), 1, false));
            s1(true);
            i1();
        }
        if (y1()) {
            x3 x3Var = new x3(i0(), (b4) null, 2, (DefaultConstructorMarker) null);
            this.I = x3Var;
            x3Var.x(view, getLayoutInflater(), bundle);
            x3 x3Var2 = this.I;
            if (x3Var2 != null) {
                x3Var2.E(false);
            }
        }
    }

    public void s1(boolean z10) {
        this.f25089f0.H(l1());
        if (z10 || this.f25095l0) {
            this.f25095l0 = false;
            this.f25089f0.notifyDataSetChanged();
        }
    }

    public boolean showLeftBackButton() {
        return true;
    }

    public final void v1(boolean z10) {
        this.f25095l0 = z10;
    }
}
