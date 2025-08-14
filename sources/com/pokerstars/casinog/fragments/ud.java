package com.pokerstars.casinog.fragments;

import ae.l2;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.core.content.res.h;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.fragment.app.s0;
import com.pokerstars.mf.MfPokerDelegate;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.d8;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.Error;
import com.pokerstars.mppoker.PKRBuyInRegErrorCode;
import com.pokerstars.mppoker.PKRGameItemType;
import hf.i;
import hf.u0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.j1;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import vf.f;
import vf.h0;
import vf.q;
import vf.r0;
import we.a2;
import we.g0;
import we.i2;
import we.z0;

public final class ud extends e {
    @NotNull

    /* renamed from: m0  reason: collision with root package name */
    public static final a f24597m0 = new a((DefaultConstructorMarker) null);

    /* renamed from: g0  reason: collision with root package name */
    private l2 f24598g0;

    /* renamed from: h0  reason: collision with root package name */
    private d8 f24599h0;

    /* renamed from: i0  reason: collision with root package name */
    private MfPokerDelegate f24600i0;

    /* renamed from: j0  reason: collision with root package name */
    private final int f24601j0 = o1.fragment_tournament_details_wrapper;
    /* access modifiers changed from: private */

    /* renamed from: k0  reason: collision with root package name */
    public boolean f24602k0;

    /* renamed from: l0  reason: collision with root package name */
    private Drawable f24603l0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ud a() {
            ud udVar = new ud();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_CATEGORY_ID", r0.f40477a.m2().toString());
            bundle.putString("ARG_TOURNAMENT_DESC", r0.l2());
            bundle.putString("ARG_TITLE", z2.r("TXTCLI_Tournament", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            bundle.putBoolean("ARG_SHOW_IMAGE", true);
            udVar.setArguments(bundle);
            return udVar;
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f24604a;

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
                f24604a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.ud.b.<clinit>():void");
        }
    }

    public static final class c extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ud f24605a;

        c(ud udVar) {
            this.f24605a = udVar;
        }

        public void J() {
            if (k1.RESET_TO_LOBBY_ON_LOGOUT.off()) {
                g3.l(this.f24605a, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
            }
        }
    }

    public static final class d extends d8 {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ud f24606b;

        static final class a extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f24607l = new a();

            a() {
                super(0);
            }

            public final void invoke() {
                r0.f40477a.q3();
            }
        }

        static final class b extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ ud f24608l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(ud udVar) {
                super(0);
                this.f24608l = udVar;
            }

            public final void invoke() {
                this.f24608l.m1();
            }
        }

        static final class c extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ ud f24609l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(ud udVar) {
                super(0);
                this.f24609l = udVar;
            }

            public final void invoke() {
                this.f24609l.m1();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(String str, ud udVar) {
            super(str);
            this.f24606b = udVar;
        }

        public void b(@NotNull Error error) {
            if (g3.m() instanceof ud) {
                if (error.getCode() == ((short) PKRBuyInRegErrorCode.PKRBIREC_MultiEntryFlight.swigValue())) {
                    a2 a2Var = a2.f28618a;
                    String message = error.getMessage();
                    ud udVar = this.f24606b;
                    a2Var.h(message, udVar, a.f24607l, new b(udVar));
                    return;
                }
                this.f24606b.m1();
                z0.j(error);
            }
        }

        public void c(long j10) {
            if (g3.m() instanceof ud) {
                a2 a2Var = a2.f28618a;
                ud udVar = this.f24606b;
                a2Var.e(udVar, new c(udVar));
            }
        }

        public void d() {
            this.f24606b.m1();
            if (!this.f24606b.f24602k0) {
                this.f24606b.f24602k0 = true;
                this.f24606b.a1();
            }
        }

        public void e() {
            this.f24606b.m1();
        }

        public void g(long j10) {
            this.f24606b.m1();
        }

        public void k() {
            this.f24606b.m1();
        }

        public void n(long j10) {
            this.f24606b.m1();
        }
    }

    public static final class e extends MfPokerDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ud f24610a;

        e(ud udVar) {
            this.f24610a = udVar;
        }

        public void D(long j10, @NotNull String str) {
            g3.h(this.f24610a, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
        }

        public void F(long j10, @NotNull String str) {
            if (this.f24610a.i1() == null) {
                this.f24610a.n1(str);
                this.f24610a.T0();
                this.f24610a.m1();
            }
        }
    }

    /* access modifiers changed from: private */
    public final String i1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("ARG_TOURNAMENT_DESC");
        }
        return null;
    }

    private final String j1() {
        r0 r0Var = r0.f40477a;
        int i10 = b.f24604a[r0Var.M1().ordinal()];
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
    public static final ud k1() {
        return f24597m0.a();
    }

    /* access modifiers changed from: private */
    public static final void l1(ud udVar, View view) {
        r0 r0Var = r0.f40477a;
        sd.c.f28159a.q(udVar.j1());
        r0 r0Var2 = r0.f40477a;
        if (r0Var2.p2()) {
            r0.v3(r0Var2, (String) null, 1, (Object) null);
        } else if (r0Var2.r2()) {
            r0Var2.x3();
        } else {
            view.setEnabled(false);
            r0Var2.p3();
            if (r0.l2() == null) {
                view.setEnabled(true);
                a2.f28618a.g(udVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void m1() {
        String str;
        l2 l2Var = this.f24598g0;
        if (l2Var != null) {
            boolean z10 = false;
            if (g0.z() || g0.F()) {
                N0(r0.f40477a.C0());
                l2Var.f19812d.setVisibility(0);
            } else {
                l2Var.f19812d.setVisibility(8);
            }
            Button button = l2Var.f19816h;
            r0 r0Var = r0.f40477a;
            h0 M1 = r0Var.M1();
            Button button2 = l2Var.f19816h;
            if (M1 != h0.DISABLED) {
                z10 = true;
            }
            button2.setEnabled(z10);
            int i10 = b.f24604a[M1.ordinal()];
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
    }

    /* access modifiers changed from: private */
    public final void n1(String str) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putString("ARG_TOURNAMENT_DESC", str);
        }
    }

    public int K0() {
        return this.f24601j0;
    }

    /* access modifiers changed from: protected */
    public boolean M0() {
        return b2.w(r0.f40477a.d0());
    }

    public void T0() {
        super.T0();
        String i12 = i1();
        if (i12 != null) {
            d8 d8Var = this.f24599h0;
            if (d8Var != null) {
                d8Var.a();
            }
            this.f24599h0 = new d(i12, this);
        }
        MfPokerDelegate mfPokerDelegate = this.f24600i0;
        if (mfPokerDelegate != null) {
            mfPokerDelegate.b();
        }
        this.f24600i0 = new e(this);
    }

    /* access modifiers changed from: protected */
    public void X0() {
        i.j().g(this, u0.K("sn.poker-game-info", r0.f40477a.d0(), y6.b.MODAL));
    }

    public void Z0() {
        super.Z0();
        d8 d8Var = this.f24599h0;
        if (d8Var != null) {
            d8Var.a();
        }
        this.f24599h0 = null;
        MfPokerDelegate mfPokerDelegate = this.f24600i0;
        if (mfPokerDelegate != null) {
            mfPokerDelegate.b();
        }
        this.f24600i0 = null;
    }

    @NotNull
    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return g0.z() ? FragmentDelegate.ScreenOrientation.PORTRAIT : FragmentDelegate.ScreenOrientation.LANDSCAPE;
    }

    public String getStyleName() {
        return g0.F() ? StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE : super.getStyleName();
    }

    @NotNull
    public String getTitleText() {
        return z2.r("TXTCLI_Tournament", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    @NotNull
    public String i0() {
        return "sn.tournament.detail";
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Drawable drawable = this.f24603l0;
        if (drawable == null) {
            drawable = h.f(getResources(), ld.k1.ic_close_dark_ripple, (Resources.Theme) null);
            if (drawable != null) {
                drawable.setTint(i2.j(getResources(), j1.lobby_topbar_default));
            } else {
                drawable = null;
            }
        }
        this.f24603l0 = drawable;
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f24598g0 = l2.a(onCreateView);
        return onCreateView;
    }

    public void onDestroy() {
        PKRGameItemType pKRGameItemType;
        f B = q.B();
        if (B != null) {
            pKRGameItemType = B.m();
        } else {
            pKRGameItemType = null;
        }
        if (pKRGameItemType == PKRGameItemType.PKRIT_SitAndGo) {
            q.f40310c.l();
        }
        super.onDestroy();
    }

    public void onDestroyView() {
        this.f24598g0 = null;
        super.onDestroyView();
    }

    public void onFragmentFocusChanged(boolean z10) {
        super.onFragmentFocusChanged(z10);
        if (z10) {
            r0.t3(i1());
            Fragment n02 = getChildFragmentManager().n0("PokerTournamentDetailsFragment");
            if (n02 instanceof de.r0) {
                ((de.r0) n02).v1(true);
            }
        }
    }

    public void onResume() {
        super.onResume();
        if (!MfRAMService.R1().B3()) {
            g3.l(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        boolean z10;
        FrameLayout frameLayout;
        Button button;
        super.onViewCreated(view, bundle);
        int i10 = 0;
        this.f24602k0 = false;
        if (!g0.D() || g0.z()) {
            z10 = false;
        } else {
            z10 = true;
        }
        de.r0 b10 = de.r0.f25087m0.b("pkr-tournament-detail", "sn.tournament.detail", z10, false);
        s0 q10 = getChildFragmentManager().q();
        q10.c(m1.detailsContainerFrameLayout, b10, "PokerTournamentDetailsFragment");
        q10.l();
        l2 l2Var = this.f24598g0;
        if (l2Var != null) {
            frameLayout = l2Var.f19815g;
        } else {
            frameLayout = null;
        }
        if (frameLayout != null) {
            if (z10) {
                i10 = 8;
            }
            frameLayout.setVisibility(i10);
        }
        m1();
        l2 l2Var2 = this.f24598g0;
        if (l2Var2 != null && (button = l2Var2.f19816h) != null) {
            button.setOnClickListener(new td(this));
        }
    }

    public boolean shouldClose() {
        return true;
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        com.pokerstars.casinog.views.d.K(view, y7.f("pkr-tournament-details-wrapper-style"));
        s activity = getActivity();
        if (activity != null) {
            g0.M(activity, view, j1.lobby_tab_background, g0.d());
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new c(this);
    }
}
