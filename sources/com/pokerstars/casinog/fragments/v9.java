package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.pokerstars.mf.b4;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.z7;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.components.WebStarsRewardsOptInFragment;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sd.a;
import we.g0;
import we.j;

public final class v9 extends WebStarsRewardsOptInFragment implements z7 {
    private x3 I;

    public NavigationBarDelegate getNavigationBarDelegate() {
        return null;
    }

    public String getStyleName() {
        return g0.F() ? StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE : "@platform-screen-full-screen";
    }

    @NotNull
    public final String i0() {
        return "sn.starsrewards.optin";
    }

    public boolean isTabBarVisible() {
        return false;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        x3 x3Var = new x3(i0(), (b4) null, 2, (DefaultConstructorMarker) null);
        this.I = x3Var;
        return x3Var.x(super.onCreateView(layoutInflater, viewGroup, bundle), layoutInflater, bundle);
    }

    public void onDestroyView() {
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.y();
        }
        super.onDestroyView();
    }

    public void onFragmentFocusChanged(boolean z10) {
        x3 x3Var;
        if (j.e(this.I) && (x3Var = this.I) != null) {
            x3Var.B(z10);
        }
        if (z10) {
            a.h(i0());
        }
    }

    public void onPause() {
        super.onPause();
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.I(true);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        x3 x3Var;
        super.onViewCreated(view, bundle);
        if (j.e(this.I) && (x3Var = this.I) != null) {
            x3Var.D(getActivity());
        }
    }

    public void showLoadingViewVisible(boolean z10) {
        if (!z10) {
            super.showLoadingViewVisible(z10);
        }
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.E(z10);
        }
    }
}
