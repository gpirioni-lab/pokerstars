package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y6;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.components.WebSignUpFragment;
import com.pokerstars.mpbba.api.e;
import java.util.List;
import sd.a;
import we.j;

public class r9 extends WebSignUpFragment implements NavigationBarDelegate {
    protected x3 I;

    public /* synthetic */ List getLeftButtons() {
        return e.a(this);
    }

    public NavigationBarDelegate getNavigationBarDelegate() {
        return this;
    }

    public /* synthetic */ List getRightButtons() {
        return e.b(this);
    }

    @Nullable
    public String getTitleText() {
        return y6.f(i0());
    }

    public /* synthetic */ View getTitleView() {
        return e.d(this);
    }

    /* access modifiers changed from: package-private */
    public String i0() {
        return "sn.signup";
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
            a.h(i0());
        }
    }

    public void onPause() {
        super.onPause();
        if (j.e(this.I)) {
            this.I.I(true);
        }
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
