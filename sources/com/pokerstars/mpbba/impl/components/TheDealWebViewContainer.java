package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.UserInfo;

public class TheDealWebViewContainer extends BaseWebViewContainer {
    private boolean openningRMF = false;
    private final String params;
    private UserInfo userInfo = null;

    protected TheDealWebViewContainer(@NonNull String str) {
        this.params = str;
        Authentication.requestUserInfo(false);
    }

    public static TheDealWebViewContainer getTheDealWebViewContainer(@NonNull String str) {
        return new TheDealWebViewContainer(str);
    }

    /* access modifiers changed from: protected */
    public boolean closeOnBackPressed() {
        return true;
    }

    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        return this.params;
    }

    public boolean loadInitialURLWithToken() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void onUserInfoUpdated(long j10, UserInfo userInfo2) {
        this.userInfo = userInfo2;
    }

    /* access modifiers changed from: protected */
    public void processJavaScriptMessage(@NonNull String str, @NonNull String str2) {
        if (!isValidJScriptMsgHandler(str2) || !WebComponentsConstants.GAME_READY_FOR_USER_INTERACTION.equalsIgnoreCase(str)) {
            super.processJavaScriptMessage(str, str2);
            return;
        }
        handleLoadingOff();
        UserInfo userInfo2 = this.userInfo;
        if (userInfo2 != null && !userInfo2.getIsRealMoneyOk() && !this.openningRMF) {
            this.openningRMF = true;
            closeWebScreen();
            notifyPresentationRequest(Notifications.PresentationActions.WEB_RMF, (Bundle) null, false);
        }
    }

    /* access modifiers changed from: protected */
    public boolean shouldSetStateToLoadedWhenPageLoadFinished() {
        return false;
    }
}
