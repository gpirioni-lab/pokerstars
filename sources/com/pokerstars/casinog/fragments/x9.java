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
import com.pokerstars.mpbba.api.components.WebVipStoreFragment;
import com.pokerstars.mpbba.api.e;
import java.util.List;
import ld.j1;
import we.g0;
import we.j;

public class x9 extends WebVipStoreFragment implements z7, i4 {
    private final NavigationBarDelegate I = new a();
    private s9 K = null;
    protected x3 L;

    class a implements NavigationBarDelegate {
        a() {
        }

        public /* synthetic */ List getLeftButtons() {
            return e.a(this);
        }

        public /* synthetic */ List getRightButtons() {
            return e.b(this);
        }

        @NonNull
        public String getTitleText() {
            return y6.f(x9.this.i0());
        }

        public /* synthetic */ View getTitleView() {
            return e.d(this);
        }
    }

    class b implements s9 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f24745a;

        b(View view) {
            this.f24745a = view;
        }

        public void c0() {
            x9.this.z0(this.f24745a);
        }
    }

    /* access modifiers changed from: private */
    public void z0(View view) {
        s activity = getActivity();
        if (activity != null) {
            g0.M(activity, view, j1.lobby_tab_background, g0.d());
        }
    }

    public /* synthetic */ void A0() {
        h4.a(this);
    }

    @NonNull
    public x9 B0(@NonNull y6.b bVar) {
        super.init();
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString(y6.f31843b, bVar.f31848id);
        return this;
    }

    @Nullable
    public NavigationBarDelegate getNavigationBarDelegate() {
        return this.I;
    }

    @Nullable
    public String getStyleName() {
        return y6.g(super.getStyleName(), sf.e.f(getArguments()), sf.e.g(getArguments(), ""));
    }

    @NonNull
    public String i0() {
        return "sn.vip";
    }

    public boolean isTabBarVisible() {
        return false;
    }

    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        x3 x3Var = new x3(i0());
        this.L = x3Var;
        return x3Var.x(super.onCreateView(layoutInflater, viewGroup, bundle), layoutInflater, bundle);
    }

    public void onDestroyView() {
        x3 x3Var = this.L;
        if (x3Var != null) {
            x3Var.y();
        }
        y7.e().n(this.K);
        this.K = null;
        super.onDestroyView();
    }

    public void onFragmentFocusChanged(boolean z10) {
        if (j.e(this.L)) {
            this.L.B(z10);
        }
        if (z10) {
            A0();
        }
    }

    public void onPause() {
        super.onPause();
        this.L.E(false);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (j.e(this.L)) {
            this.L.D(getActivity());
        }
        if (this.K == null) {
            this.K = new b(view);
        }
        y7.e().d(this.K);
        z0(view);
    }

    public void showLoadingViewVisible(boolean z10) {
        if (!z10) {
            super.showLoadingViewVisible(z10);
        }
        this.L.E(z10);
    }
}
