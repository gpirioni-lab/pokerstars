package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.s;
import com.pokerstars.mf.h4;
import com.pokerstars.mf.i4;
import com.pokerstars.mf.s9;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z7;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.components.WebRMForm2Fragment;
import com.pokerstars.mpbba.api.e;
import java.util.List;
import ld.j1;
import we.g0;
import we.j;

public class o9 extends WebRMForm2Fragment implements NavigationBarDelegate, z7, i4 {
    protected x3 I;
    private s9 K;

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0() {
        View view = getView();
        if (view != null) {
            z0(view);
        }
    }

    private void z0(View view) {
        s activity = getActivity();
        if (activity != null) {
            g0.M(activity, view, j1.lobby_tab_background, g0.d());
        }
    }

    public /* synthetic */ void A0() {
        h4.a(this);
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
        return y6.g(super.getStyleName(), sf.e.f(getArguments()), sf.e.g(getArguments(), ""));
    }

    @Nullable
    public String getTitleText() {
        return y6.f(i0());
    }

    public /* synthetic */ View getTitleView() {
        return e.d(this);
    }

    @NonNull
    public String i0() {
        return "sn.rmf";
    }

    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        x3 x3Var = new x3(i0());
        this.I = x3Var;
        return x3Var.x(super.onCreateView(layoutInflater, viewGroup, bundle), layoutInflater, bundle);
    }

    public void onDestroyView() {
        super.onDestroyView();
        if (this.K != null) {
            y7.e().n(this.K);
            this.K = null;
        }
    }

    public void onFragmentFocusChanged(boolean z10) {
        if (j.e(this.I)) {
            this.I.B(z10);
        }
        if (z10) {
            A0();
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
        this.K = new n9(this);
        y7.e().d(this.K);
        z0(view);
    }

    public void showLoadingViewVisible(boolean z10) {
        if (!z10) {
            super.showLoadingViewVisible(z10);
        }
        this.I.E(z10);
    }
}
