package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.google.android.exoplayer2.ExoPlayer;
import com.pokerstars.mf.b4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.z7;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.WebStarsRewardsInfoFragment;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import sd.a;
import we.g0;

public final class u9 extends WebStarsRewardsInfoFragment implements z7 {
    private View I;
    private x3 K;

    /* access modifiers changed from: private */
    public static final void z0(u9 u9Var, View view) {
        g3.h(u9Var, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
    }

    public NavigationBarDelegate getNavigationBarDelegate() {
        return null;
    }

    public String getStyleName() {
        return g0.F() ? StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE : super.getStyleName();
    }

    @NotNull
    public final String i0() {
        return "sn.starsrewards.info";
    }

    public boolean isTabBarVisible() {
        return false;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(o1.fragment_web_screen, viewGroup, false);
        ViewGroup viewGroup2 = (ViewGroup) inflate.findViewById(m1.webscreen_fragment_layout);
        if (viewGroup2 != null) {
            viewGroup2.addView(super.onCreateView(layoutInflater, viewGroup, bundle), 0);
            View findViewById = viewGroup2.findViewById(m1.btn_close);
            if (findViewById != null) {
                findViewById.setAlpha(0.0f);
                findViewById.setOnClickListener(new t9(this));
            } else {
                findViewById = null;
            }
            this.I = findViewById;
        }
        x3 x3Var = new x3(i0(), (b4) null, 2, (DefaultConstructorMarker) null);
        this.K = x3Var;
        return x3Var.x(inflate, layoutInflater, bundle);
    }

    public void onDestroyView() {
        x3 x3Var = this.K;
        if (x3Var != null) {
            x3Var.y();
        }
        super.onDestroyView();
    }

    public void onFragmentFocusChanged(boolean z10) {
        x3 x3Var = this.K;
        if (x3Var != null) {
            x3Var.B(z10);
        }
        if (z10) {
            a.h(i0());
        }
    }

    public void onPause() {
        super.onPause();
        x3 x3Var = this.K;
        if (x3Var != null) {
            x3Var.E(false);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        ViewPropertyAnimator animate;
        super.onViewCreated(view, bundle);
        x3 x3Var = this.K;
        if (x3Var != null) {
            x3Var.D(getActivity());
        }
        View view2 = this.I;
        if (view2 != null && (animate = view2.animate()) != null) {
            animate.alpha(1.0f);
            animate.setStartDelay(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            animate.setDuration(250);
        }
    }

    public void showLoadingViewVisible(boolean z10) {
        if (!z10) {
            super.showLoadingViewVisible(false);
        }
        x3 x3Var = this.K;
        if (x3Var != null) {
            x3Var.E(z10);
        }
    }
}
