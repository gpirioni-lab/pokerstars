package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.pokerstars.mf.b4;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z7;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.components.WebContactSupportFragment;
import com.pokerstars.mpbba.api.e;
import com.pokerstars.mpbba.impl.components.BaseWebScreen;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sd.a;
import we.g0;
import we.p1;

public final class e9 extends WebContactSupportFragment implements NavigationBarDelegate, z7 {
    private x3 I;

    public /* synthetic */ List getLeftButtons() {
        return e.a(this);
    }

    public /* synthetic */ List getRightButtons() {
        return e.b(this);
    }

    public String getStyleName() {
        Bundle arguments = getArguments();
        String str = null;
        if (arguments != null) {
            str = arguments.getString(BaseWebScreen.STYLE_NAME, (String) null);
        }
        if (p1.u(str)) {
            return str;
        }
        if (g0.F()) {
            return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE;
        }
        return StyleConstants.StyleNames.PLATFORM_STYLE;
    }

    @NotNull
    public String getTitleText() {
        String str;
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("action-payload");
            if (string != null) {
                str = w1.N(w1.G(string).get("title"));
            } else {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return y6.f("sn.contact.support");
    }

    public /* synthetic */ View getTitleView() {
        return e.d(this);
    }

    public boolean isTabBarVisible() {
        return false;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        x3 x3Var = new x3(y0(), (b4) null, 2, (DefaultConstructorMarker) null);
        this.I = x3Var;
        return x3Var.x(onCreateView, layoutInflater, bundle);
    }

    public void onFragmentFocusChanged(boolean z10) {
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.B(z10);
        }
        if (z10) {
            a.h(y0());
        }
    }

    public void onPause() {
        super.onPause();
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.E(false);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.D(getActivity());
        }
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

    @NotNull
    public final String y0() {
        return "sn.contact.support";
    }

    @NotNull
    /* renamed from: z0 */
    public e9 getNavigationBarDelegate() {
        return this;
    }
}
