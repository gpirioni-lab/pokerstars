package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.mpbbaConstants;

public abstract class WebRMForm2FragmentImpl extends BaseWebScreen {
    private static final String WEB_RMF_TRIGGER_POINT = "WEB_RMF_TRIGGER_POINT";

    @NonNull
    public String getScreenName() {
        return mpbbaConstants.PYRScreenId_RMF;
    }

    public String getStyleName() {
        return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_NO_NAVIGATION_BAR_STYLE;
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        return WebRMFormWebViewContainer.getWebRMFormWebViewContainer(getArguments().getString(WEB_RMF_TRIGGER_POINT));
    }

    /* access modifiers changed from: protected */
    public void initImpl(String str) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        if (str != null) {
            arguments.putString(WEB_RMF_TRIGGER_POINT, str);
        }
        setArguments(arguments);
    }
}
