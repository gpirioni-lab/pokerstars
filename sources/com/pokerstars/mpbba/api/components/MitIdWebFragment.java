package com.pokerstars.mpbba.api.components;

import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.MitIdContainer;
import com.pokerstars.mpbba.mpbbaConstants;
import org.jetbrains.annotations.NotNull;

public final class MitIdWebFragment extends StarsWebFragment {
    @NotNull
    public String getScreenName() {
        return mpbbaConstants.PYRScreenId_MitId;
    }

    @NotNull
    public BaseWebViewContainer getWebViewContainer() {
        return new MitIdContainer();
    }
}
