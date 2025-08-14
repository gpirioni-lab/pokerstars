package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.s;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z7;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.WebLeaderBoardsFragment;
import com.pokerstars.mpbba.api.e;
import java.util.List;
import ld.j1;
import we.g0;
import we.j;

public class i9 extends WebLeaderBoardsFragment implements NavigationBarDelegate, z7 {
    protected x3 I;
    protected t6 K = new a();

    class a extends t6 {
        a() {
        }

        public void J() {
            if (k1.RESET_TO_LOBBY_ON_LOGOUT.off() && g3.u(i9.this)) {
                g3.f(i9.this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
            }
        }
    }

    public /* synthetic */ List getLeftButtons() {
        return e.a(this);
    }

    public NavigationBarDelegate getNavigationBarDelegate() {
        return this;
    }

    public /* synthetic */ List getRightButtons() {
        return e.b(this);
    }

    public String getStyleName() {
        return sf.e.g(getArguments(), "@wide-screen-dialog");
    }

    @Nullable
    public String getTitleText() {
        return y6.f("sn.leaderboards");
    }

    public /* synthetic */ View getTitleView() {
        return e.d(this);
    }

    /* access modifiers changed from: package-private */
    public String i0() {
        return "sn.leaderboards";
    }

    public boolean isTabBarVisible() {
        return false;
    }

    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        x3 x3Var = new x3(i0());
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
        if (j.e(this.I)) {
            this.I.B(z10);
        }
        if (z10) {
            sd.a.h(i0());
            s activity = getActivity();
            View view = getView();
            if (activity != null && view != null) {
                g0.M(activity, view, j1.nav_transparent_dark, true);
            }
        }
    }

    public void onPause() {
        super.onPause();
        this.I.E(false);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (j.e(this.I)) {
            this.I.D(getActivity());
        }
    }

    public void showLoadingViewVisible(boolean z10) {
        if (!z10) {
            super.showLoadingViewVisible(z10);
        }
        this.I.E(z10);
    }
}
