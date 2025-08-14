package com.pokerstars.casinog.fragments;

import ag.s;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.b4;
import com.pokerstars.mf.h4;
import com.pokerstars.mf.i4;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z7;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.components.WebMiniGameFragment;
import com.pokerstars.mpbba.api.e;
import com.pokerstars.mpsrv.Error;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;

public final class m9 extends WebMiniGameFragment implements NavigationBarDelegate, z7, i4 {
    private x3 I;

    /* access modifiers changed from: private */
    public static final void B0(m9 m9Var) {
        g0 g0Var;
        Fragment parentFragment = m9Var.getParentFragment();
        if (parentFragment instanceof g0) {
            g0Var = (g0) parentFragment;
        } else {
            g0Var = null;
        }
        if (g0Var != null) {
            m9Var.onFragmentFocusChanged(g0Var.Y0());
        }
    }

    /* access modifiers changed from: private */
    public static final void C0(m9 m9Var, View view) {
        m9Var.close();
    }

    public /* synthetic */ void A0() {
        h4.a(this);
    }

    public /* synthetic */ List getLeftButtons() {
        return e.a(this);
    }

    public NavigationBarDelegate getNavigationBarDelegate() {
        return null;
    }

    public /* synthetic */ List getRightButtons() {
        return e.b(this);
    }

    @NotNull
    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        if (k1.MINI_GAMES_SCREEN_ROTATION.on()) {
            return FragmentDelegate.ScreenOrientation.SENSOR;
        }
        return FragmentDelegate.ScreenOrientation.LANDSCAPE;
    }

    @NotNull
    public String getStyleName() {
        return "@platform-screen-full-screen";
    }

    public /* synthetic */ String getTitleText() {
        return e.c(this);
    }

    public /* synthetic */ View getTitleView() {
        return e.d(this);
    }

    @NotNull
    public String i0() {
        return s.a(getScreenName());
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(o1.fragment_mf_web_x_button, viewGroup, false);
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        x3 x3Var = new x3(i0(), (b4) null, 2, (DefaultConstructorMarker) null);
        this.I = x3Var;
        x3Var.x(onCreateView, layoutInflater, bundle);
        onCreateView.post(new k9(this));
        onCreateView.setBackgroundColor(-16777216);
        viewGroup2.addView(onCreateView, 0);
        View findViewById = viewGroup2.findViewById(m1.close);
        if (findViewById != null) {
            findViewById.setOnClickListener(new l9(this));
        }
        return viewGroup2;
    }

    public void onDestroyView() {
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.y();
        }
        super.onDestroyView();
    }

    public void onError(@NotNull Error error) {
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.A();
            x3Var.E(true);
        }
    }

    public void onFragmentFocusChanged(boolean z10) {
        if (z10) {
            A0();
        }
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.B(z10);
            x3Var.I(!z10);
        }
    }

    public void onLogout() {
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.E(false);
        }
        super.onLogout();
    }

    public void onPause() {
        super.onPause();
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.I(true);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.D(getActivity());
        }
        d.K(view, w1.L(y7.e().h("@web-add-x-button-style")));
    }

    public void showLoadingViewVisible(boolean z10) {
        if (!z10) {
            super.showLoadingViewVisible(false);
        }
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.E(z10);
        }
    }
}
