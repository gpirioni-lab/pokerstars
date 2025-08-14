package com.pokerstars.casinog.fragments;

import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import androidx.core.view.g3;
import androidx.core.view.t2;
import androidx.core.view.x2;
import androidx.fragment.app.s;
import com.pokerstars.mf.i4;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.z2;
import com.pokerstars.mf.z7;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.components.StarsWebFragment;
import com.pokerstars.mpbba.api.e;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import java.util.List;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import yf.g;
import zd.l;
import zd.m;

public final class be extends StarsWebFragment implements i4, z7, NavigationBarDelegate, a8 {
    /* access modifiers changed from: private */
    public static final WindowInsets A0(g3 g3Var, View view, WindowInsets windowInsets) {
        int i10;
        if (k1.HIDDEN_STATUS_BAR_PMC.on()) {
            i10 = x2.m.e();
        } else {
            i10 = x2.m.d();
        }
        g3Var.a(i10);
        return view.onApplyWindowInsets(windowInsets);
    }

    public /* synthetic */ List getLeftButtons() {
        return e.a(this);
    }

    public /* synthetic */ List getRightButtons() {
        return e.b(this);
    }

    @NotNull
    public String getScreenName() {
        return i0();
    }

    @NotNull
    public String getStyleName() {
        return "@platform-social-casino-style";
    }

    public /* synthetic */ String getTitleText() {
        return e.c(this);
    }

    public /* synthetic */ View getTitleView() {
        return e.d(this);
    }

    @NotNull
    public BaseWebViewContainer getWebViewContainer() {
        return initStarsWebContainer((StarsWebViewContainer) l.f29153a.b(m.class));
    }

    @NotNull
    public String i0() {
        return "sn.social-casino";
    }

    public boolean onBackPressed() {
        String str;
        if (g.f40814a.a()) {
            str = "TXTMOB_Please_tap_the_XHomeX_button_t_ELL";
        } else {
            str = "TXTMOB_Please_tap_the_XBackX_button_t_ELL";
        }
        f0.N1(z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), 1);
        return true;
    }

    public void onPause() {
        View view = getView();
        if (view != null) {
            view.setKeepScreenOn(false);
        }
        super.onPause();
    }

    public void onResume() {
        View view = getView();
        if (view != null) {
            view.setKeepScreenOn(true);
        }
        super.onResume();
    }

    public void onStart() {
        s activity = getActivity();
        if (activity != null) {
            activity.setRequestedOrientation(0);
            Window window = activity.getWindow();
            if (window != null) {
                g3 a10 = t2.a(window, window.getDecorView());
                a10.e(2);
                window.getDecorView().setOnApplyWindowInsetsListener(new ae(a10));
            }
        }
        super.onStart();
    }

    public void v0() {
    }

    @NotNull
    public final be z0() {
        initWebTag("social-casino-home", "sn.social-casino", true);
        return this;
    }
}
