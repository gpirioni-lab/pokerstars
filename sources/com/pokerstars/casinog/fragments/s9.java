package com.pokerstars.casinog.fragments;

import android.view.View;
import com.pokerstars.mf.y6;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.components.WebStarsRewardsChestListFragment;
import com.pokerstars.mpbba.api.e;
import com.pokerstars.mpbba.impl.components.WebComponentVisualInterface;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import we.g0;

public final class s9 extends WebStarsRewardsChestListFragment implements NavigationBarDelegate {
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
        return g0.F() ? "@wide-screen-dialog" : super.getStyleName();
    }

    public String getTitleText() {
        return y6.f(i0());
    }

    public /* synthetic */ View getTitleView() {
        return e.d(this);
    }

    @NotNull
    public final String i0() {
        return "sn.chests";
    }

    public boolean isTabBarVisible() {
        return false;
    }

    public void onSetSize(@NotNull WebComponentVisualInterface.SetSizeData setSizeData) {
        if (g0.F()) {
            WebComponentVisualInterface.SetSizeData setSizeData2 = new WebComponentVisualInterface.SetSizeData();
            setSizeData2.requestedWidth = (float) (((double) g0.w(requireContext()).x) * 0.75d);
            setSizeData2.requestedHeight = (float) (((double) g0.w(requireContext()).y) * 0.75d);
            super.onSetSize(setSizeData2);
            return;
        }
        super.onSetSize(setSizeData);
    }
}
