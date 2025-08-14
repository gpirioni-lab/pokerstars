package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.WebViewScreenUtils;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Regulator;

public class WebRMFormWebViewContainer extends CashierWebViewContainer {
    public static final int ALLOW_FORCE_CLOSE_TIMEOUT_MILLIS = 8000;
    protected boolean triedToCloseAndRejected = false;
    private final String triggerPoint;

    protected WebRMFormWebViewContainer(@Nullable String str) {
        this.mode = WebComponentsEnums.WebCashierMode.RM_FORM;
        this.triggerPoint = str;
    }

    public static WebRMFormWebViewContainer getWebRMFormWebViewContainer(@Nullable String str) {
        return new WebRMFormWebViewContainer(str);
    }

    private void reloginIfRequired() {
        String str = this.triggerPoint;
        if (str != null && Regulator.isWebRMFReloginRequired(str)) {
            Authentication.relogin();
        }
    }

    public void closeWebScreen() {
        String str = this.triggerPoint;
        if (str == null || !Regulator.isWebRMFReloginRequired(str)) {
            BaseWebViewContainer.requestUserInfo(true);
        } else {
            Authentication.relogin();
        }
        super.closeWebScreen();
    }

    public void login(@NonNull String str) {
        super.login(BaseWebViewContainer.addValuesToParams(str, new Pair(WebComponentsConstants.TRIGGER_POINT, this.triggerPoint)));
    }

    /* access modifiers changed from: protected */
    public boolean processURL(WebViewScreenUtils.UriDetails uriDetails) {
        if (Configuration.isApplicationScheme(uriDetails.scheme)) {
            if (WebComponentsConstants.CLOSE_RMF.equalsIgnoreCase(uriDetails.host)) {
                closeWebScreen();
                return true;
            } else if (WebComponentsConstants.CLOSE_RMF_WITH_PROMO.equalsIgnoreCase(uriDetails.host)) {
                closeWebScreen();
                notifyPresentationRequest(Notifications.PresentationActions.PROMO_AFTER_REGISTRATION, (Bundle) null, true);
                return true;
            } else if ("support".equalsIgnoreCase(uriDetails.host)) {
                notifyPresentationRequestWithParam(Notifications.PresentationActions.CONTACT_SUPPORT, uriDetails.path, true);
                return true;
            }
        }
        return super.processURL(uriDetails);
    }

    /* access modifiers changed from: protected */
    public void setState(BaseWebViewContainer.State state) {
        super.setState(state);
        if (state == BaseWebViewContainer.State.LOADED) {
            this.triedToCloseAndRejected = false;
        }
    }

    public boolean shouldClose() {
        if (getState() == BaseWebViewContainer.State.LOADED || TextUtils.isEmpty(this.triggerPoint)) {
            return super.shouldClose();
        }
        if (this.triedToCloseAndRejected && System.currentTimeMillis() - this.startLoadingTimestamp > RtspMediaSource.DEFAULT_TIMEOUT_MS) {
            Authentication.requestLogout(true);
        }
        this.triedToCloseAndRejected = true;
        return false;
    }
}
