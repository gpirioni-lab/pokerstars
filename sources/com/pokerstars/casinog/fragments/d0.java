package com.pokerstars.casinog.fragments;

import ae.a1;
import android.graphics.Point;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.b;
import com.pokerstars.mpbba.api.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class d0 extends Fragment implements FragmentDelegate {
    @NotNull
    public static final a Q = new a((DefaultConstructorMarker) null);
    private a1 I;
    private boolean K;
    private boolean L;
    private boolean O;
    private boolean P;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final d0 a() {
            return new d0();
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(d0 d0Var, View view) {
        ((d1) d0Var.getParentFragment()).M0();
    }

    private final void z0() {
        int i10;
        int i11;
        int i12;
        a1 a1Var = this.I;
        if (a1Var != null) {
            RelativeLayout relativeLayout = a1Var.f19192n;
            int i13 = 0;
            if (this.K) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            relativeLayout.setVisibility(i10);
            RelativeLayout relativeLayout2 = a1Var.f19191m;
            if (this.L) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            relativeLayout2.setVisibility(i11);
            RelativeLayout relativeLayout3 = a1Var.f19193o;
            if (this.P) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            relativeLayout3.setVisibility(i12);
            RelativeLayout relativeLayout4 = a1Var.f19194p;
            if (!this.O) {
                i13 = 8;
            }
            relativeLayout4.setVisibility(i13);
        }
    }

    public /* synthetic */ void computeMinimumSizes(Point point) {
        b.a(this, point);
    }

    public /* synthetic */ boolean forceDialogPresentationOfChildren() {
        return b.b(this);
    }

    public /* synthetic */ Fragment getDrawerFragment(FragmentDelegate.DrawerType drawerType) {
        return b.c(this, drawerType);
    }

    public /* synthetic */ NavigationBarDelegate getNavigationBarDelegate() {
        return b.d(this);
    }

    public /* synthetic */ float getRequestedMinimumHeightPercent() {
        return b.e(this);
    }

    public /* synthetic */ float getRequestedMinimumWidthPercent() {
        return b.f(this);
    }

    @NotNull
    public String getScreenName() {
        return "sn.casino.game.details";
    }

    public /* synthetic */ FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return b.g(this);
    }

    public /* synthetic */ Class getStateToFinishOnDismiss() {
        return g.a(this);
    }

    public /* synthetic */ String getStyleName() {
        return b.h(this);
    }

    public /* synthetic */ boolean isTabBarVisible() {
        return b.i(this);
    }

    public /* synthetic */ boolean onBackPressed() {
        return b.j(this);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        a1 c10 = a1.c(layoutInflater, viewGroup, false);
        this.I = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.I = null;
        super.onDestroyView();
    }

    public /* synthetic */ void onFragmentFocusChanged(boolean z10) {
        b.k(this, z10);
    }

    public /* synthetic */ void onNavigationElementsUpdated() {
        b.l(this);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        String string;
        super.onViewCreated(view, bundle);
        d.K(view, w1.L(y7.e().h("@game-detail-bonus-style")));
        Bundle arguments = getArguments();
        if (!(arguments == null || (string = arguments.getString("action-payload")) == null)) {
            JsonObject G = w1.G(string);
            this.K = w1.I(G.get("hasFreeSpins"), false);
            this.L = w1.I(G.get("hasBonusRound"), false);
            this.O = w1.I(G.get("hasWilds"), false);
            this.P = w1.I(G.get("hasMultiplier"), false);
        }
        a1 a1Var = this.I;
        if (a1Var != null) {
            a1Var.f19180b.setOnClickListener(new c0(this));
            z0();
        }
    }

    public /* synthetic */ boolean shouldClose() {
        return b.m(this);
    }

    public /* synthetic */ boolean showBackButtonInsteadOfLeftDrawerIcon() {
        return b.n(this);
    }

    public /* synthetic */ boolean showLeftBackButton() {
        return b.o(this);
    }

    public /* synthetic */ boolean useParentForDeepLink() {
        return b.p(this);
    }
}
