package com.pokerstars.mpbba.impl.components;

import androidx.annotation.NonNull;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRSwissURLType;

public abstract class WebLoginFragmentImpl extends BaseWebScreen {
    private final NavigationBarDelegate navigationBarDelegate = new NavigationBarDelegate.BasicNavigationBarDelegate();

    public NavigationBarDelegate getNavigationBarDelegate() {
        return this.navigationBarDelegate;
    }

    @NonNull
    public String getScreenName() {
        return mpbbaConstants.PYRScreenId_WebLogin;
    }

    public String getStyleName() {
        return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE;
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        if (Configuration.getSiteId() == PYRLicense.PYRL_CH) {
            return SwissStarsWebContainer.getSwissStarsWebContainer(PYRSwissURLType.PYRSUT_Login);
        }
        return new BaseWebViewContainer();
    }

    public void onPerformLogin(String str, String str2) {
        if (!Authentication.isLoggedIn()) {
            Authentication.login(str, str2);
        }
    }
}
