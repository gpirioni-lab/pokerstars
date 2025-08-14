package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.impl.components.BaseWebScreen;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.StarsWebIceContainer;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.Authorization;
import zd.e;

public abstract class ce extends BaseWebScreen {
    public NavigationBarDelegate getNavigationBarDelegate() {
        return NavigationBarDelegate.BASIC_NAVIGATION_BA_BAR_DELEGATE;
    }

    @NonNull
    public String getScreenName() {
        return mpbbaConstants.PYRScreenId_Ice;
    }

    public String getStyleName() {
        return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE;
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        String str;
        Bundle arguments = getArguments();
        if (arguments == null) {
            str = null;
        } else {
            str = arguments.getString("WebIceScreen_PARAMS");
        }
        if (Authorization.isICE2Enabled()) {
            return StarsWebIceContainer.getWebIceContainer(str);
        }
        return e.h(str);
    }

    /* access modifiers changed from: protected */
    public void initImpl(@Nullable String str) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString("WebIceScreen_PARAMS", str);
        setArguments(arguments);
    }
}
