package com.pokerstars.mpbba.impl.components;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.components.WebViewScreenUtils;

public class WebStarsRewardsInfoContainer extends BaseWebViewContainer {
    /* access modifiers changed from: protected */
    public boolean closeOnBackPressed() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void didFinishNavigation() {
        super.didFinishNavigation();
        hideLoadingView();
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String getWebTag() {
        return "starsrewards_info";
    }

    /* access modifiers changed from: protected */
    public void processJavaScriptMessage(@NonNull String str, @NonNull String str2) {
        if (!isValidJScriptMsgHandler(str2) || !"close".equalsIgnoreCase(str)) {
            super.processJavaScriptMessage(str, str2);
        } else {
            closeWebScreen();
        }
    }

    /* access modifiers changed from: protected */
    public boolean processURL(WebViewScreenUtils.UriDetails uriDetails) {
        WebViewScreenUtils.UriDetails build = WebViewScreenUtils.UriDetails.build(UrlUtils.safeParseUri("WebStarsRewardsInfoContainer", WebComponentsConstants.EXTERNAL_PREFIX + uriDetails.uri.toString()));
        if (build != null) {
            uriDetails = build;
        }
        return super.processURL(uriDetails);
    }
}
