package com.pokerstars.mpbba.api.components.starsweb;

import com.pokerstars.mpbba.impl.components.StarsWebEulaContainer;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import com.pokerstars.mpsrv.Authentication;
import org.jetbrains.annotations.NotNull;

public final class EulaAuthModule extends AuthModule {
    public boolean logout(@NotNull String str, @NotNull String[] strArr) {
        Authentication.relogin();
        StarsWebViewContainer webContainer = getWebContainer();
        if (webContainer instanceof StarsWebEulaContainer) {
            ((StarsWebEulaContainer) webContainer).setAvoidLogoutOnClose(true);
        }
        if (webContainer != null) {
            webContainer.closeWebScreen();
        }
        return true;
    }
}
