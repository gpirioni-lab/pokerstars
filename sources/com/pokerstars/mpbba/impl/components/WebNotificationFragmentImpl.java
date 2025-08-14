package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.mpbbaConstants;

public abstract class WebNotificationFragmentImpl extends StarsWebFragmentImpl {
    public static final String SHOW_TITLE = "StarsWebFragmentImpl_SHOW_TITLE";

    @NonNull
    public String getScreenName() {
        return mpbbaConstants.PYRScreenId_WebNotification;
    }

    public String getStyleName() {
        return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE;
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        WebNotificationContainer webNotificationContainer = WebNotificationContainer.getWebNotificationContainer();
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(WebRamFragmentImpl.PAYLOAD, (String) null);
            if (string != null) {
                webNotificationContainer.setPayload(string);
            }
            webNotificationContainer.setShowTitle(arguments.getBoolean(SHOW_TITLE, false));
        }
        return initStarsWebContainer(webNotificationContainer);
    }
}
