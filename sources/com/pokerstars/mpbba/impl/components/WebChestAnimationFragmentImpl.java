package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.Authorization;

public abstract class WebChestAnimationFragmentImpl extends BaseWebScreen {
    private static final String CHEST_ID = "WebChestAnimationFragment_CHEST_ID";

    public NavigationBarDelegate getNavigationBarDelegate() {
        return NavigationBarDelegate.BASIC_NAVIGATION_BA_BAR_DELEGATE;
    }

    @NonNull
    public String getScreenName() {
        return mpbbaConstants.PYRScreenId_ChestAnimation;
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        String str;
        Bundle arguments = getArguments();
        if (arguments == null) {
            str = null;
        } else {
            str = arguments.getString(CHEST_ID);
        }
        if (Authorization.isChestOpening2Enabled()) {
            return StarsWebChestContainer.getWebChestAnimationContainer(str);
        }
        return ChestAnimationWebViewContainer.getChestAnimationWebViewContainer(str);
    }

    public void initImpl(String str) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString(CHEST_ID, str);
        setArguments(arguments);
    }
}
