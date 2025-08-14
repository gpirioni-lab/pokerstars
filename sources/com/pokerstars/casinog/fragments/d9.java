package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.s;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.b4;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z7;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.components.WebChestAnimationFragment;
import ld.j1;
import ld.m1;
import ld.o1;
import sd.a;
import sf.e;
import we.g0;
import we.j;

public class d9 extends WebChestAnimationFragment implements z7 {
    protected x3 I;

    /* access modifiers changed from: private */
    public /* synthetic */ void z0(View view) {
        close();
    }

    public NavigationBarDelegate getNavigationBarDelegate() {
        return null;
    }

    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return FragmentDelegate.ScreenOrientation.DEFAULT;
    }

    public String getStyleName() {
        return e.g(getArguments(), "@wide-screen-dialog");
    }

    /* access modifiers changed from: package-private */
    public String i0() {
        return "sn.chest.opening.game";
    }

    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(o1.fragment_mf_web_x_button, viewGroup, false);
        x3 x3Var = new x3(i0(), b4.PROGRESS);
        this.I = x3Var;
        viewGroup2.addView(x3Var.x(super.onCreateView(layoutInflater, viewGroup, bundle), layoutInflater, bundle), 0);
        View findViewById = viewGroup2.findViewById(m1.close);
        if (findViewById != null) {
            findViewById.setOnClickListener(new c9(this));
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
        d.K(view, w1.L(y7.e().h("@web-add-x-button-style")));
        s activity = getActivity();
        if (activity != null) {
            g0.M(activity, view, j1.black, true);
        }
    }

    public void showLoadingViewVisible(boolean z10) {
        if (!z10) {
            super.showLoadingViewVisible(z10);
        }
        this.I.E(z10);
    }
}
