package com.pokerstars.mpbba.impl.components;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.Authorization;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRDownloadSource;
import com.pokerstars.mpsrv.SrvDelegate;
import com.pokerstars.mpsrv.Translation;

public abstract class WebFreemiumFragmentImpl extends BaseWebScreen {
    private final NavigationBarDelegate navigationBarDelegate = new NavigationBarDelegate.BasicNavigationBarDelegate() {
        @Nullable
        public String getTitleText() {
            return Translation.translate("TXTCLI_Buy_Play_Money_Chips");
        }
    };

    public NavigationBarDelegate getNavigationBarDelegate() {
        return this.navigationBarDelegate;
    }

    @NonNull
    public String getScreenName() {
        return mpbbaConstants.PYRScreenId_Freemium;
    }

    public String getStyleName() {
        return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE;
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        boolean z10;
        boolean z11 = false;
        if (!Authorization.isPlayMoneyOnly() || Configuration.getDownloadSource() != PYRDownloadSource.PYRD_GooglePlay) {
            z10 = false;
        } else {
            z10 = true;
        }
        SrvDelegate srvDelegate = PlatformApplication.getInstance().getSrvDelegate();
        if (srvDelegate != null) {
            z11 = srvDelegate.getAppCfgBool("sw-play-money-cashier.on", false);
        }
        if (z11) {
            if (z10) {
                return new PlayStoreFreemiumWebViewContainer();
            }
            return new SelfHostedFreemiumWebViewContainer();
        } else if (z10) {
            return new LegacyPlayStoreFreemiumWebViewContainer();
        } else {
            return new LegacySelfHostedFreemiumWebViewContainer();
        }
    }
}
