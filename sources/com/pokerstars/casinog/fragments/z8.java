package com.pokerstars.casinog.fragments;

import ae.i1;
import ae.u1;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfPokerDelegate;
import com.pokerstars.mf.d8;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.Error;
import com.pokerstars.mppoker.PKRBuyInRegErrorCode;
import de.w0;
import hf.i;
import hf.u0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import vf.h0;
import vf.r0;
import we.a2;
import we.g0;
import we.p1;
import we.z0;

public final class z8 extends r {
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    public static final a f24815h0 = new a((DefaultConstructorMarker) null);
    private MfPokerDelegate Z;

    /* renamed from: a0  reason: collision with root package name */
    private w2 f24816a0;

    /* renamed from: f0  reason: collision with root package name */
    private d8 f24817f0;
    /* access modifiers changed from: private */

    /* renamed from: g0  reason: collision with root package name */
    public u1 f24818g0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final z8 a(boolean z10) {
            z8 z8Var = new z8();
            Bundle bundle = new Bundle();
            bundle.putBoolean("secondary", true);
            bundle.putString("ARG_TOURNAMENT_DESC", r0.l2());
            bundle.putBoolean("showRegisterButton", z10);
            bundle.putBoolean("ARG_SHOW_MAINTENANCE", z10);
            z8Var.setArguments(bundle);
            return z8Var;
        }
    }

    private static final class b extends FragmentStateAdapter {
        public b(@NotNull Fragment fragment) {
            super(fragment);
        }

        @NotNull
        public Fragment G(int i10) {
            String str;
            if (i10 == 0) {
                return v8.M0.a();
            }
            String str2 = "pkr-tournament-prizes";
            if (i10 != 1) {
                w0.a aVar = w0.f25120v0;
                if (g0.z()) {
                    str = str2;
                } else {
                    str = "pkr-tournament-prizes-land";
                }
                return w0.a.c(aVar, str, "sn.tournament.prizes", false, false, 8, (Object) null);
            } else if (k1.POKER_IN_PLAY_LEADERBOARD_VISIBLE.on()) {
                return w8.Z.a();
            } else {
                w0.a aVar2 = w0.f25120v0;
                if (!g0.z()) {
                    str2 = "pkr-tournament-prizes-land";
                }
                return w0.a.c(aVar2, str2, "sn.tournament.prizes", false, false, 8, (Object) null);
            }
        }

        public int getItemCount() {
            int i10;
            if (k1.POKER_IN_PLAY_PRIZES_VISIBLE.on()) {
                i10 = 2;
            } else {
                i10 = 1;
            }
            if (k1.POKER_IN_PLAY_LEADERBOARD_VISIBLE.on()) {
                return i10 + 1;
            }
            return i10;
        }
    }

    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f24819a;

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
                f24819a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.z8.c.<clinit>():void");
        }
    }

    public static final class d extends d8 {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ z8 f24820b;

        static final class a extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f24821l = new a();

            a() {
                super(0);
            }

            public final void invoke() {
                r0.f40477a.q3();
            }
        }

        static final class b extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ z8 f24822l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(z8 z8Var) {
                super(0);
                this.f24822l = z8Var;
            }

            public final void invoke() {
                this.f24822l.m1();
            }
        }

        static final class c extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ z8 f24823l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(z8 z8Var) {
                super(0);
                this.f24823l = z8Var;
            }

            public final void invoke() {
                this.f24823l.e1();
                this.f24823l.m1();
            }
        }

        /* renamed from: com.pokerstars.casinog.fragments.z8$d$d  reason: collision with other inner class name */
        static final class C0350d extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ z8 f24824l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0350d(z8 z8Var) {
                super(0);
                this.f24824l = z8Var;
            }

            public final void invoke() {
                this.f24824l.m1();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(String str, z8 z8Var) {
            super(str);
            this.f24820b = z8Var;
        }

        public void b(@NotNull Error error) {
            if (g3.m() instanceof z8) {
                if (error.getCode() == ((short) PKRBuyInRegErrorCode.PKRBIREC_MultiEntryFlight.swigValue())) {
                    a2 a2Var = a2.f28618a;
                    String message = error.getMessage();
                    z8 z8Var = this.f24820b;
                    a2Var.h(message, z8Var, a.f24821l, new b(z8Var));
                    return;
                }
                z0.j(error);
            }
        }

        public void c(long j10) {
            boolean z10;
            String j12 = r0.f40477a.j1();
            if (j12 == null || r.E(j12)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f24820b.m1();
                this.f24820b.e1();
                return;
            }
            a2 a2Var = a2.f28618a;
            z8 z8Var = this.f24820b;
            a2Var.h(j12, z8Var, new c(z8Var), new C0350d(this.f24820b));
        }

        public void g(long j10) {
            this.f24820b.m1();
        }

        public void n(long j10) {
            this.f24820b.m1();
        }
    }

    public static final class e extends MfPokerDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z8 f24825a;

        e(z8 z8Var) {
            this.f24825a = z8Var;
        }

        public void D(long j10, @NotNull String str) {
            g3.l(this.f24825a, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
        }
    }

    public static final class f extends w2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z8 f24826a;

        f(z8 z8Var) {
            this.f24826a = z8Var;
        }

        public void d() {
            u1 b12;
            i1 i1Var;
            u1 b13;
            i1 i1Var2;
            int i02 = MfLobbyService.n1().i0();
            if (i02 != 1) {
                if (i02 == 3 && this.f24826a.l1() && (b13 = this.f24826a.f24818g0) != null && (i1Var2 = b13.f20235c) != null) {
                    i1Var2.f19650e.setVisibility(0);
                    i1Var2.f19650e.bringToFront();
                }
            } else if (this.f24826a.l1() && (b12 = this.f24826a.f24818g0) != null && (i1Var = b12.f20235c) != null) {
                i1Var.f19650e.setVisibility(8);
                i1Var.f19650e.bringToFront();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void e1() {
        i.j().g(this, u0.K("sn.buyin-tourn", (String) null, y6.b.DIALOG));
    }

    private final void f1() {
        if (g1()) {
            m1();
            String h12 = h1();
            if (h12 != null) {
                this.f24817f0 = new d(h12, this);
            }
        }
        this.Z = new e(this);
        this.f24816a0 = new f(this);
    }

    private final boolean g1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("showRegisterButton", true);
        }
        return false;
    }

    private final String h1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("ARG_TOURNAMENT_DESC");
        }
        return null;
    }

    @NotNull
    public static final z8 i1(boolean z10) {
        return f24815h0.a(z10);
    }

    /* access modifiers changed from: private */
    public static final void j1(z8 z8Var, View view) {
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
                a2.f28618a.g(z8Var);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void k1(TabLayout.Tab tab, int i10) {
        String str;
        String str2;
        if (i10 == 0) {
            str = z2.r("TXTCLI_In_Play", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        } else if (i10 == 1) {
            if (k1.POKER_IN_PLAY_LEADERBOARD_VISIBLE.on()) {
                str2 = "TXTCLI_Players";
            } else {
                str2 = "TXTCLI_Prizes";
            }
            str = z2.r(str2, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        } else if (i10 != 2) {
            str = "";
        } else {
            str = z2.r("TXTCLI_Prizes", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
        tab.setText((CharSequence) str);
    }

    /* access modifiers changed from: private */
    public final boolean l1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("ARG_SHOW_MAINTENANCE", true);
        }
        return true;
    }

    /* access modifiers changed from: private */
    public final void m1() {
        Button button;
        boolean z10;
        String str;
        u1 u1Var = this.f24818g0;
        if (u1Var != null && (button = u1Var.f20234b) != null) {
            r0 r0Var = r0.f40477a;
            h0 M1 = r0Var.M1();
            if (M1 != h0.DISABLED) {
                z10 = true;
            } else {
                z10 = false;
            }
            button.setEnabled(z10);
            int i10 = c.f24819a[M1.ordinal()];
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

    @NotNull
    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return g0.z() ? FragmentDelegate.ScreenOrientation.PORTRAIT : FragmentDelegate.ScreenOrientation.LANDSCAPE;
    }

    public String getStyleName() {
        if (!g0.F() || (g3.r() instanceof c7)) {
            return super.getStyleName();
        }
        return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE;
    }

    public String getTitleText() {
        return y6.f(i0());
    }

    @NotNull
    public String i0() {
        return g0.z() ? "sn.tournament.inplayvertical" : "sn.tournament.inplayhorizontal";
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        u1 c10 = u1.c(layoutInflater, viewGroup, false);
        this.f24818g0 = c10;
        return c10.b();
    }

    public void onDestroyView() {
        d8 d8Var = this.f24817f0;
        if (d8Var != null) {
            d8Var.a();
        }
        this.f24817f0 = null;
        MfPokerDelegate mfPokerDelegate = this.Z;
        if (mfPokerDelegate != null) {
            mfPokerDelegate.b();
        }
        this.Z = null;
        w2 w2Var = this.f24816a0;
        if (w2Var != null) {
            w2Var.b();
        }
        this.f24816a0 = null;
        this.f24818g0 = null;
        super.onDestroyView();
    }

    /* access modifiers changed from: protected */
    public void onLogout() {
        g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        u1 u1Var = this.f24818g0;
        if (u1Var != null) {
            u1Var.f20235c.f19649d.setText(p1.C(z2.r("TXTMOB_Our_Servers_are_currently_unde_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null)));
            int i10 = 8;
            u1Var.f20235c.f19650e.setVisibility(8);
            Button button = u1Var.f20234b;
            if (g1()) {
                i10 = 0;
            }
            button.setVisibility(i10);
            u1Var.f20234b.setOnClickListener(new x8(this));
            u1Var.f20237e.setAdapter(new b(this));
            new TabLayoutMediator(u1Var.f20236d, u1Var.f20237e, new y8()).attach();
        }
        f1();
        u1 u1Var2 = this.f24818g0;
        if (u1Var2 != null) {
            y0(u1Var2.b());
        }
    }

    public boolean showLeftBackButton() {
        return true;
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("poker-tournament-inplay-root-style")));
    }
}
