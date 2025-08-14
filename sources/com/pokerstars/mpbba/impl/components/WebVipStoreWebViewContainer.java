package com.pokerstars.mpbba.impl.components;

import com.pokerstars.mpbba.impl.components.WebViewScreenUtils;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRWebTokenType;

public class WebVipStoreWebViewContainer extends BaseWebViewContainer {
    private static final String VIP_STORE_TAG = "mc_vipstore";

    protected WebVipStoreWebViewContainer() {
    }

    public static WebVipStoreWebViewContainer getWebVipStoreWebViewContainer() {
        return new WebVipStoreWebViewContainer();
    }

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
        return VIP_STORE_TAG;
    }

    public boolean loadInitialURLWithToken() {
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean processURL(WebViewScreenUtils.UriDetails uriDetails) {
        if (!Configuration.isApplicationScheme(uriDetails.scheme) || !WebComponentsConstants.VIPSTORE.equalsIgnoreCase(uriDetails.host) || !WebComponentsConstants.HIDE.equalsIgnoreCase(uriDetails.path)) {
            return super.processURL(uriDetails);
        }
        closeWebScreen();
        return true;
    }
}
