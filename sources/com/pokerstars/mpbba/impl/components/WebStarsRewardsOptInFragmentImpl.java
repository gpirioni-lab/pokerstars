package com.pokerstars.mpbba.impl.components;

import androidx.annotation.NonNull;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.mpbbaConstants;

public class WebStarsRewardsOptInFragmentImpl extends BaseWebScreen {
    public NavigationBarDelegate getNavigationBarDelegate() {
        return NavigationBarDelegate.BASIC_NAVIGATION_BA_BAR_DELEGATE;
    }

    @NonNull
    public String getScreenName() {
        return mpbbaConstants.PYRScreenId_StarsRewardsOptIn;
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        return new WebStarsRewardsOptInContainer();
    }
}
