package com.pokerstars.casinog.fragments;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.v1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.starsweb.MiniGamesModule;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import ld.m1;
import ld.o1;
import le.d0;
import we.j;
import we.l0;

public class l5 extends j5 {
    protected x3 T;

    public static class a extends StarsWebViewContainer {
        protected a(@NonNull String str) {
            setWebTag(str);
        }

        public static a j(@NonNull String str) {
            return new a(str);
        }

        public PYRWebTokenType getTokenType() {
            return PYRWebTokenType.PYRT_RationalWebServices;
        }

        /* access modifiers changed from: protected */
        public void initStarsWebModules() {
            super.initStarsWebModules();
            addStarsWebModule(new MiniGamesModule());
        }

        /* access modifiers changed from: protected */
        public boolean isScreenLoadedOnBridgeReady() {
            return false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J0(View view) {
        close();
    }

    /* access modifiers changed from: protected */
    public String H0() {
        return getArguments().getString("CasinoBonusGameFragment_TAG");
    }

    public l5 I0(d0 d0Var) {
        Uri.Builder appendQueryParameter = new Uri.Builder().authority(d0Var.d()).appendQueryParameter("bonusId", String.valueOf(d0Var.a())).appendQueryParameter("bonusCampaignId", String.valueOf(d0Var.b())).appendQueryParameter("hostapptype", "nma3").appendQueryParameter("host", String.valueOf(l0.a()));
        if (v1.i()) {
            appendQueryParameter.appendQueryParameter("useNativeClose", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString("CasinoBonusGameFragment_TAG", appendQueryParameter.build().toString().substring(2));
        setArguments(arguments);
        return this;
    }

    @NonNull
    public String getScreenName() {
        return "sn.casino.bonus.game";
    }

    public String getStyleName() {
        return getNavigationBarDelegate() == null ? StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_NO_NAVIGATION_BAR_STYLE : StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE;
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        return a.j(H0());
    }

    @NonNull
    public String i0() {
        return "sn.casino.bonus.game";
    }

    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        x3 x3Var = new x3(i0());
        this.T = x3Var;
        View x10 = x3Var.x(super.onCreateView(layoutInflater, viewGroup, bundle), layoutInflater, bundle);
        if (!v1.i()) {
            return x10;
        }
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(o1.fragment_mf_web_x_button, viewGroup, false);
        viewGroup2.addView(x10, 0);
        View findViewById = viewGroup2.findViewById(m1.close);
        if (findViewById != null) {
            findViewById.setOnClickListener(new k5(this));
        }
        return viewGroup2;
    }

    public void onDestroyView() {
        x3 x3Var = this.T;
        if (x3Var != null) {
            x3Var.y();
        }
        super.onDestroyView();
    }

    public void onError(@NonNull Error error) {
        if (j.e(this.T)) {
            this.T.A();
            this.T.E(true);
        }
    }

    public void onFragmentFocusChanged(boolean z10) {
        super.onFragmentFocusChanged(z10);
        if (z10) {
            B0();
        }
    }

    public void onLogout() {
        if (j.e(this.T)) {
            this.T.E(false);
        }
        if (g3.u(this)) {
            g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }
    }

    public void onPause() {
        super.onPause();
        x3 x3Var = this.T;
        if (x3Var != null) {
            x3Var.I(true);
        }
    }

    public void onViewCreated(@NonNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (j.e(this.T)) {
            this.T.D(getActivity());
        }
        d.K(view, w1.L(y7.e().h("@web-add-x-button-style")));
    }

    public void showLoadingViewVisible(boolean z10) {
        if (!z10) {
            super.showLoadingViewVisible(false);
        }
        if (j.e(this.T)) {
            this.T.E(z10);
        }
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return null;
    }
}
