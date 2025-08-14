package com.pokerstars.mpbba.impl.components;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRSwissURLType;
import com.pokerstars.mpsrv.Translation;

public abstract class WebSignUpFragmentImpl extends BaseWebScreen {
    private final NavigationBarDelegate navigationBarDelegate = new NavigationBarDelegate.BasicNavigationBarDelegate() {
        @Nullable
        public String getTitleText() {
            return Translation.translate(WebComponentsEnums.WebRamMode.SIGN_UP.getTitleTranslationTag());
        }
    };

    public NavigationBarDelegate getNavigationBarDelegate() {
        return this.navigationBarDelegate;
    }

    @NonNull
    public String getScreenName() {
        return WebComponentsEnums.WebRamMode.SIGN_UP.getScreenName();
    }

    public String getStyleName() {
        return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE;
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        if (Configuration.getSiteId() == PYRLicense.PYRL_CH) {
            return SwissStarsWebContainer.getSwissStarsWebContainer(PYRSwissURLType.PYRSUT_Signup);
        }
        return RamWebViewContainer.getRamWebViewContainer(WebComponentsEnums.WebRamMode.SIGN_UP);
    }

    public void onPerformLogin(String str, String str2) {
        if (!Authentication.isLoggedIn()) {
            Authentication.login(str, str2);
        }
    }
}
