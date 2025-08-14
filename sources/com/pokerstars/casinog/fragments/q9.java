package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.h4;
import com.pokerstars.mf.i4;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y6;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.WebRestorePasswordFragment;
import com.pokerstars.mpbba.api.e;
import com.pokerstars.mpbba.api.utils.Finishable;
import java.util.List;
import jf.p0;
import we.g0;
import we.j;

public class q9 extends WebRestorePasswordFragment implements NavigationBarDelegate, i4 {
    protected x3 I;

    public /* synthetic */ void B0() {
        h4.a(this);
    }

    public void close() {
        g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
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

    public Class<? extends Finishable> getStateToFinishOnDismiss() {
        return p0.class;
    }

    public String getStyleName() {
        return g0.F() ? super.getStyleName() : "@platform-screen-full-screen";
    }

    @Nullable
    public String getTitleText() {
        return y6.f("sn.forgot.pass");
    }

    public /* synthetic */ View getTitleView() {
        return e.d(this);
    }

    @NonNull
    public String i0() {
        return "sn.forgot.pass";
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
            B0();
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
