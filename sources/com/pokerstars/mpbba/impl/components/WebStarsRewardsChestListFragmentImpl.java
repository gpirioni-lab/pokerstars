package com.pokerstars.mpbba.impl.components;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.Translation;

public abstract class WebStarsRewardsChestListFragmentImpl extends BaseWebScreen {
    private final NavigationBarDelegate navigationBarDelegate = new NavigationBarDelegate.BasicNavigationBarDelegate() {
        @Nullable
        public String getTitleText() {
            return Translation.translate("TXTCLI_Chests");
        }
    };

    public NavigationBarDelegate getNavigationBarDelegate() {
        return this.navigationBarDelegate;
    }

    @NonNull
    public String getScreenName() {
        return mpbbaConstants.PYRScreenId_StarsRewardsChestList;
    }

    public String getStyleName() {
        return BaseWebScreen.getStyleName(this);
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        return StarsRewardsChestListWebViewContainer.getStarsRewardsChestListWebViewContainer();
    }

    /* access modifiers changed from: protected */
    public void initImpl() {
    }
}
