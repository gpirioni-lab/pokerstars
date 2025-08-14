package com.pokerstars.mpbba.impl.components;

import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.Translation;

public abstract class TwitchFragmentImpl extends StarsWebFragmentImpl {
    @NonNull
    public String getScreenName() {
        return mpbbaConstants.PYRScreenId_Twitch;
    }

    public String getStyleName() {
        return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE;
    }

    /* access modifiers changed from: protected */
    public String getTitle() {
        return Translation.translate("TXTCLI_Twitch");
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        return initStarsWebContainer(TwitchWebContainer.getTwitchWebContainer());
    }
}
