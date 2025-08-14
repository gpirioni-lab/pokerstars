package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.api.StringUtils;

public class StarsRewardsChestListWebViewContainer extends BaseWebViewContainer {
    private static final String WEB_TAG = "starsrewards_chest_list";

    protected StarsRewardsChestListWebViewContainer() {
    }

    public static StarsRewardsChestListWebViewContainer getStarsRewardsChestListWebViewContainer() {
        return new StarsRewardsChestListWebViewContainer();
    }

    private void handleOpenIce(String str) {
        String str2;
        String[] splitPath = WebViewScreenUtils.splitPath(str);
        if (splitPath.length > 2) {
            str2 = splitPath[2];
        } else {
            str2 = null;
        }
        Bundle bundle = new Bundle();
        bundle.putString(Notifications.PARAMS_KEY, str2);
        notifyPresentationRequest(Notifications.PresentationActions.OPEN_ICE, bundle, true);
    }

    private boolean handleResult(String str) {
        String[] splitPath = WebViewScreenUtils.splitPath(str);
        if (splitPath.length < 3 || !splitPath[2].startsWith(WebComponentsConstants.MPC_OPEN_CHEST)) {
            return false;
        }
        closeWebScreen();
        Bundle bundle = new Bundle();
        bundle.putString(Notifications.PARAMS_KEY, splitPath[2].substring(12));
        notifyPresentationRequest(Notifications.PresentationActions.OPEN_CHEST_WITH_ID, bundle, false);
        return true;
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
        return WEB_TAG;
    }

    public boolean loadInitialURLWithToken() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void processJavaScriptMessage(@NonNull String str, @NonNull String str2) {
        if (isValidJScriptMsgHandler(str2)) {
            String safeToLowerCase = StringUtils.safeToLowerCase(str);
            if (safeToLowerCase.startsWith(WebComponentsConstants.BBA_RESULT) && handleResult(str)) {
                return;
            }
            if (safeToLowerCase.startsWith(WebComponentsConstants.BBA_OPEN_ICE)) {
                handleOpenIce(str);
                return;
            }
        }
        super.processJavaScriptMessage(str, str2);
    }
}
