package com.pokerstars.mpbba.impl.components;

import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.mpbbaConstants;

public abstract class WebMigrationFragmentImpl extends BaseWebScreen {
    @NonNull
    public String getScreenName() {
        return mpbbaConstants.PYRScreenId_WebMigration;
    }

    public String getStyleName() {
        return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_NO_NAVIGATION_BAR_STYLE;
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        return MigrationWebViewContainer.getMigrationWebViewContainer();
    }
}
