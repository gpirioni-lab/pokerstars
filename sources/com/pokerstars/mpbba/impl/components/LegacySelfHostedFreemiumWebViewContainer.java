package com.pokerstars.mpbba.impl.components;

import com.pokerstars.mpbba.impl.components.WebViewScreenUtils;
import com.pokerstars.mpsrv.PYRWebTokenType;

public class LegacySelfHostedFreemiumWebViewContainer extends BaseWebViewContainer {
    /* access modifiers changed from: protected */
    public void didFinishNavigation() {
        super.didFinishNavigation();
        hideLoadingView();
    }

    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        return "freemium-buy-play-chips";
    }

    public boolean loadInitialURLWithToken() {
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean processURL(WebViewScreenUtils.UriDetails uriDetails) {
        if (!WebComponentsConstants.FREEMIUM.equals(uriDetails.host) || !WebComponentsConstants.LEAVE.equals(uriDetails.path)) {
            return super.processURL(uriDetails);
        }
        closeWebScreen();
        return true;
    }
}
