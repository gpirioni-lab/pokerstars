package com.pokerstars.casinog.fragments;

import ag.t;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.MfTableServiceDelegate;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.h4;
import com.pokerstars.mf.i4;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z7;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.e;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Error;
import java.util.List;
import ld.f0;
import ld.j1;
import we.g0;
import we.j;

public class h9 extends ce implements NavigationBarDelegate, z7, i4 {
    protected x3 I;
    @Nullable
    private MfTableServiceDelegate K;

    /* access modifiers changed from: private */
    public /* synthetic */ void B0() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof g0) {
            onFragmentFocusChanged(((g0) parentFragment).Y0());
        }
    }

    @NonNull
    public static h9 C0() {
        h9 h9Var = new h9();
        h9Var.initImpl((String) null);
        return h9Var;
    }

    public h9 A0(@Nullable String str) {
        initImpl(str);
        return this;
    }

    public /* synthetic */ List getLeftButtons() {
        return e.a(this);
    }

    @NonNull
    public NavigationBarDelegate getNavigationBarDelegate() {
        return this;
    }

    public /* synthetic */ List getRightButtons() {
        return e.b(this);
    }

    public String getStyleName() {
        return sf.e.g(getArguments(), StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE);
    }

    @Nullable
    public String getTitleText() {
        return y6.f("sn.ice");
    }

    public /* synthetic */ View getTitleView() {
        return e.d(this);
    }

    @NonNull
    public String i0() {
        return "sn.ice";
    }

    public boolean isTabBarVisible() {
        return false;
    }

    public boolean onBackPressed() {
        return false;
    }

    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        x3 x3Var = new x3(i0());
        this.I = x3Var;
        View x10 = x3Var.x(super.onCreateView(layoutInflater, viewGroup, bundle), layoutInflater, bundle);
        f0.M.post(new g9(this));
        x10.setBackgroundColor(-16777216);
        return x10;
    }

    public void onDestroyView() {
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.y();
        }
        MfTableServiceDelegate mfTableServiceDelegate = this.K;
        if (mfTableServiceDelegate != null) {
            mfTableServiceDelegate.b();
            this.K = null;
        }
        super.onDestroyView();
    }

    public void onError(@NonNull Error error) {
        if (j.e(this.I)) {
            this.I.A();
            this.I.E(true);
        }
    }

    public void onFragmentFocusChanged(boolean z10) {
        if (z10) {
            z0();
            s activity = getActivity();
            View view = getView();
            if (!(activity == null || view == null)) {
                g0.M(activity, view, j1.nav_transparent_dark, true);
            }
        }
        if (j.e(this.I)) {
            this.I.B(z10);
            this.I.I(!z10);
        }
    }

    public void onLogout() {
        if (j.e(this.I)) {
            this.I.E(false);
        }
        if (g3.u(this)) {
            g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }
    }

    public void onPause() {
        super.onPause();
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.I(true);
        }
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (j.e(this.I)) {
            this.I.D(getActivity());
        }
        if (MfRAMService.R1().P4()) {
            this.K = new t(this);
        }
    }

    public void showLoadingViewVisible(boolean z10) {
        if (!z10) {
            super.showLoadingViewVisible(false);
        }
        if (j.e(this.I)) {
            this.I.E(z10);
        }
    }

    public /* synthetic */ void z0() {
        h4.a(this);
    }
}
